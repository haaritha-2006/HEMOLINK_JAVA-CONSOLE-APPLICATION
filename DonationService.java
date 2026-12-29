package service;

import dao.DonationDAO;
import model.Donation;

import java.util.List;

public class DonationService {

    private DonationDAO donationDAO =
            new DonationDAO();

    public void addDonation(Donation donation) {

        donationDAO.addDonation(donation);
    }

    public List<Donation> getAllDonations() {

        return donationDAO.getAllDonations();
    }

    public List<Donation> getDonationsByDonorId(
            int donorId) {

        return donationDAO
                .getDonationsByDonorId(donorId);
    }

    public List<Donation> getDonationsByRequestId(
            int requestId) {

        return donationDAO
                .getDonationsByRequestId(requestId);
    }
}