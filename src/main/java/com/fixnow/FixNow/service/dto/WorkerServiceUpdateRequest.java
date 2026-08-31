package com.fixnow.FixNow.service.dto;

import jakarta.validation.constraints.DecimalMin;

import java.math.BigDecimal;

public class WorkerServiceUpdateRequest {

    @DecimalMin(value = "0.0", inclusive = true)
    private BigDecimal price;

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}