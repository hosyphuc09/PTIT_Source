import java.io.File;
import java.util.Scanner;

public class bai18 {
    public static void main(String[] args) throws Exception{
        Scanner sc=new Scanner(new File("VANBAN.in"));
        int dong=0;
        int tu=0;
        int kyTu=0;
        while(sc.hasNextLine()){
            dong++;
            String s=sc.nextLine();
            String[] a=s.split(" ");
            
            if(s!="") tu+=a.length;
            for(String x:a){
                kyTu+=x.length();
            }
        }
        System.out.println("So dong: "+dong);
        System.out.println("So tu: "+tu);
        System.out.println("So ky tu: "+kyTu);
    }
}
