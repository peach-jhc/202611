package 中练习;

public class Test99 {
    public static void main(String[] args) {
        Lecturer L = new Lecturer("1","冯国梅",20000.0);
        L.teach();

        System.out.println(L.getId()+","+ L.getName()+","+ L.getSalary());
        L.work();

        System.out.println("========================");
        Tutor T = new Tutor("2","妮妮",60000);
        T.teach();

        System.out.println(T.getId()+","+ T.getName()+","+ T.getSalary());
        T.work();
        System.out.println("========================");
        Maintainer M = new Maintainer();
        M.research();
        M.setId("727");
        M.setName("吉航程");
        M.setSalary(880000)
        ;
        M.setBonus(990000);

        System.out.println(M.getId()+","+ M.getName()+","+ M.getSalary()+  ","+M.getBonus());
        M.work();
        System.out.println("========================");
        Buyer B = new Buyer();
        M.research();
        B.setId("3");
        B.setName("波比");
        B.setSalary(880000);

        System.out.println(B.getId()+","+ B.getName()+","+ B.getSalary());
        B.work();
    }
}
