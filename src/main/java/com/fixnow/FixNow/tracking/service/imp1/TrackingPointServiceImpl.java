package com.fixnow.FixNow.tracking.service.imp1;

import com.fixnow.FixNow.tracking.dto.TrackingPointCreateRequest;
import com.fixnow.FixNow.tracking.dto.TrackingPointResponse;
import com.fixnow.FixNow.tracking.entity.Tracking;
import com.fixnow.FixNow.tracking.entity.TrackingPoint;
import com.fixnow.FixNow.tracking.mapper.TrackingPointMapper;
import com.fixnow.FixNow.tracking.repository.TrackingPointRepository;
import com.fixnow.FixNow.tracking.repository.TrackingRepository;
import com.fixnow.FixNow.tracking.service.TrackingPointService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TrackingPointServiceImpl
        implements TrackingPointService {

    private final TrackingPointRepository trackingPointRepository;
    private final TrackingRepository trackingRepository;

    public TrackingPointServiceImpl(
            TrackingPointRepository trackingPointRepository,
            TrackingRepository trackingRepository
    ) {
        this.trackingPointRepository = trackingPointRepository;
        this.trackingRepository = trackingRepository;
    }

    @Override
    public TrackingPointResponse createTrackingPoint(
            TrackingPointCreateRequest request) {

        Tracking tracking =
                trackingRepository.findById(
                        request.getTrackingId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Tracking not found with id: "
                                        + request.getTrackingId()
                        )
                );

        // ADD THIS
        if (!"IN_PROGRESS".equals(tracking.getStatus())) {

            throw new RuntimeException(
                    "Tracking must be IN_PROGRESS to add tracking point"
            );
        }

        TrackingPoint point = new TrackingPoint();

        point.setTracking(tracking);

        point.setLatitude(
                request.getLatitude()
        );

        point.setLongitude(
                request.getLongitude()
        );

        point.setRecordedAt(
                LocalDateTime.now()
        );

        TrackingPoint saved =
                trackingPointRepository.save(point);

        return TrackingPointMapper.toResponse(saved);
    }

    @Override
    public TrackingPointResponse getTrackingPointById(
            Long id) {

        TrackingPoint point =
                trackingPointRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Tracking point not found with id: "
                                                + id
                                )
                        );

        return TrackingPointMapper.toResponse(point);
    }

    @Override
    public List<TrackingPointResponse>
    getTrackingPointsByTrackingId(Long trackingId) {

        return trackingPointRepository
                .findByTrackingIdOrderByRecordedAtAsc(trackingId)
                .stream()
                .map(TrackingPointMapper::toResponse)
                .toList();
    }

    @Override
    public void deleteTrackingPoint(Long id) {

        TrackingPoint point =
                trackingPointRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Tracking point not found with id: "
                                                + id
                                )
                        );

        trackingPointRepository.delete(point);
    }
}