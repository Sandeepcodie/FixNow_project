package com.fixnow.FixNow.tracking.mapper;

import com.fixnow.FixNow.tracking.dto.TrackingPointResponse;
import com.fixnow.FixNow.tracking.entity.TrackingPoint;

public class TrackingPointMapper {

    private TrackingPointMapper() {
    }

    public static TrackingPointResponse toResponse(
            TrackingPoint point) {

        TrackingPointResponse response =
                new TrackingPointResponse();

        response.setId(point.getId());

        response.setTrackingId(
                point.getTracking().getId()
        );

        response.setLatitude(
                point.getLatitude()
        );

        response.setLongitude(
                point.getLongitude()
        );

        response.setRecordedAt(
                point.getRecordedAt()
        );

        return response;
    }
}