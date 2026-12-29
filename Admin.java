package model;
/*
 This class represents ONE Admin.

 It matches the data in the MySQL admins table.

 admins table
 ----------------------
 admin_id
 username
 password
*/
public class Admin {

    private int admin_id;
    private String username;
    private String password;

    public Admin() {
    }

    public Admin(int admin_id, String username, String password) {
        this.admin_id = admin_id;
        this.username = username;
        this.password = password;
    }

    public int getAdminId() {
        return admin_id;
    }

    public void setAdminId(int admin_id) {
        this.admin_id = admin_id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}