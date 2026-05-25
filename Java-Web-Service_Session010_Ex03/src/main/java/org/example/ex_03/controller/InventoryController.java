package org.example.ex_03.controller;

import lombok.RequiredArgsConstructor;
import org.example.ex_03.model.dto.InventoryRequestDTO;
import org.example.ex_03.model.dto.KeeperRequestDTO;
import org.example.ex_03.model.dto.ProductRequestDTO;
import org.example.ex_03.model.entity.Product;
import org.example.ex_03.model.entity.WarehouseKeeper;
import org.example.ex_03.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService service;

    @PostMapping("/products")
    public Product createProduct(
            @Valid @RequestBody ProductRequestDTO request
    ){

        return service.createProduct(request);
    }


    @PostMapping("/keepers")
    public WarehouseKeeper createKeeper(
            @Valid @RequestBody KeeperRequestDTO request
    ){

        return service.createKeeper(request);
    }


    @PostMapping("/inventory/import")
    public String importProduct(
            @Valid @RequestBody InventoryRequestDTO request
    ){

        return service.importStock(request);
    }


    @PostMapping("/inventory/export")
    public String exportProduct(
            @Valid @RequestBody InventoryRequestDTO request
    ){

        return service.exportStock(request);
    }


    @GetMapping("/inventory/low-stock")
    public List<Product> lowStock(){

        return service.getLowStockAlert();
    }

}
