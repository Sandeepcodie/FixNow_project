package com.fixnow.FixNow.booking.service.imp1;

import com.fixnow.FixNow.Identity.entity.User;
import com.fixnow.FixNow.Identity.repository.UserRepository;
import com.fixnow.FixNow.booking.dto.BookingStatusHistoryCreateRequest;
import com.fixnow.FixNow.booking.dto.BookingStatusHistoryResponse;
import com.fixnow.FixNow.booking.entity.BookingStatusHistory;
import com.fixnow.FixNow.booking.mapper.BookingStatusHistoryMapper;
import com.fixnow.FixNow.booking.repository.BookingStatusHistoryRepository;
import com.fixnow.FixNow.booking.entity.Booking;
import com.fixnow.FixNow.booking.repository.BookingRepository;
import com.fixnow.FixNow.booking.service.BookingStatusHistoryService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingStatusHistoryServiceImpl
        implements BookingStatusHistoryService {

    private final BookingStatusHistoryRepository historyRepository;
    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;

    public BookingStatusHistoryServiceImpl(
            BookingStatusHistoryRepository historyRepository,
            BookingRepository bookingRepository,
            UserRepository userRepository
    ) {
        this.historyRepository = historyRepository;
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
    }

    @Override
    public BookingStatusHistoryResponse createHistory(
            BookingStatusHistoryCreateRequest request) {

        Booking booking =
                bookingRepository.findById(
                        request.getBookingId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Booking not found with id: "
                                        + request.getBookingId()
                        )
                );

        User user =
                userRepository.findById(
                        request.getChangedByUserId()
                ).orElseThrow(() ->
                        new RuntimeException(
                                "User not found with id: "
                                        + request.getChangedByUserId()
                        )
                );

        BookingStatusHistory history =
                new BookingStatusHistory();

        history.setBooking(booking);
        history.setStatus(request.getStatus());
        history.setChangedByUser(user);
        history.setChangedAt(LocalDateTime.now());
        history.setNotes(request.getNotes());

        BookingStatusHistory savedHistory =
                historyRepository.save(history);

        return BookingStatusHistoryMapper.toResponse(
                savedHistory
        );
    }

    @Override
    public List<BookingStatusHistoryResponse> getBookingHistory(
            Long bookingId) {

        return historyRepository
                .findByBookingIdOrderByChangedAtAsc(bookingId)
                .stream()
                .map(BookingStatusHistoryMapper::toResponse)
                .toList();
    }
}