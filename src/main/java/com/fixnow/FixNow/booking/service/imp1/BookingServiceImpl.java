package com.fixnow.FixNow.booking.service.imp1;

import com.fixnow.FixNow.Identity.entity.CustomerProfile;
import com.fixnow.FixNow.Identity.entity.WorkerProfile;
import com.fixnow.FixNow.Identity.repository.CustomerProfileRepository;
import com.fixnow.FixNow.Identity.repository.WorkerProfileRepository;
import com.fixnow.FixNow.booking.dto.BookingCreateRequest;
import com.fixnow.FixNow.booking.dto.BookingResponse;
import com.fixnow.FixNow.booking.dto.BookingStatusHistoryCreateRequest;
import com.fixnow.FixNow.booking.dto.BookingUpdateRequest;
import com.fixnow.FixNow.booking.entity.Booking;
import com.fixnow.FixNow.booking.service.BookingStatusHistoryService;
import com.fixnow.FixNow.customerrequest.entity.ServiceRequest;
import com.fixnow.FixNow.booking.mapper.BookingMapper;
import com.fixnow.FixNow.booking.repository.BookingRepository;
import com.fixnow.FixNow.customerrequest.repository.ServiceRequestRepository;
import com.fixnow.FixNow.booking.service.BookingService;
import com.fixnow.FixNow.service.repository.WorkerServiceRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final ServiceRequestRepository serviceRequestRepository;
    private final CustomerProfileRepository customerProfileRepository;
    private final WorkerProfileRepository workerProfileRepository;
    private final BookingStatusHistoryService bookingStatusHistoryService;
    private final WorkerServiceRepository workerServiceRepository;

    public BookingServiceImpl(
            BookingRepository bookingRepository,
            ServiceRequestRepository serviceRequestRepository,
            CustomerProfileRepository customerProfileRepository,
            WorkerProfileRepository workerProfileRepository,
            BookingStatusHistoryService bookingStatusHistoryService, WorkerServiceRepository workerServiceRepository
    ) {
        this.bookingRepository = bookingRepository;
        this.serviceRequestRepository = serviceRequestRepository;
        this.customerProfileRepository = customerProfileRepository;
        this.workerProfileRepository = workerProfileRepository;
        this.bookingStatusHistoryService = bookingStatusHistoryService;
        this.workerServiceRepository = workerServiceRepository;
    }

    @Override
    public BookingResponse createBooking(
            BookingCreateRequest request) {

        if (bookingRepository.existsByServiceRequestId(
                request.getServiceRequestId())) {

            throw new RuntimeException(
                    "Booking already exists for service request: "
                            + request.getServiceRequestId()
            );
        }

        ServiceRequest serviceRequest =
                serviceRequestRepository.findById(
                        request.getServiceRequestId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Service request not found with id: "
                                        + request.getServiceRequestId()
                        )
                );

        CustomerProfile customerProfile =
                customerProfileRepository.findById(
                        request.getCustomerId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Customer not found with id: "
                                        + request.getCustomerId()
                        )
                );

        WorkerProfile workerProfile =
                workerProfileRepository.findById(
                        request.getWorkerId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Worker not found with id: "
                                        + request.getWorkerId()
                        )
                );
        if (!workerServiceRepository.existsByWorkerIdAndServiceId(
                workerProfile.getId(),
                serviceRequest.getService().getId()
        )) {

            throw new RuntimeException(
                    "Worker does not provide the requested service"
            );
        }

        Booking booking =
                BookingMapper.toEntity(request);

        booking.setServiceRequest(serviceRequest);
        booking.setCustomerProfile(customerProfile);
        booking.setWorkerProfile(workerProfile);

        Booking savedBooking =
                bookingRepository.save(booking);

// Create initial booking status history
        BookingStatusHistoryCreateRequest historyRequest =
                new BookingStatusHistoryCreateRequest();

        historyRequest.setBookingId(
                savedBooking.getId()
        );

        historyRequest.setStatus(
                savedBooking.getStatus()
        );

        historyRequest.setChangedByUserId(
                customerProfile.getUser().getId()
        );

        historyRequest.setNotes(
                "Booking created"
        );

        bookingStatusHistoryService.createHistory(
                historyRequest
        );

        return BookingMapper.toResponse(savedBooking);
    }

    @Override
    public BookingResponse getBookingById(Long id) {

        Booking booking =
                bookingRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Booking not found with id: "
                                                + id
                                )
                        );

        return BookingMapper.toResponse(booking);
    }

    @Override
    public List<BookingResponse> getAllBookings() {

        return bookingRepository.findAll()
                .stream()
                .map(BookingMapper::toResponse)
                .toList();
    }

    @Override
    public List<BookingResponse> getCustomerBookings(
            Long customerId) {

        return bookingRepository
                .findByCustomerProfileId(customerId)
                .stream()
                .map(BookingMapper::toResponse)
                .toList();
    }

    @Override
    public List<BookingResponse> getWorkerBookings(
            Long workerId) {

        return bookingRepository
                .findByWorkerProfileId(workerId)
                .stream()
                .map(BookingMapper::toResponse)
                .toList();
    }

    @Override
    public BookingResponse updateBooking(
            Long id,
            BookingUpdateRequest request) {

        Booking booking =
                bookingRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Booking not found with id: "
                                                + id
                                )
                        );

        BookingMapper.updateEntity(
                booking,
                request
        );

        booking.setUpdatedAt(
                LocalDateTime.now()
        );

        Booking updatedBooking =
                bookingRepository.save(booking);

        return BookingMapper.toResponse(
                updatedBooking
        );
    }

    @Override
    public void cancelBooking(Long id) {

        Booking booking =
                bookingRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Booking not found with id: "
                                                + id
                                )
                        );

        booking.setStatus("CANCELLED");

        booking.setUpdatedAt(
                LocalDateTime.now()
        );

        bookingRepository.save(booking);
    }
}