package com.gym.stadium.dto;

public class DashboardData {
    private int totalVenues;
    private int totalMembers;
    private int totalBookings;
    private int activeBookings;

    public DashboardData() {}

    public DashboardData(int totalVenues, int totalMembers, int totalBookings, int activeBookings) {
        this.totalVenues = totalVenues;
        this.totalMembers = totalMembers;
        this.totalBookings = totalBookings;
        this.activeBookings = activeBookings;
    }

    public int getTotalVenues() { return totalVenues; }
    public void setTotalVenues(int totalVenues) { this.totalVenues = totalVenues; }
    public int getTotalMembers() { return totalMembers; }
    public void setTotalMembers(int totalMembers) { this.totalMembers = totalMembers; }
    public int getTotalBookings() { return totalBookings; }
    public void setTotalBookings(int totalBookings) { this.totalBookings = totalBookings; }
    public int getActiveBookings() { return activeBookings; }
    public void setActiveBookings(int activeBookings) { this.activeBookings = activeBookings; }
}
