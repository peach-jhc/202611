package 仓库库存练习题;

public class Gods {
     private String ID;
     private String name;
     private int price;
     private int count;


    public Gods() {
    }

    public Gods(String ID, String name, int price, int count) {
        this.ID = ID;
        this.name = name;
        this.price = price;
        this.count = count;
    }


    public String getID() {
        return ID;
    }


    public void setID(String ID) {
        this.ID = ID;
    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public int getPrice() {
        return price;
    }


    public void setPrice(int price) {
        this.price = price;
    }


    public int getCount() {
        return count;
    }


    public void setCount(int count) {
        this.count = count;
    }

    public String toString() {
        return "仓库库存练习题.Gods{ID = " + ID + ", name = " + name + ", price = " + price + ", count = " + count + "}";
    }
}
