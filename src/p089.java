class Point{
    public int num1=0;
    public int num2=0;
    public Point(int x, int y){
        num1=x;
        num2=y;
    }
}

class Rectangle{
    public int width=0;
    public int length=0;
    public Point origin;

    public Rectangle(){
        origin=new Point(0,0);
    }

    public Rectangle(Point p){
        origin = p;
    }

    public Rectangle(int num1,int num2){
        origin=new Point(0,0);
        width=num1;
        length=num2;
    }

    public Rectangle(Point p,int num1,int num2){
        origin=p;
        width=num1;
        length=num2;
    }

    public void move(int num1,int num2){
        origin.num1=num1;
        origin.num2=num2;
    }

    public int getArea(){
        return width*length;
    }
}

public class p089 {
    public static void main(String[] args) {
        Point po=new Point(11,22);
        Rectangle rectangle1=new Rectangle(po,20,10);
        Rectangle rectangle2=new Rectangle(20,10);
        System.out.println("Rectangle1的宽是:"+rectangle1.width);
        System.out.println("Rectangle1的长是:"+rectangle1.length);
        System.out.println("Rectangle1的面积是:"+rectangle1.getArea());

        rectangle2.origin=po;
        System.out.println("Rectangle2的X坐标是:"+rectangle2.origin.num1);
        System.out.println("Rectangle2的Y坐标是:"+rectangle2.origin.num2);

        rectangle2.move(30,40);
        System.out.println("Rectangle2移动后X坐标是:"+rectangle2.origin.num1);
        System.out.println("Rectangle2移动后Y坐标是:"+rectangle2.origin.num2);
    }
}
