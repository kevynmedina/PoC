package com.erp.sales.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sales")
public class SalesController {

    @GetMapping("/orders")
    public String getOrders() {
        return "Lista de órdenes de venta";
    }

    @PostMapping("/orders")
    public String createOrder() {
        return "Orden creada exitosamente";
    }
}