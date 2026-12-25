import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class bai8 {
    public static void main(String[] args) {
        Scanner  sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int[] a=new int[n];
            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
            }
            HashMap<Integer,Integer> map=new HashMap<>();
            ArrayList<Integer> list=new ArrayList<>();
            for(int x:a){
                if(!map.containsKey(x)){
                    map.put(x,1);
                    list.add(x);
                }else{
                    map.put(x,map.get(x)+1);
                }
            }
            list.sort((x,y)-> map.get(y)-map.get(x));
            for(int x:list){
                for(int j=0;j<map.get(x);j++){
                    System.out.print(x+" ");
                }
            }
            System.out.println();
        }
    }
}
