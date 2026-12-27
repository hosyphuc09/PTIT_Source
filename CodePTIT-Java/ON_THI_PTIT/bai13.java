import java.util.Scanner;

public class bai13 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long sum=0;
        while(sc.hasNext()){
            String s=sc.next();
            boolean f=false;
            for(int i=0;i<s.length();i++){
                if(!Character.isDigit(s.charAt(i))){
                    f=true;
                    break;
                }
            }
            if(f){
                continue;
            }
            try{
                long so=Long.parseLong(s);
                if(so>Integer.MAX_VALUE){
                    sum+=so;
                }
            }catch(NumberFormatException e){

            }
        }
        System.out.println(sum);
    }
}
