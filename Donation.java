package model;

import java.time.LocalDateTime;

public class Donation {

    private int donation_id;
    private int donor_id;
    private int request_id;
    private int units_donated;
    private LocalDateTime donation_date_time;

    // no argument constructor
    public Donation() {
    }

    // parameterized constructor
    public Donation(int donation_id, int donor_id,
                    int request_id, int units_donated,
                    LocalDateTime donation_date_time) {

        this.donation_id = donation_id;
        this.donor_id = donor_id;
        this.request_id = request_id;
        this.units_donated = units_donated;
        this.donation_date_time = donation_date_time;
    }

    public int getDonationId() {
        return donation_id;
    }

    public void setDonationId(int donation_id) {
        this.donation_id = donation_id;
    }

    public int getDonorId() {
        return donor_id;
    }

    public void setDonorId(int donor_id) {
        this.donor_id = donor_id;
    }

    public int getRequestId() {
        return request_id;
    }

    public void setRequestId(int request_id) {
        this.request_id = request_id;
    }

    public int getUnitsDonated() {
        return units_donated;
    }

    public void setUnitsDonated(int units_donated) {
        this.units_donated = units_donated;
    }

    public LocalDateTime getDonationDateTime() {
        return donation_date_time;
    }

    public void setDonationDateTime(LocalDateTime donation_date_time) {
        this.donation_date_time = donation_date_time;
    }
}