package com.booking.mapper;

import com.booking.dto.BookingDto;
import com.booking.modal.Booking;
import org.springframework.boot.context.metrics.buffering.StartupTimeline;

public class BookingMapper {

    public static BookingDto entityToDto(Booking booking){

        BookingDto bookingDto = new BookingDto();
        bookingDto.setId(booking.getId());
        bookingDto.setCustomerId(booking.getCustomerId());
        bookingDto.setStatus(booking.getStatus());
        bookingDto.setEndTime(booking.getEndTime());
        bookingDto.setStartTime(bookingDto.getStartTime());
        bookingDto.setSalonId(booking.getSalonId());
        bookingDto.setServiceIds(booking.getServiceIds());

        return bookingDto;
    }
}
