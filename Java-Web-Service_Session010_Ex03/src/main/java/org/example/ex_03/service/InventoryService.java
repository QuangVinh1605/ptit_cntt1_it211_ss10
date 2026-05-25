package org.example.ex_03.service;

import lombok.extern.slf4j.Slf4j;
import org.example.ex_03.model.dto.InventoryRequestDTO;
import org.example.ex_03.model.dto.KeeperRequestDTO;
import org.example.ex_03.model.dto.ProductRequestDTO;
import org.example.ex_03.model.entity.Product;
import org.example.ex_03.model.entity.WarehouseKeeper;
import org.example.ex_03.repository.ProductRepository;
import org.example.ex_03.repository.WarehouseKeeperRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
public class InventoryService {

    @Autowired private ProductRepository productRepository;
    @Autowired private WarehouseKeeperRepository keeperRepository;

    public Product createProduct(ProductRequestDTO req) {
        Product p = new Product();
        p.setName(req.getName()); p.setSku(req.getSku()); p.setQuantity(req.getQuantity());
        return productRepository.save(p);
    }

    public WarehouseKeeper createKeeper(KeeperRequestDTO req) {
        WarehouseKeeper k = new WarehouseKeeper();
        k.setFullName(req.getFullName()); k.setStaffCode(req.getStaffCode());
        return keeperRepository.save(k);
    }

    @Transactional
    public String importStock(InventoryRequestDTO req) {
        // Validation: số lượng phải dương
        if (req.getQuantity() <= 0) {
            throw new IllegalArgumentException("Số lượng nhập kho phải lớn hơn 0!");
        }

        checkKeeperExists(req.getKeeperId());

        Product product = productRepository.findBySku(req.getSku())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy mã SKU: " + req.getSku()));

        product.setQuantity(product.getQuantity() + req.getQuantity());
        productRepository.save(product);

        return "Nhập kho thành công SKU " + req.getSku() + ", số lượng mới: " + product.getQuantity();
    }

    @Transactional
    public String exportStock(InventoryRequestDTO req) {
        try {
            // Validation: số lượng phải dương
            if (req.getQuantity() <= 0) {
                throw new IllegalArgumentException("Số lượng xuất kho phải lớn hơn 0!");
            }

            checkKeeperExists(req.getKeeperId());

            Product product = productRepository.findBySku(req.getSku())
                    .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy mã SKU: " + req.getSku()));

            // Giả lập chậm hệ thống 600ms để test AOP Performance Alert
            if ("SLOW_TEST".equals(req.getSku())) {
                Thread.sleep(600);
            }

            // Bẫy dữ liệu: Xuất lố hàng
            if (product.getQuantity() < req.getQuantity()) {
                throw new IllegalArgumentException("Số lượng xuất hàng vượt quá tồn kho hiện tại!");
            }

            // Sử dụng Query tối ưu @Modifying đã viết trong Repository
            int updatedRows = productRepository.deductQuantity(req.getSku(), req.getQuantity());

            if (updatedRows > 0) {
                return "Xuất kho thành công SKU " + req.getSku();
            } else {
                throw new RuntimeException("Cập nhật xuất kho thất bại, không có dòng nào bị ảnh hưởng.");
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Tiến trình bị gián đoạn", e);
        } catch (DataAccessException e) {
            // Đẩy lỗi Database lên để AOP bắt thành ERROR
            log.error("Lỗi tương tác Database khi xuất kho SKU {}: {}", req.getSku(), e.getMessage());
            throw e;
        }
    }

    public List<Product> getLowStockAlert() {
        return productRepository.findByQuantityLessThan(5L);
    }

    private void checkKeeperExists(Long keeperId) {
        if (!keeperRepository.existsById(keeperId)) {
            throw new IllegalArgumentException("Không tìm thấy nhân viên kho có ID: " + keeperId);
        }
    }
}