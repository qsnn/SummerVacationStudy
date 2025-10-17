package Arraylist_demo.StudentSystem;

public class UserData {
    private String username;
    private String password;
    private String idCardNumber;
    private String phoneNumber;
    public UserData(){}
    public UserData(String username, String password, String idCardNumber, String phoneNumber) {
        this.username = username;
        this.password = password;
        this.idCardNumber = idCardNumber;
        this.phoneNumber = phoneNumber;
    }
    public String getUsername() {
        return username;
    }
    public String getPassword() {
        return password;
    }
    public String getIdCardNumber() {
        return idCardNumber;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public void setIdCardNumber(String idCardNumber) {
        this.idCardNumber = idCardNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

}
