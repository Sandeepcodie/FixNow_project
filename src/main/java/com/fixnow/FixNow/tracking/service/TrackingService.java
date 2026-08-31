package com.fixnow.FixNow.tracking.service;

import com.fixnow.FixNow.tracking.dto.TrackingCreateRequest;
import com.fixnow.FixNow.tracking.dto.TrackingResponse;
import com.fixnow.FixNow.tracking.dto.TrackingUpdateRequest;

public interface TrackingService {

    TrackingResponse createTracking(
            TrackingCreateRequest request
    );

    TrackingResponse getTrackingById(Long id);

    TrackingResponse getTrackingByBookingId(
            Long bookingId
    );

    TrackingResponse updateTracking(
            Long id,
            TrackingUpdateRequest request
    );

    TrackingResponse startTracking(Long bookingId);

    TrackingResponse completeTracking(Long bookingId);
}