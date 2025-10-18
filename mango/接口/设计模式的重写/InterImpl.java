package 接口.设计模式的重写;

public class InterImpl extends InterAdapt {
    //我需要用哪个我就重写哪个


    @Override
    public void method5() {
        System.out.println("要用方法5就重写方法5");
    }
}
