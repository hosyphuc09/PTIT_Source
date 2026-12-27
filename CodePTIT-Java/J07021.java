import java.io.File;
import java.util.Scanner;

public class J07021 {
    public static String chuanHoa(String s){
        return Character.toUpperCase(s.charAt(0))+s.substring(1).toLowerCase();
    }
    public static void main(String[] args) throws Exception{
        Scanner sc=new Scanner(new File("DATA.in"));
        while(true){
            String s=sc.nextLine().trim();
            if(s.equals("END")) break;
            if(s.isEmpty()) continue;
            String[] a=s.split("\\s+");
            for(String x:a){
                System.out.print(chuanHoa(x)+" ");
            }
            System.out.println();
        }
    }
}
