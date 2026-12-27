
import java.util.*;
import java.util.TreeSet;

public class bai9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        TreeSet<String> list=new TreeSet<>();
        while(sc.hasNext()){
            String s=sc.next();
            String[] a=s.split(":");
            if(a.length!=3) continue;
            if(a[0].length()!=2 || a[1].length()!=2 || a[2].length()<2){
                continue;
            }
            try{
                int gio=Integer.parseInt(a[0]);
                int phut=Integer.parseInt(a[1]);
                int giay=Integer.parseInt(a[2].substring(0,2));
                
                if((gio>=0&&gio<24)&&(phut>=0&&phut<60)&&giay>=0&&giay<60){
                    String s1=a[0]+":"+a[1]+":"+a[2].substring(0,2);
                
                list.add(s1);
                }
            }catch(NumberFormatException e){
                continue;
            }
        }
        for(String x:list){
            System.out.println(x);
        }
    }
}
