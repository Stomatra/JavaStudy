public class p161 {
    public static void main(String[] args) {
        String oldMailbox="wanglaoshi@163.com";
        String mailbox=oldMailbox.replace("163","qq");
        String newMailbox=mailbox.replace("a","g");
        System.out.println("原邮箱是:"+oldMailbox);
        System.out.println("新邮箱是:"+newMailbox);
    }
}
