public class p082 {
    public static class Drawing{
        public void draw(int i){

        }
        public void draw(double f){

        }
        public void draw(String s){

        }
    }

    public static class Car{
        private String brand;
        private String color;
        private String speed;

        public Car(String brand, String color, String speed){
            this.brand = brand;
            this.color = color;
            this.speed = speed;
        }
    }

    public static void main(String[] args) {
        Car car = new Car("BMW", "Red", "220km/h");
    }
}
