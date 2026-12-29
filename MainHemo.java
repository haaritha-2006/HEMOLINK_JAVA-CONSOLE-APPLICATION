import model.Admin;
import model.Donor;
import model.Receiver;
import model.BloodRequest;
import model.Donation;

import service.AdminService;
import service.DonorService;
import service.ReceiverService;
import service.BloodRequestService;
import service.DonationService;

import java.time.LocalDate;

import java.util.List;
import java.util.Scanner;

public class MainHemo {

    static Scanner scanner = new Scanner(System.in);

    static AdminService adminService = new AdminService();
    static DonorService donorService = new DonorService();
    static ReceiverService receiverService = new ReceiverService();
    static BloodRequestService bloodRequestService =
            new BloodRequestService();
    static DonationService donationService =
            new DonationService();


    public static void main(String[] args) {

        while (true) {

            System.out.println("\n=================================");
            System.out.println("       WELCOME TO HEMOLINK");
            System.out.println(" Emergency Blood Donor Management");
            System.out.println("=================================");

            System.out.println("1. Admin");
            System.out.println("2. Donor");
            System.out.println("3. Receiver");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    adminLogin();
                    break;

                case 2:
                    donorMenu();
                    break;

                case 3:
                    receiverMenu();
                    break;

                case 4:
                    System.out.println(
                            "Thank you for using HemoLink!"
                    );

                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ADMIN LOGIN

    public static void adminLogin() {

        System.out.println("\n----- ADMIN LOGIN -----");

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        Admin admin =
                adminService.login(username, password);

        if (admin != null) {

            System.out.println(
                    "\nLogin successful!"
            );

            System.out.println(
                    "Welcome " + admin.getUsername()
            );

            adminMenu();

        } else {

            System.out.println(
                    "Invalid username or password!"
            );
        }
    }


    // ADMIN MENU

    public static void adminMenu() {

        while (true) {

            System.out.println(
                    "\n========== ADMIN MENU =========="
            );

            System.out.println("1. View All Donors");
            System.out.println("2. View All Receivers");
            System.out.println("3. View All Blood Requests");
            System.out.println("4. Record Donation");
            System.out.println("5. View Donation History");
            System.out.println("6. Update Blood Request Status");
            System.out.println("7. Logout");

            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    viewAllDonors();
                    break;

                case 2:
                    viewAllReceivers();
                    break;

                case 3:
                    viewAllRequests();
                    break;

                case 4:
                    recordDonation();
                    break;

                case 5:
                    viewAllDonations();
                    break;

                case 6:
                    updateRequestStatus();
                    break;

                case 7:
                    System.out.println("Admin logged out.");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }


    // DONOR MENU

    public static void donorMenu() {

        while (true) {

            System.out.println(
                    "\n========== DONOR MENU =========="
            );

            System.out.println("1. Register as Donor");
            System.out.println("2. View My Donation History");
            System.out.println("3. Back");

            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    registerDonor();
                    break;

                case 2:
                    viewDonorHistory();
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }


    // RECEIVER MENU

    public static void receiverMenu() {

        while (true) {

            System.out.println(
                    "\n========= RECEIVER MENU ========="
            );

            System.out.println("1. Register as Receiver");
            System.out.println("2. Create Blood Request");
            System.out.println("3. View My Request Status");
            System.out.println("4. Back");

            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    registerReceiver();
                    break;

                case 2:
                    createBloodRequest();
                    break;

                case 3:
                    viewRequestStatus();
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }


    // REGISTER DONOR

    public static void registerDonor() {

        System.out.println(
                "\n----- DONOR REGISTRATION -----"
        );

        Donor donor = new Donor();

        System.out.print("Enter name: ");
        donor.setName(scanner.nextLine());

        System.out.print("Enter age: ");
        donor.setAge(scanner.nextInt());
        scanner.nextLine();

        System.out.print("Enter gender: ");
        donor.setGender(scanner.nextLine());

        System.out.print("Enter blood group: ");
        donor.setBloodGroup(scanner.nextLine());

        System.out.print("Enter phone number: ");
        donor.setPhoneNumber(scanner.nextLine());

        System.out.print("Enter location: ");
        donor.setLocation(scanner.nextLine());

        donor.setAvailability(true);

        System.out.print(
                "Enter last donation date (YYYY-MM-DD): "
        );

        String dateInput = scanner.nextLine();

        donor.setLastDonationDate(
                LocalDate.parse(dateInput)
        );

        donorService.addDonor(donor);
    }

    // REGISTER RECEIVER

    public static void registerReceiver() {

        System.out.println(
                "\n----- RECEIVER REGISTRATION -----"
        );

        Receiver receiver = new Receiver();

        System.out.print("Enter name: ");
        receiver.setName(scanner.nextLine());

        System.out.print("Enter age: ");
        receiver.setAge(scanner.nextInt());
        scanner.nextLine();

        System.out.print("Enter gender: ");
        receiver.setGender(scanner.nextLine());

        System.out.print("Enter blood group: ");
        receiver.setBloodGroup(scanner.nextLine());

        System.out.print("Enter phone number: ");
        receiver.setPhoneNumber(scanner.nextLine());

        System.out.print("Enter location: ");
        receiver.setLocation(scanner.nextLine());

        receiverService.addReceiver(receiver);
    }

    // CREATE BLOOD REQUEST

    public static void createBloodRequest() {

        System.out.println(
                "\n----- CREATE BLOOD REQUEST -----"
        );

        BloodRequest request =
                new BloodRequest();

        System.out.print("Enter receiver ID: ");

        request.setReceiverId(
                scanner.nextInt()
        );

        scanner.nextLine();

        System.out.print("Enter required blood group: ");

        request.setBloodGroup(
                scanner.nextLine()
        );

        System.out.print("Enter units required: ");

        request.setUnitsRequired(
                scanner.nextInt()
        );

        scanner.nextLine();

        System.out.print("Enter location: ");

        request.setLocation(
                scanner.nextLine()
        );

        System.out.print(
                "Enter urgency (LOW/MEDIUM/HIGH): "
        );

        request.setUrgency(
                scanner.nextLine()
        );

        request.setStatus("PENDING");

        bloodRequestService.addBloodRequest(
                request
        );
    }


    // VIEW ALL DONORS

    public static void viewAllDonors() {

        List<Donor> donors =
                donorService.getAllDonors();

        System.out.println(
                "\n========== DONOR LIST =========="
        );

        for (Donor donor : donors) {

            System.out.println(
                    "ID: " + donor.getDonorId()
            );

            System.out.println(
                    "Name: " + donor.getName()
            );

            System.out.println(
                    "Blood Group: " +
                            donor.getBloodGroup()
            );

            System.out.println(
                    "Location: " +
                            donor.getLocation()
            );

            System.out.println(
                    "Availability: " +
                            donor.isAvailability()
            );

            System.out.println(
                    "----------------------"
            );
        }
    }



    // VIEW ALL RECEIVERS

    public static void viewAllReceivers() {

        List<Receiver> receivers =
                receiverService.getAllReceivers();

        System.out.println(
                "\n========= RECEIVER LIST ========="
        );

        for (Receiver receiver : receivers) {

            System.out.println(
                    "ID: " +
                            receiver.getReceiverId()
            );

            System.out.println(
                    "Name: " +
                            receiver.getName()
            );

            System.out.println(
                    "Blood Group: " +
                            receiver.getBloodGroup()
            );

            System.out.println(
                    "Location: " +
                            receiver.getLocation()
            );

            System.out.println(
                    "----------------------"
            );
        }
    }


    // VIEW ALL BLOOD REQUESTS
  

    public static void viewAllRequests() {

        List<BloodRequest> requests =
                bloodRequestService.getAllRequests();

        System.out.println(
                "\n======= BLOOD REQUEST LIST ======="
        );

        for (BloodRequest request : requests) {

            System.out.println(
                    "Request ID: " +
                            request.getRequestId()
            );

            System.out.println(
                    "Receiver ID: " +
                            request.getReceiverId()
            );

            System.out.println(
                    "Blood Group: " +
                            request.getBloodGroup()
            );

            System.out.println(
                    "Units Required: " +
                            request.getUnitsRequired()
            );

            System.out.println(
                    "Urgency: " +
                            request.getUrgency()
            );

            System.out.println(
                    "Status: " +
                            request.getStatus()
            );

            System.out.println(
                    "----------------------"
            );
        }
    }


    // RECORD DONATION

    public static void recordDonation() {

        System.out.println(
                "\n----- RECORD DONATION -----"
        );

        Donation donation =
                new Donation();

        System.out.print("Enter donor ID: ");

        donation.setDonorId(
                scanner.nextInt()
        );

        System.out.print("Enter request ID: ");

        donation.setRequestId(
                scanner.nextInt()
        );

        System.out.print("Enter units donated: ");

        donation.setUnitsDonated(
                scanner.nextInt()
        );

        scanner.nextLine();

        donationService.addDonation(
                donation
        );

        System.out.println(
                "Do you want to mark request as COMPLETED? (yes/no)"
        );

        String answer =
                scanner.nextLine();

        if (answer.equalsIgnoreCase("yes")) {

            bloodRequestService
                    .updateRequestStatus(
                            donation.getRequestId(),
                            "COMPLETED"
                    );
        }
    }

    // VIEW ALL DONATIONS

    public static void viewAllDonations() {

        List<Donation> donations =
                donationService.getAllDonations();

        System.out.println(
                "\n======= DONATION HISTORY ======="
        );

        for (Donation donation : donations) {

            System.out.println(
                    "Donation ID: " +
                            donation.getDonationId()
            );

            System.out.println(
                    "Donor ID: " +
                            donation.getDonorId()
            );

            System.out.println(
                    "Request ID: " +
                            donation.getRequestId()
            );

            System.out.println(
                    "Units Donated: " +
                            donation.getUnitsDonated()
            );

            System.out.println(
                    "Date & Time: " +
                            donation.getDonationDateTime()
            );

            System.out.println(
                    "----------------------"
            );
        }
    }


    // UPDATE REQUEST STATUS

    public static void updateRequestStatus() {

        System.out.print(
                "Enter request ID: "
        );

        int requestId =
                scanner.nextInt();

        scanner.nextLine();

        System.out.print(
                "Enter new status: "
        );

        String status =
                scanner.nextLine();

        bloodRequestService
                .updateRequestStatus(
                        requestId,
                        status
                );
    }


    
    // VIEW DONOR HISTORY

    public static void viewDonorHistory() {

        System.out.print(
                "Enter your donor ID: "
        );

        int donorId =
                scanner.nextInt();

        scanner.nextLine();

        List<Donation> donations =
                donationService
                        .getDonationsByDonorId(
                                donorId
                        );

        System.out.println(
                "\n===== MY DONATION HISTORY ====="
        );

        for (Donation donation : donations) {

            System.out.println(
                    "Donation ID: " +
                            donation.getDonationId()
            );

            System.out.println(
                    "Request ID: " +
                            donation.getRequestId()
            );

            System.out.println(
                    "Units Donated: " +
                            donation.getUnitsDonated()
            );

            System.out.println(
                    "Date: " +
                            donation.getDonationDateTime()
            );

            System.out.println(
                    "----------------------"
            );
        }
    }


    // =========================
    // VIEW REQUEST STATUS
    // =========================

    public static void viewRequestStatus() {

        System.out.print(
                "Enter request ID: "
        );

        int requestId =
                scanner.nextInt();

        scanner.nextLine();

        BloodRequest request =
                bloodRequestService
                        .getRequestById(
                                requestId
                        );

        if (request != null) {

            System.out.println(
                    "\nRequest ID: " +
                            request.getRequestId()
            );

            System.out.println(
                    "Blood Group: " +
                            request.getBloodGroup()
            );

            System.out.println(
                    "Units Required: " +
                            request.getUnitsRequired()
            );

            System.out.println(
                    "Status: " +
                            request.getStatus()
            );

        } else {

            System.out.println(
                    "Request not found!"
            );
        }
    }
}