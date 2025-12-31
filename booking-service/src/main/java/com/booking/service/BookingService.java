package com.booking.service;

import com.booking.domain.BookingStatus;
import com.booking.dto.BookingRequest;
import com.booking.dto.SalonDto;
import com.booking.dto.ServiceDto;
import com.booking.dto.UserDto;
import com.booking.modal.Booking;
import com.booking.modal.SalonReport;

import java.awt.print.Book;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface BookingService {

    Booking createBooking(BookingRequest booking,
                          UserDto user,
                          SalonDto salon,
                          Set<ServiceDto> serviceDtoSet) throws Exception;


    List<Booking> getBookingsByCustomer(Long customerId);
    List<Booking> getBookingsBySalon(Long salonId);
    Booking getBookingById(Long id) throws Exception;
    Booking updateBooking(Long bookingId, BookingStatus bookingStatus) throws Exception;
    List<Booking> getBookingsByDate(LocalDate date, Long salonId);
    SalonReport getSalonReport(Long salonId);
}
