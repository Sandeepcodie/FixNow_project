package com.fixnow.FixNow.worker.dto;

import java.math.BigDecimal;

public class WorkerLocationCreateRequest {

    private Long workerId;
    private BigDecimal latitude;
    private BigDecimal longitude;

    public WorkerLocationCreateRequest() {
    }

    public Long getWorkerId() {
        return workerId;
    }

    public void setWorkerId(Long workerId) {
        this.workerId = workerId;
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