package service;

import dao.ReceiverDAO;
import model.Receiver;

import java.util.List;

public class ReceiverService {

    private ReceiverDAO receiverDAO = new ReceiverDAO();

    public void addReceiver(Receiver receiver) {

        receiverDAO.addReceiver(receiver);
    }

    public List<Receiver> getAllReceivers() {

        return receiverDAO.getAllReceivers();
    }

    public Receiver getReceiverById(int receiverId) {

        return receiverDAO.getReceiverById(receiverId);
    }
}