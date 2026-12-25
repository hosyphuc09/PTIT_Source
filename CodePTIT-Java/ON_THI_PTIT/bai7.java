import java.util.*;
public class bai7 {
    public static int solve(String a,String b){
        int n=a.length();
        for(int i=0;i<n;i++){
            String res=a.substring(i)+a.substring(0,i);
            if(res.equals(b)){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String[] s=new String[n];
        for (int i=0;i<n;i++){
            s[i]=sc.next();
        }
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            boolean f=false;
            int sum=0;
            for(int j=0;j<n;j++){
                int k=solve(s[j],s[i]);
                if(k==-1){
                    f=true;
                    break;
                }
                sum+=k;
            }
            if(!f){
                ans=Math.min(ans, sum);
            }
        }
        if(ans==Integer.MAX_VALUE){
            System.out.println("-1");
        }else{
            System.out.println(ans);
        }
    }
}
