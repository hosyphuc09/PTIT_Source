
import java.util.*;

public class bai11 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        float[] a=new float[n];
        float sum=0;
        for(int i=0;i<n;i++){
            a[i]=sc.nextFloat();
        }
        Arrays.sort(a);
        float max=a[0];
        float min=a[n-1];
        int dem=0;
        for(int i=1;i<n-1;i++){
            if(a[i]!=max &&a[i]!=min){
                dem++;
                sum+=a[i];
        }}
        System.out.println(String.format("%.2f",sum/dem));
    }
}
