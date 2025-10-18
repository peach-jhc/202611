public class User {
    //属性:用户名 密码 邮箱 性别 年纪
    private String username;
    private String password;
    private String eamil;
    private String gender;
    private int age;

    public User() {
    }

    public User(String username, String password, String eamil, String gender, int age) {
        this.username = username;
        this.password = password;
        this.eamil = eamil;
        this.gender = gender;
        this.age = age;
    }

    /**
     * 获取
     * @return username
     */
    public String getUsername() {
        return username;
    }

    /**
     * 设置
     * @param username
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * 获取
     * @return password
     */
    public String getPassword() {
        return password;
    }

    /**
     * 设置
     * @param password
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * 获取
     * @return eamil
     */
    public String getEamil() {
        return eamil;
    }

    /**
     * 设置
     * @param eamil
     */
    public void setEamil(String eamil) {
        this.eamil = eamil;
    }

    /**
     * 获取
     * @return gender
     */
    public String getGender() {
        return gender;
    }

    /**
     * 设置
     * @param gender
     */
    public void setGender(String gender) {
        this.gender = gender;
    }

    /**
     * 获取
     * @return age
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置
     * @param age
     */
    public void setAge(int age) {
        this.age = age;
    }



    //空参
    //快捷键:alt+Fn+insert +第一个+none

    //插件 最快的! PTG 1秒生成保准Javabean


    //类名需要见到名字知道意思
    //成员变量都需要用private修饰
    //空参 全参两种够长方法都需要
    //每个成员的set和get方法
    //如果有其他行为也要写上 没就省略

}
