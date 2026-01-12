public class p166 {
    public static void main(String[] args) {
        String s="大江东去,浪淘尽,千古风流人物";
        int length=s.length();
        char[] arr1=new char[length];
        char[] arr2=new char[length];
        for(int i=0;i<length;i++){
            arr1[i]=s.charAt(i);
        }
        for(int i=0;i<length;i++){
            arr2[length-i-1]=s.charAt(i);
        }
        String s2=new String(arr2);
        System.out.println("原字符串是:"+s);
        System.out.println("反转后字符串是:"+s2);
    }
}
