class Father{
    Father(){
        System.out.println("这是基类中的构造方法");
    }
}

class Son extends Father{
    Son(){
        super();
        System.out.println("这是子类中的构造方法");
    }
}

public class p128{
    public static void main(String[] args) {
        Son son=new Son();
    }
}
