import java.io.File;
import java.util.Scanner;
import java.util.TreeSet;

public class bai17 {
    public static void main(String[] args) throws Exception {
        Scanner sc= new Scanner(new File("DATA.in"));
        TreeSet<String> set=new TreeSet<>();
        while (sc.hasNext()) {
            
        String s=sc.next();
        boolean f=false;
        
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                f=true;
            }
        }
        if (f&&s.length()<9){
            continue;
        }  
        set.add(s);
    }
    for(String s:set){
        System.out.print(s+" ");
    }
    System.out.println();
}}
