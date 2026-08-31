package com.fixnow.FixNow.tracking.service;

import com.fixnow.FixNow.tracking.dto.TrackingPointCreateRequest;
import com.fixnow.FixNow.tracking.dto.TrackingPointResponse;

import java.util.List;

public interface TrackingPointService {

    TrackingPointResponse createTrackingPoint(
            TrackingPointCreateRequest request
    );

    TrackingPointResponse getTrackingPointById(Long id);

    List<TrackingPointResponse> getTrackingPointsByTrackingId(
            Long trackingId
    );

    void deleteTrackingPoint(Long id);
}