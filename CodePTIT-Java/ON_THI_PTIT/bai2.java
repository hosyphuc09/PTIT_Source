import java.util.*;
public class bai2 {
    public static int Tong(int n){
        while(true){
            if(n>=0 &&n<=9){
                break;
            }
            int sum=0;
            while(n>0){
                int temp=n%10;
                sum+=temp;
                n/=10;
            }
            n=sum;
        }
        return n;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0){
            String s=sc.next();
            ArrayList<Character> ss=new ArrayList<>();
            ArrayList<Integer> a=new ArrayList<>();
            int tong=0;
            for(int i=0;i<s.length();i++){
                if(s.charAt(i)>='A' && s.charAt(i)<='Z'){
                    ss.add(s.charAt(i));
                }else{
                    a.add(s.charAt(i)-'0');
                    tong+=s.charAt(i)-'0';
                }
            }
            Collections.sort(ss);
            StringBuilder res=new StringBuilder();
            for(char x : ss){
                res.append(x);
            }
            int sum=Tong(tong);
            res.append(tong);
            System.out.println(res);
        }
    }
}
