package com.examen.api.controller;

import com.examen.api.dto.ShippingRequest;
import com.examen.api.dto.ShippingResponse;
import com.examen.api.service.ShippingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/shipping")
public class ShippingController {

    private final ShippingService shippingService;

    public ShippingController(ShippingService shippingService) {
        this.shippingService = shippingService;
    }

    @PostMapping("/calculate")
    public ResponseEntity<ShippingResponse> calculate(@Valid @RequestBody ShippingRequest request) {
        return ResponseEntity.ok(shippingService.calculate(request));
    }
}
