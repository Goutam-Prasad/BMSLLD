package com.goutamprasad.bookmyshowllld.controllers;

import com.goutamprasad.bookmyshowllld.dtos.CreateBookingRequestDto;
import com.goutamprasad.bookmyshowllld.dtos.CreateBookingResponseDto;
import com.goutamprasad.bookmyshowllld.dtos.ResponseStatus;
import com.goutamprasad.bookmyshowllld.models.Booking;
import com.goutamprasad.bookmyshowllld.services.BookingService;
import org.springframework.stereotype.Controller;

@Controller
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    public CreateBookingResponseDto createBooking(CreateBookingRequestDto requestDto) {
        CreateBookingResponseDto responseDto = new CreateBookingResponseDto();

        try {
            Booking booking = bookingService.createBooking(
                    requestDto.getUserId(),
                    requestDto.getShowSeatIds(),
                    requestDto.getShowId()
            );
            responseDto.setBookingId(booking.getId());
            responseDto.setResponseStatus(ResponseStatus.SUCCESS);
        } catch (Exception e) {
            responseDto.setResponseStatus(ResponseStatus.FAILURE);
        }

        return responseDto;
    }
}
