class Num{
    public static int num=0;
    Num(){
        num++;
    }
}

public class p095 {
    public static void main(String[] args) {
        System.out.println("创建Num类的对象前，num的值是:"+Num.num);
        Num n1=new Num();
        System.out.println("创建第1个Num类的对象后，num的值是:"+Num.num);
        Num n2=new Num();
        System.out.println("创建第2个Num类的对象后，num的值是:"+Num.num);
    }
}