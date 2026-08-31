package com.fixnow.FixNow.tracking.dto;

import java.math.BigDecimal;

public class TrackingPointCreateRequest {

    private Long trackingId;
    private BigDecimal latitude;
    private BigDecimal longitude;

    public TrackingPointCreateRequest() {
    }

    public Long getTrackingId() {
        return trackingId;
    }

    public void setTrackingId(Long trackingId) {
        this.trackingId = trackingId;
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