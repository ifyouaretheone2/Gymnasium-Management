package com.gym.stadium.service;

import com.gym.stadium.dto.DashboardData;
import com.gym.stadium.model.Booking;
import com.gym.stadium.model.Member;
import com.gym.stadium.model.Venue;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class GymService {
    private final List<Venue> venues = new ArrayList<>();
    private final List<Member> members = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();

    private final AtomicLong venueIdGenerator = new AtomicLong(1000);
    private final AtomicLong memberIdGenerator = new AtomicLong(2000);
    private final AtomicLong bookingIdGenerator = new AtomicLong(3000);

    @PostConstruct
    public void initData() {
        venues.add(new Venue(venueIdGenerator.incrementAndGet(), "一号篮球馆", "篮球", 120, "开放中"));
        venues.add(new Venue(venueIdGenerator.incrementAndGet(), "二号羽毛球馆", "羽毛球", 40, "维护中"));
        venues.add(new Venue(venueIdGenerator.incrementAndGet(), "游泳馆", "游泳", 200, "开放中"));

        members.add(new Member(memberIdGenerator.incrementAndGet(), "张三", "13800001111", "普通"));
        members.add(new Member(memberIdGenerator.incrementAndGet(), "李四", "13800002222", "VIP"));

        bookings.add(new Booking(bookingIdGenerator.incrementAndGet(), venues.get(0).getId(), members.get(0).getId(), "2026-04-22", "18:00-19:00", "已确认"));
    }

    public List<Venue> getVenues() { return venues; }
    public List<Member> getMembers() { return members; }
    public List<Booking> getBookings() { return bookings; }

    public Venue addVenue(Venue venue) {
        venue.setId(venueIdGenerator.incrementAndGet());
        venues.add(venue);
        return venue;
    }

    public Member addMember(Member member) {
        member.setId(memberIdGenerator.incrementAndGet());
        members.add(member);
        return member;
    }

    public Booking addBooking(Booking booking) {
        booking.setId(bookingIdGenerator.incrementAndGet());
        booking.setStatus("已确认");
        bookings.add(booking);
        return booking;
    }

    public DashboardData getDashboardData() {
        int activeBookings = (int) bookings.stream().filter(b -> "已确认".equals(b.getStatus())).count();
        return new DashboardData(venues.size(), members.size(), bookings.size(), activeBookings);
    }
}
