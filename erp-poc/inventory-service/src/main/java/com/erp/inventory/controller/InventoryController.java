package com.erp.inventory.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    @GetMapping("/products")
    public String getProducts() {
        return "Lista de productos en inventario";
    }

    @PostMapping("/products")
    public String addProduct() {
        return "Producto agregado al inventario";
    }
}