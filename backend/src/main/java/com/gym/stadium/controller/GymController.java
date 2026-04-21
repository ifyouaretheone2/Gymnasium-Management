package com.gym.stadium.controller;

import com.gym.stadium.dto.DashboardData;
import com.gym.stadium.model.Booking;
import com.gym.stadium.model.Member;
import com.gym.stadium.model.Venue;
import com.gym.stadium.service.GymService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class GymController {

    private final GymService gymService;

    public GymController(GymService gymService) {
        this.gymService = gymService;
    }

    @GetMapping("/dashboard")
    public DashboardData getDashboard() {
        return gymService.getDashboardData();
    }

    @GetMapping("/venues")
    public List<Venue> getVenues() {
        return gymService.getVenues();
    }

    @PostMapping("/venues")
    public Venue createVenue(@RequestBody Venue venue) {
        return gymService.addVenue(venue);
    }

    @GetMapping("/members")
    public List<Member> getMembers() {
        return gymService.getMembers();
    }

    @PostMapping("/members")
    public Member createMember(@RequestBody Member member) {
        return gymService.addMember(member);
    }

    @GetMapping("/bookings")
    public List<Booking> getBookings() {
        return gymService.getBookings();
    }

    @PostMapping("/bookings")
    public Booking createBooking(@RequestBody Booking booking) {
        return gymService.addBooking(booking);
    }
}
