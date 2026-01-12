class Greet{
    public void toGreet(){
        System.out.println("Greetings!");
    }
}

class Hello extends Greet{
    public void toGreet(String name){
        System.out.println("Hello,"+name);
    }
}

public class p124 {
    public static void main(String[] args) {
        Hello hello=new Hello();
        hello.toGreet();
        hello.toGreet("Alice");
    }
}
