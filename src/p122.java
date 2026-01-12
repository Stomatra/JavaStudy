class Cat{
    public static void staticMethod(){
        System.out.println("这是Cat类的静态方法");
    }
    public void instanceMethod(){
        System.out.println("这是Cat类的实例方法");
    }
}

class MyCat extends Cat{
    public static void staticMethod(){
        System.out.println("这是myCat类的静态方法");
    }
    public void instanceMethod() {
        System.out.println("这是myCat类的实例方法");
    }
}

public class p122 {
    public static void main(String[] args) {
        MyCat mycat=new MyCat();
        Cat cat=new MyCat();
        Cat.staticMethod();
        MyCat.staticMethod();
        cat.instanceMethod();
        mycat.instanceMethod();
    }
}
