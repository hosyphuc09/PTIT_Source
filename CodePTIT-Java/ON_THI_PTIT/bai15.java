import java.util.Scanner;

public class bai15 {
    public static String ChuanHoa(String s){
        return Character.toUpperCase(s.charAt(0))+s.substring(1).toLowerCase();
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        while (sc.hasNext()) {
            String s=sc.nextLine().trim();
            if(s.equals("END")){
                break;
            }
            String[] a=s.split("\\s+");
            for(String x:a){
                System.out.print(ChuanHoa(x)+" ");
            }
            System.out.println();
        }
    }
}
