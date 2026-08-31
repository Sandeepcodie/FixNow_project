package com.fixnow.FixNow.booking.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BookingUpdateRequest {

    private LocalDateTime scheduledAt;
    private String status;
    private BigDecimal estimatedCost;
    private BigDecimal finalCost;

    public BookingUpdateRequest() {
    }

    public LocalDateTime getScheduledAt() {
        return scheduledAt;
    }

    public void setScheduledAt(LocalDateTime scheduledAt) {
        this.scheduledAt = scheduledAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public BigDecimal getEstimatedCost() {
        return estimatedCost;
    }

    public void setEstimatedCost(BigDecimal estimatedCost) {
        this.estimatedCost = estimatedCost;
    }

    public BigDecimal getFinalCost() {
        return finalCost;
    }

    public void setFinalCost(BigDecimal finalCost) {
        this.finalCost = finalCost;
    }
}