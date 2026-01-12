import java.util.Scanner;

public class p241 {
    public static void main(String[] args) {
        System.out.println("请输入多个数值,并用空格进行分隔");
        System.out.println("最后输入一个非数字字符,结束输入操作");
        Scanner scanner=new Scanner(System.in);
        double sum=0;
        int count=0;
        while(scanner.hasNextDouble()){
            double d=scanner.nextDouble();
            count++;
            sum+=d;
        }
        System.out.println("多个数值的总和为:"+sum);
        System.out.println("平均值为:"+sum/count);
        scanner.close();
    }
}
