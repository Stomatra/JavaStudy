import java.util.Arrays;

public class p158 {
    public static void main(String[] args) {
        String str="hello,my name is Bin,I am 32 years old.";
        System.out.println("原始字符串为:\""+str+"\"");
        //使用逗号分割字符串
        String[] strArr=str.split(",");
        System.out.println("使用逗号分割后的字符串数组为:");
        for(String s:strArr) {
            System.out.println(s);
        }
        System.out.println();
        //使用字符m拆分字符串
        strArr=str.split("m");
        System.out.println("使用字符m分割后的字符串数组为:");
        for(String s:strArr) {
            System.out.println(s);
        }
        System.out.println();
        System.out.println("原始字符串从第二个到第五个的字符序列为:");
        //输出子字符串
        System.out.println(str.substring(2,6));

        System.out.println("原始字符串转换为大写字母以后:");
        //转换为大写字母
        System.out.println(str.toUpperCase());

        System.out.println("原始字符串转换为小写字母以后:");
        //转换为小写字母
        System.out.println(str.toLowerCase());
    }
}
