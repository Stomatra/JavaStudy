import java.io.FileOutputStream;

public class p229 {
    public static void main(String[] args) {
        try{
            System.out.println("请输入保存文件内容:");
            int len1,len2;
            byte[] b=new byte[512];
            len2=System.in.read(b);
            FileOutputStream fos=new FileOutputStream("example.txt");
            fos.write(b,0,len2);
            fos.close();
            System.out.println("文件保存成功!");
        }catch(Exception e){
            System.out.println(e);
        }
    }
}
