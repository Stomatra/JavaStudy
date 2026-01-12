public class p160 {
    public static void main(String[] args) {
        String mailbox="wanglaoshi@163.com";
        int index=mailbox.indexOf("@");
        if(index!=-1){
            System.out.println("您的邮箱正确!");
        }
        else{
            System.out.println("您的邮箱格式不正确!");
        }

        String url="C:\\bin\\exam05\\Example.java";
        int lastIndex=url.lastIndexOf("\\");
        if(lastIndex!=-1){
            //截取路径中的文件名
            String filename=url.substring(lastIndex+1);
            System.out.println("文件名是:"+filename);
        }
    }
}
