class Car{
    private String brand;
    private String color;
    private double speed;

    public String getBrand() {
        return brand;
    }

    public String getColor() {
        return color;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }
}

public class p093 {
    public static void main(String[] args) {
        Car car=new Car();
        System.out.println("品牌:"+car.getBrand());
        System.out.println("颜色:"+car.getColor());
        System.out.println("速度:"+car.getSpeed()+"km/h");
    }
}
