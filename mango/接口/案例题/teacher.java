package 接口.案例题;

public abstract class teacher extends Person {
    public abstract void teach();

    public teacher() {
    }

    public teacher(String name, int age) {
        super(name, age);
    }
}
