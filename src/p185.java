
class Person{
    int age;
    static String name="小红";
    public void eat(){
        System.out.println("我是Person类的非静态法");
    }
    public static void run(){
        System.out.println("我是Person类的静态方法");
    }
    public Heart getHeart(){
        new Heart().em=20;
        return new Heart();
    }

    static class Heart{
        static int age=18;
        int em=10;
        public static void say(){
            System.out.println("你好"+name);
        }
        public String beat(){
            new Person().eat();
            run();
            return "年龄"+age+"岁"+"心脏在跳";
        }
    }

}

public class p185{
    public static void main(String[] args){
        Person p=new Person();
        p.age=20;
        Person.Heart.say();
        Person.Heart myHeat=new Person.Heart();
        System.out.println(myHeat.beat());
    }
}
