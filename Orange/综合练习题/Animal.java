package 综合练习题;

public class Animal {
    private int age;
    private String colour;

    public Animal() {
    }

    public Animal(int age, String colour) {
        this.age = age;
        this.colour = colour;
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

    /**
     * 获取
     * @return colour
     */
    public String getColour() {
        return colour;
    }

    /**
     * 设置
     * @param colour
     */
    public void setColour(String colour) {
        this.colour = colour;
    }

    public String toString() {
        return "Animal{age = " + age + ", colour = " + colour + "}";
    }
    public void eat(String soumething){
        System.out.println("宠物在吃东西!");
    }
}
