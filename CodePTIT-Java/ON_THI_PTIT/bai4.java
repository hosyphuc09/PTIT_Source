import java.util.*;

public class bai4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            String s=sc.next();
            long tich=1;
            long sum=0;
            for(int i=0;i<s.length();i++){
                if(i%2==0 && s.charAt(i)!='0'){
                    tich*=s.charAt(i)-'0';
                }else{
                    sum+=s.charAt(i)-'0';
                }
            }
            System.out.println(tich+" "+sum);
        }
    }
}
