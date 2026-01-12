import java.util.Scanner;

public class p169 {
    public static void main(String[] args) {
        //设置敏感词
        //需要屏蔽的敏感词
        String arr1[]={"山寨","敏感","gta"};
        //需要替换的敏感词
        String arr2[]={"暴力","毒品","赌博"};

        Scanner sca=new Scanner(System.in);
        String[] arr3=new String[3];
        arr3[0]=sca.next().trim();
        if(arr3.length<1){
            System.out.println("输入不能为空");
            return;
        }
        String s=arr3[0];
        for(int i=0;i<arr1.length;i++){
            int index=s.indexOf(arr1[i]);
            if(index!=-1){
                s=s.replaceAll(arr1[i],"");
            }
        }

        for(int i=0;i<arr2.length;i++){
            int index=s.indexOf(arr2[i]);
            if(index!=-1){
                s=s.replaceAll(arr2[i],"***");
            }
        }

        System.out.println("处理后的字符串是:"+s);
    }
}
