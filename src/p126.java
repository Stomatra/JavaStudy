class Animal{
    public void eat(){
        System.out.println("Animal is eating");
    }
}

class Mouse extends Animal{
    public void eat(){
        super.eat();
        System.out.println("Mouse is eating");
    }
}

public class p126 {
    public static void main(String[] args) {
        Mouse mouse=new Mouse();
        mouse.eat();
    }
}
