package model;

import java.time.LocalDateTime;

public class BloodRequest {

    private int request_id;
    private int receiver_id;
    private String blood_group;
    private int units_required;
    private String location;
    private String urgency;
    private String status;
    private LocalDateTime request_date_time;

    // no argument constructor
    public BloodRequest() {
    }

    // parameterized constructor
    public BloodRequest(int request_id, int receiver_id,
                        String blood_group, int units_required,
                        String location, String urgency,
                        String status, LocalDateTime request_date_time) {

        this.request_id = request_id;
        this.receiver_id = receiver_id;
        this.blood_group = blood_group;
        this.units_required = units_required;
        this.location = location;
        this.urgency = urgency;
        this.status = status;
        this.request_date_time = request_date_time;
    }

    public int getRequestId() {
        return request_id;
    }

    public void setRequestId(int request_id) {
        this.request_id = request_id;
    }

    public int getReceiverId() {
        return receiver_id;
    }

    public void setReceiverId(int receiver_id) {
        this.receiver_id = receiver_id;
    }

    public String getBloodGroup() {
        return blood_group;
    }

    public void setBloodGroup(String blood_group) {
        this.blood_group = blood_group;
    }

    public int getUnitsRequired() {
        return units_required;
    }

    public void setUnitsRequired(int units_required) {
        this.units_required = units_required;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getUrgency() {
        return urgency;
    }

    public void setUrgency(String urgency) {
        this.urgency = urgency;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getRequestDateTime() {
        return request_date_time;
    }

    public void setRequestDateTime(LocalDateTime request_date_time) {
        this.request_date_time = request_date_time;
    }
}