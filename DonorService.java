package service;

import dao.DonorDAO;
import model.Donor;

import java.util.List;

public class DonorService {

    private DonorDAO donorDAO = new DonorDAO();

    public void addDonor(Donor donor) {

        donorDAO.addDonor(donor);
    }

    public List<Donor> getAllDonors() {

        return donorDAO.getAllDonors();
    }

    public Donor getDonorById(int donorId) {

        return donorDAO.getDonorById(donorId);
    }

    public void updateDonor(Donor donor) {

        donorDAO.updateDonor(donor);
    }

    public void deleteDonor(int donorId) {

        donorDAO.deleteDonor(donorId);
    }
}