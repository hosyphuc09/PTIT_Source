import java.util.*;

import javax.naming.InitialContext;
public class bai6 {
    public static String chuanHoa(String s){
        String s1="";
        s1+=Character.toUpperCase(s.charAt(0));
        for(int i=1;i<s.length();i++){
            s1+=Character.toLowerCase(s.charAt(i));
        }
        return s1;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=Integer.parseInt(sc.nextLine().trim());
        while(t-->0){
            int k=Integer.parseInt(sc.nextLine().trim());
            if(k==1){
                String s=sc.nextLine().trim();
                String[] a=s.split("\\s+");
                for(int i=0;i<a.length;i++){
                    a[i]=chuanHoa(a[i]);
                }
                System.out.print(a[a.length-1]+" ");
                for(int i=0;i<a.length-1;i++){
                    System.out.print(a[i]+" ");
                }
                System.out.println();
            }else{
                String s=sc.nextLine().trim();
                String[] a=s.split("\\s+");
                for(int i=0;i<a.length;i++){
                    a[i]=chuanHoa(a[i]);
                }
                
                for(int i=1;i<a.length;i++){
                    System.out.print(a[i]+" ");
                }
                System.out.println(a[0]);
                
            }
        }
    }
}
