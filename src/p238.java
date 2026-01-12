import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class p238 {
    public static void main(String[] args) throws IOException {
        BufferedWriter bufferedWriter=new BufferedWriter(new FileWriter("BufferedWriterTest.txt"));
        bufferedWriter.write("I am a teacher");
        bufferedWriter.newLine();
        bufferedWriter.write("这是一个老师的文件.");
        bufferedWriter.close();
    }
}
