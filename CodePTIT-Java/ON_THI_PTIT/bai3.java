import java.util.*;

public class bai3 {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            long x=sc.nextLong();
            long max=-1;
            for(long i=2;i*i<=x;i++){
                if(x%i==0){
                    max=i;
                    while(x%i==0){
                        x/=i;
                    }
                }
            }
            if (x>1){
                max=x;
            }
            System.out.println(max);
        }
    }
}
