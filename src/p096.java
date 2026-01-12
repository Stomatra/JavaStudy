class Car1{
    private String brand;
    private String color;
    private double speed;
    private int id;
    private static int count=0;

    public Car1(String brand, String color, double speed){
        this.brand=brand;
        this.color=color;
        this.speed=speed;
        count++;
        this.id=count;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getId(){
        return id;
    }

}

public class p096{
}
