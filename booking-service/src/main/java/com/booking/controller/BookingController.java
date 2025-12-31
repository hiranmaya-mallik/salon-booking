package com.booking.controller;

import com.booking.domain.BookingStatus;
import com.booking.dto.*;
import com.booking.mapper.BookingMapper;
import com.booking.modal.Booking;
import com.booking.modal.SalonReport;
import com.booking.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Book;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<Booking> createBooking(
            @RequestParam Long salonId,
            @RequestBody BookingRequest bookingRequest
            ) throws Exception {

        UserDto user = new UserDto();
        user.setId(1L);

        SalonDto salon = new SalonDto();
        salon.setId(salonId);
        salon.setOpenTime(LocalTime.of(9, 0));
        salon.setCloseTime(LocalTime.of(21, 0));

        Set<ServiceDto> serviceDtoSet = new HashSet<>();

        ServiceDto serviceDto = new ServiceDto();
        serviceDto.setId(1L);
        serviceDto.setPrice(399);
        serviceDto.setDuration(45);
        serviceDto.setName("Hair Cut for men");

        serviceDtoSet.add(serviceDto);

        Booking booking = bookingService.createBooking(
                bookingRequest,
                user,
                salon,
                serviceDtoSet);

        return ResponseEntity.ok(booking);

    }

    @GetMapping("/customer")
    public ResponseEntity<Set<BookingDto>> getBookingsByCustomer(){

        List<Booking> bookings = bookingService.getBookingsByCustomer(1L);

        return ResponseEntity.ok(getBookingDtos(bookings));
    }


    @GetMapping("/salon")
    public ResponseEntity<Set<BookingDto>> getBookingBySalon(){
        List<Booking> bookings = bookingService.getBookingsBySalon(1L);
        return ResponseEntity.ok(getBookingDtos(bookings));
    }

    private Set<BookingDto> getBookingDtos(List<Booking> bookings){
        return bookings.stream()
                .map(booking -> {
                    return BookingMapper.entityToDto(booking);
                }).collect(Collectors.toSet());
    }

    @GetMapping("/{bookingId}")
    public ResponseEntity<BookingDto> getBookingById(@PathVariable Long bookingId) throws Exception {

        Booking bookings = bookingService.getBookingById(bookingId);

        return ResponseEntity.ok(BookingMapper.entityToDto(bookings));
    }

    @PutMapping("/{bookingId}/status")
    public ResponseEntity<BookingDto> updateBookingStatus(
            @PathVariable Long bookingId,
            @RequestParam BookingStatus status
            ) throws Exception {

        Booking booking = bookingService.updateBooking(bookingId, status);

        return ResponseEntity.ok(BookingMapper.entityToDto(booking));

    }

    @GetMapping("/slots/salon/{salonId}/date/{date}")
    public ResponseEntity<List<BookingSlotDto>> getBookedSlot(@PathVariable Long salonId,
                                                    @RequestParam(required = false) LocalDate date){

        List<Booking> bookings = bookingService.getBookingsByDate(date, salonId);

        List<BookingSlotDto> slotsDto = bookings.stream().map(booking -> {
            BookingSlotDto bookingSlotDto = new BookingSlotDto();
            bookingSlotDto.setStartTime(booking.getStartTime());
            bookingSlotDto.setEndTime(booking.getEndTime());

            return bookingSlotDto;
        }).collect(Collectors.toList());

        return ResponseEntity.ok(slotsDto);
    }

    @GetMapping("/report")
    public ResponseEntity<SalonReport> getSalonReport(){

        SalonReport report = bookingService.getSalonReport(1L);
        return ResponseEntity.ok(report);
    }

}
