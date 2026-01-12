class ChildCar extends p082.Car {
    public int load;
    public ChildCar(int load,String brand, String color, String speed) {
        super(brand, color, speed);
        this.load=load;
    }

    public void setload(int load) {
        this.load = load;
    }

    public int getload() {
        return load;
    }
}

public class p114 {
}
