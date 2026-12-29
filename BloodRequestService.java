package service;

import dao.BloodRequestDAO;
import model.BloodRequest;

import java.util.List;

public class BloodRequestService {

    private BloodRequestDAO bloodRequestDAO =
            new BloodRequestDAO();

    public void addBloodRequest(
            BloodRequest request) {

        bloodRequestDAO.addBloodRequest(request);
    }

    public List<BloodRequest> getAllRequests() {

        return bloodRequestDAO.getAllRequests();
    }

    public BloodRequest getRequestById(
            int requestId) {

        return bloodRequestDAO
                .getRequestById(requestId);
    }

    public void updateRequestStatus(
            int requestId,
            String status) {

        bloodRequestDAO
                .updateRequestStatus(
                        requestId,
                        status
                );
    }
}