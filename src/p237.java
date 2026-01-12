import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class p237 {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        String str;
        System.out.print("请输入任意字符串:");
        str=bufferedReader.readLine();
        System.out.println("你输入的字符串是:"+str);
        bufferedReader.close();
    }
}
