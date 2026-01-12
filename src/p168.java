import java.util.Scanner;

public class p168 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String mailbox="wanglaoshi@qq.com";
        String password="56789";
        String userName,UserPwd;
        userName=scanner.next().trim();
        UserPwd=scanner.next().trim();
        if(userName==null||UserPwd==null) {
            System.out.println("用户名或密码不能为空");
            return;
        }
        if(!userName.equals(mailbox)){
            System.out.println("用户名错误,请重新输入");
        }
        else if(!UserPwd.equals(password)){
            System.out.println("密码错误,请重新输入");
        }
        else{
            int index=mailbox.indexOf("@");
            String name=mailbox.substring(0,index);
            System.out.println("登录成功");
        }
    }
}
