
import java.util.*;
public class bai1{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s1="";
        int max=-1;
        while(sc.hasNext()){
            String s=sc.next();
            if (s.length()>max){
                s1=s;
                max=s.length();
            }
        }
        System.out.println(s1+" - "+max);
    }
}