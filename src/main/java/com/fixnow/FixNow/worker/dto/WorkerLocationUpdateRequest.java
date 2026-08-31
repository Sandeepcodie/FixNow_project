package com.fixnow.FixNow.worker.dto;

import java.math.BigDecimal;

public class WorkerLocationUpdateRequest {

    private BigDecimal latitude;
    private BigDecimal longitude;

    public WorkerLocationUpdateRequest() {
    }

    public BigDecimal getLatitude() {
        return latitude;
    }

    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }
}