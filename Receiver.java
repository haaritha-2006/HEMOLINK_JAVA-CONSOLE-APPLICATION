package model;

public class Receiver {

    private int receiver_id;
    private String name;
    private int age;
    private String gender;
    private String blood_group;
    private String phone_number;
    private String location;

    // no argument constructor
    public Receiver() {
    }

    // parameterized constructor
    public Receiver(int receiver_id, String name, int age,
                    String gender, String blood_group,
                    String phone_number, String location) {

        this.receiver_id = receiver_id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.blood_group = blood_group;
        this.phone_number = phone_number;
        this.location = location;
    }

    public int getReceiverId() {
        return receiver_id;
    }

    public void setReceiverId(int receiver_id) {
        this.receiver_id = receiver_id;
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
}