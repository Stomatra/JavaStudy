public class p162 {
    public static void main(String[] args) {
        String mailbox1="wanglaoshi@163.com";
        String mailbox2="wanglaoshi@163.com";
        String mailbox3=new String("wanglaoshi@163.com");

        boolean compare1=mailbox1.equals(mailbox2);

        boolean compare2=(mailbox1==mailbox2);

        boolean compare3=mailbox2.equals(mailbox3);

        boolean compare4=(mailbox2==mailbox3);

        System.out.println("mailbox1与mailbox2内容相同吗?"+compare1);
        System.out.println("mailbox1与mailbox2地址相同吗?"+compare2);
        System.out.println("mailbox2与mailbox3内容相同吗?"+compare3);
        System.out.println("mailbox2与mailbox3地址相同吗?"+compare4);
    }
}
