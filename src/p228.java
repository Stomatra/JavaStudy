import java.io.FileInputStream;
import java.io.IOException;

public class p228 {
    public static void main(String[] args){
        try{
            FileInputStream fis=new FileInputStream("example.com");
            int len=512;
            byte[] b=new byte[len];
            while((fis.read(b,0,len))!=-1){
                System.out.print(new String(b));
            }
            System.out.println();
            fis.close();
        }catch(IOException e){
            System.out.println(e);
        }
    }
}
