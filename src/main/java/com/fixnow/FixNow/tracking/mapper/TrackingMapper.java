package com.fixnow.FixNow.tracking.mapper;

import com.fixnow.FixNow.tracking.dto.TrackingResponse;
import com.fixnow.FixNow.tracking.entity.Tracking;

public class TrackingMapper {

    private TrackingMapper() {
    }

    public static TrackingResponse toResponse(
            Tracking tracking) {

        TrackingResponse response =
                new TrackingResponse();

        response.setId(tracking.getId());

        response.setBookingId(
                tracking.getBooking().getId()
        );

        response.setStartedAt(
                tracking.getStartedAt()
        );

        response.setEndedAt(
                tracking.getEndedAt()
        );

        response.setStatus(
                tracking.getStatus()
        );

        response.setCreatedAt(
                tracking.getCreatedAt()
        );

        return response;
    }
}