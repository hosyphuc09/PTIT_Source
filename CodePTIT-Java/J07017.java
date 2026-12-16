import java.io.*;
import java.util.*;
class Pair<T1,T2>{
    private T1 so1;
    private T2 so2;
    public Pair(T1 so1,T2 so2){
        this.so1=so1;
        this.so2=so2;
    }
    public boolean isPrime(){
        int n1=(Integer)so1;
        int n2=(Integer)so2;
        if(n1<2 || n2<2) return false;
        for(int i=2;i<=Math.sqrt(n1);i++){
            if(n1%i==0) return false;
        }
        for(int i=2;i<=Math.sqrt(n2);i++){
            if(n2%i==0) return false;
        }
        return true;
    }
    @Override 
    public String toString(){
        return so1+" "+so2;
    }
}
public class J07017{
    public static void main(String[] args) throws IOException{
        Scanner sc=new Scanner(new File("DATA.in"));
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            boolean check=false;
            for(int i=2;i<=2*Math.sqrt(n);i++){
                Pair<Integer,Integer> p=new Pair<>(i,n-i);
                if(p.isPrime()){
                    System.out.println(p);
                    check=true;
                    break;
                }
            }
            if(!check) System.out.println(-1);
        }
    }
}