import java.io.IOException;
import java.io.PrintStream;
import java.util.Random;

public class p239 {
    public static void main(String[] args) throws IOException {
        PrintStream printStream = new PrintStream("PrintStreamTest.txt");
        Random random = new Random();
        int num;
        for(int i=0;i<10;i++){
            num=random.nextInt(100);
            printStream.print(num+'\t');
        }
        printStream.close();
    }
}
