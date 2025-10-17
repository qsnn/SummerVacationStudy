package Oop.JavaBean;

public class RegisterData
{
    private String username;
    private String password;
    private String passwordConfirmed;
    private String email;
    private String gender;
    private int age;
    public RegisterData(){
    }
    public RegisterData(String username, String password, String passwordConfirmed, String email,String gender,int age){
        this.username = username;
        this.password = password;
        this.passwordConfirmed = passwordConfirmed;
        this.email = email;
        this.gender = gender;
        this.age = age;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getUsername() {
        return username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public void setPasswordConfirmed(String passwordConfirmed) {
        this.passwordConfirmed = passwordConfirmed;
    }

    public String getPasswordConfirmed() {
        return passwordConfirmed;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail()
    {
        return email;
    }

    public void setGender(String gender)
    {
        this.gender = gender;
    }
    public String getGender(){
        return gender;
    }
    public void setAge(int age){
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}
