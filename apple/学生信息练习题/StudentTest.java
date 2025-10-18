package 学生信息练习题;

public class StudentTest {
    public static void main(String[] args) {
        //1.创建一个数组用来存储学生信息
        Student  []arr = new Student[3];
        //2.创建学生对象
        Student s1=new Student("小美",18,001);
        Student s2=new Student("顶美",19,002);
        Student s3=new Student("小骚",20,003);


        //3.将学生对象放入数组
        arr[0]=s1;
        arr[1]=s2;
        arr[2]=s3;

        //要求1.再次添加一个学生对象,要进行学号的唯一性判断
        //读题拆解法: 要先有一个学生对象
        Student s4=new Student("顶骚",18,004);
        //把s4添加在数组里, 数组满了只能创建一个新数组 长度等于老数组+1
        //数组没满,直接添加就好了
        //id唯一性判断:id已存在 不用添加 id不存在才可以把学生添加在数组里
        boolean flag=contains(arr,s4.getId());
        if(flag){
            //存在 不能添加
            System.out.println("当前id已有学生使用,");
        }else{
            //不存在 可以添加 但是要看数组满没
              int count=getCount(arr);
              if(count== arr.length){
                  //等于已经存满 不等于就没存满
                  //用方法 创建一个新的数组 是老数组长度+1
                  //然后把老数组的元素拷贝到新数组
                  Student[]newArr=creatNewArr(arr);
                  //新数组多一个 元素都赋值过来 最后一个空的null
                  //我就可以把s4写在null
                  newArr[count]=s4;//这个count和下面是一个意思 理解
                  //要求2:添加完毕之后遍历所有学生的信息
                  //也有两种 newArr 和arr,我只打印有信息的 null我不打印
                  printArr(newArr);




              }else{
                  //没存满
                  //如果存了两个 count就是2 如果再存只能存在索引2 也就是count
                  arr[count]=s4;
                  printArr(arr);
              }

        } //要求3:通过id删除学生信息
        //如果存在就删除  不存在就提示删除失败 且遍历一哈
        int index=getIndex(arr,001);
        System.out.println(index);
        if(index>=0){
            arr[index]=null;
            printArr(arr);

        }else{
            System.out.println("当前id不存在删除失败");
        }
        //5.找到id为2的学生,如果存在把他年纪加1
        //先找到id为2的学生 看是否存在 存在年纪+1 不存在则提示不存在
        int index1=getIndex(arr,002);
        if(index1>=0){
           Student s=arr[index1];
           int newAge=s.getAge()+1;
           //把新年纪塞回去
            s.setAge(newAge);
            //遍历
            printArr(arr);
        }else{
            System.out.println("当前id不存在,修改不成功");
        }








    }
    //我要写一个方法判断id是否唯一
    //我学要新id和数组里的id
    //结果需要返回的 ..
    public static boolean contains(Student  []arr,int id){
        //循环 依次获得数组里的每个学生对象 在拿出他们的id来比较
        for (int i = 0; i < arr.length; i++) {
            Student s=arr[i];//依次获得每个学生对象
            //获得每个学生id
            if(s!=null && s.getId()==id){return true;}

        }return false;//当循环完了才可以判定所有id都和新id没重复 要写在循环外面
    }
    //我要定义一个方法用来判断数组里存了几个元素
    public static int getCount(Student  []arr){
        int count=0; //定义了个计数器来统计数组已经存了 好多元素了
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]!=null){
                count++;
            }
        }return count;
    }
    //我要写个方法创建一个新的数组 且拷贝老数组的元素
    public static Student[] creatNewArr(Student []arr){
        Student[]newArr=new Student[arr.length+1];
        //循环遍历得到老数组的每个元素
        for (int i = 0; i < arr.length; i++) {
            newArr[i]=arr[i];//老数组的元素添加在新数组当中
        }return newArr;
    }

    public static void printArr(Student[] arr){

        for (int i = 0; i < arr.length; i++) {
            Student s=arr[i];
            if(s!=null){
                System.out.println(s.getId()+"  "+s.getName()+"  "+s.getAge());
            }
        }
    }
    //我要写个方法用id找数组里的索引
    //我需要要id 和数组
    //调用处需要返回值
    public static int getIndex(Student  []arr,int id){
        for (int i = 0; i < arr.length; i++) {
            Student s=arr[i];
            if(s!=null && s.getId()==id){return i;}
        }//循环结束还没找到 那就不存在
        return -1;//-1索引根本不存在
    }
}
