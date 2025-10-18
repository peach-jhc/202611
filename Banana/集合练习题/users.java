package 集合练习题;

public class users {
    private String Username;
    private String Password;
    private String Number;
    private String Phonenumber;


    public users() {
    }

    public users(String Username, String Password, String Number, String Phonenumber) {
        this.Username = Username;
        this.Password = Password;
        this.Number = Number;
        this.Phonenumber = Phonenumber;
    }

    /**
     * 获取
     * @return Username
     */
    public String getUsername() {
        return Username;
    }

    /**
     * 设置
     * @param Username
     */
    public void setUsername(String Username) {
        this.Username = Username;
    }

    /**
     * 获取
     * @return Password
     */
    public String getPassword() {
        return Password;
    }

    /**
     * 设置
     * @param Password
     */
    public void setPassword(String Password) {
        this.Password = Password;
    }

    /**
     * 获取
     * @return Number
     */
    public String getNumber() {
        return Number;
    }

    /**
     * 设置
     * @param Number
     */
    public void setNumber(String Number) {
        this.Number = Number;
    }

    /**
     * 获取
     * @return Phonenumber
     */
    public String getPhonenumber() {
        return Phonenumber;
    }

    /**
     * 设置
     * @param Phonenumber
     */
    public void setPhonenumber(String Phonenumber) {
        this.Phonenumber = Phonenumber;
    }

    public String toString() {
        return "users{Username = " + Username + ", Password = " + Password + ", Number = " + Number + ", Phonenumber = " + Phonenumber + "}";
    }
}
