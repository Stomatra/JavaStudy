public class p167 {
    public static void main(String[] args) {
        String str="大江东去,浪淘尽,千古风流人物";
        StringBuilder builder=new StringBuilder(str);
        builder.reverse();
        System.out.println("原字符串是:"+str);
        System.out.println("新字符串是:"+builder);
    }
}
