package 不可变集合;

public class 知识点72 {
    //总结
    //Stream流的作用:集合了Lambda表达式,简化集合,数组操作
    //Stream流的使用步骤:获取流对象--->使用中间方法处理--->使用终结方法

    //如何获取Stream的对象?
    //单列:colleions里面获取
    //双列:不能直接获取,要把键或者键值对放入set 然后获取
    //数组:Arrays里面
    //零散数据的:Stream接口中的of方法

    //常见的方法:
    //中间:filter limit skip distinct concat map
    //终结:forEach count collect
}
