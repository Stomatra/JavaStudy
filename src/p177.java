interface Circle{
    float PI=3.14f;
    float getArea();
    float getGirth();
}

interface CirclePlus{
    float PI=3.14159f;
    float getArea();
    void draw();
}

class DrawGraph implements Circle,CirclePlus{
    private float radius;

    public DrawGraph(float r){
        radius=r;
    }

    @Override
    public float getArea() {
        return Circle.PI*radius*radius;
    }

    @Override
    public float getGirth() {
        return 2*CirclePlus.PI*radius;
    }

    @Override
    public void draw(){
        System.out.println("Drawing Circle");
    }
}

public class p177 {
    public static void main(String[] args) {
        DrawGraph dg=new DrawGraph(5);
        float area=dg.getArea();
        System.out.println("Area is:"+area);

        float girth=dg.getGirth();
        System.out.println("Girth is:"+girth);

        dg.draw();
    }
}
