interface Compare{
    public int isCompare(Compare other);
}

class RectanglePlus implements Compare{
    public int width =0;
    public int length=0;
    public Point origin;

    //无参构造方法
    public RectanglePlus(){
        origin=new Point(0,0);
    }

    //带有一个Point参数的构造方法
    public RectanglePlus(Point p) {
        origin = p;
    }

    //带有两个参数的构造方法
    public RectanglePlus(int w,int l){
        origin=new Point(0,0);
        width=w;
        length=l;
    }

    //带有三个参数的构造方法
    public RectanglePlus(int w,int l,Point p){
        origin=p;
        width=w;
        length=l;
    }

    public void move(int x,int y){
        origin.num1=x;
        origin.num2=y;
    }

    public int getArea(){
        return width*length;
    }

    public int isCompare(Compare other){
        RectanglePlus otherRect=(RectanglePlus)other;
        if(this.getArea()<otherRect.getArea()){
            return -1;
        }
        else if(this.getArea()>otherRect.getArea()){
            return 1;
        }
        else{
            return 0;
        }
    }
}

public class p175 {
    public static void main(String[] args) {
        RectanglePlus r1=new RectanglePlus(6,3);
        RectanglePlus r2=new RectanglePlus(4,8);
        int result=r1.isCompare(r2);
        switch (result){
            case -1:
                System.out.println("矩形r1的面积小于矩形r2的面积");
                break;
            case 1:
                System.out.println("矩形r1的面积大于矩形r2的面积");
                break;
            case 0:
                System.out.println("矩形r1的面积等于矩形r2的面积");
                break;
        }
    }
}
