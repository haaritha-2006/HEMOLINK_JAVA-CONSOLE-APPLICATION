package model;
import java.time.LocalDate;
public class Donor{
    private int donor_id;
    private String name;
    private int age;
    private String gender;
    private String blood_group;
    private String phone_number;
    private String location;
    private boolean availability;
    private LocalDate last_donation_date;
    
    //no argument constructor
    public Donor(){
    }
    //parameterized constructor
    public Donor(int donor_id, String name, int age,
                 String gender, String blood_group,
                 String phone_number, String location,
                 boolean availability, LocalDate last_donation_date){
                    this.donor_id=donor_id;
                    this.name = name;
                    this.age = age;
                    this.gender = gender;
                    this.blood_group = blood_group;
                    this.phone_number = phone_number;
                    this.location = location;
                    this.availability = availability;
                    this.last_donation_date = last_donation_date;
                 }
/*
this.name = object's variable

name = incoming parameter

And this is true in both constructor and setter.

The only difference:

Constructor → initializes the object while creating it.
Setter → changes the object's value after creation.
*/
    public int getDonorId(){
        return donor_id;
    }
    public void setDonorId(int donor_id){
        this.donor_id=donor_id;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
    this.gender = gender;
    }
    public String getBloodGroup() {
        return blood_group;
    }

    public void setBloodGroup(String blood_group) {
        this.blood_group = blood_group;
    }

    public String getPhoneNumber() {
        return phone_number;
    }

    public void setPhoneNumber(String phone_number) {
        this.phone_number = phone_number;
    }

    public String getLocation() {
        return location;
    }
     public void setLocation(String location) {
        this.location = location;
    }

    public boolean isAvailability() {
        return availability;
    }

    public void setAvailability(boolean availability) {
        this.availability = availability;
    }

    public LocalDate getLastDonationDate() {
        return last_donation_date;
    }

    public void setLastDonationDate(LocalDate last_donation_date) {
        this.last_donation_date =last_donation_date ;
    }
}
