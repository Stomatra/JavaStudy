import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class p230 {
    public  static void main(String[] args) {
        try{
            FileInputStream fis=new FileInputStream("example.txt");
            FileOutputStream fos=new FileOutputStream("example_copy.txt");
            BufferedInputStream bis=new BufferedInputStream(fis);
            BufferedOutputStream bos=new BufferedOutputStream(fos);
            int len=512;
            byte[] b=new byte[len];
            while((bis.read(b,0,len))!=-1){
                bos.write(b,0,len);
            }
            bos.flush();
            bos.close();
            fos.close();
            bis.close();
            fis.close();
        }catch(ArrayIndexOutOfBoundsException e){
            e.printStackTrace();
        }catch (Exception e){
            System.out.println(e);
        }
    }
}
