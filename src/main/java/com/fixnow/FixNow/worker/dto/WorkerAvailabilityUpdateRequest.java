package com.fixnow.FixNow.worker.dto;

import java.time.LocalTime;

public class WorkerAvailabilityUpdateRequest {

    private Byte dayOfWeek;
    private LocalTime startTime;
    private LocalTime endTime;
    private Boolean available;

    public WorkerAvailabilityUpdateRequest() {
    }

    public Byte getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(Byte dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
    }
}