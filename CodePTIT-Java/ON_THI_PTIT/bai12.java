import java.util.*;
public class bai12 {
    public static ArrayList<String> chuanHoa(ArrayList<Integer> a){
        ArrayList<String> list=new ArrayList<>();
        if(a.size()==0) return list;
        int x=a.get(0);
        int y=a.get(0);
        for(int i=1;i<a.size();i++){
            if(a.get(i)==x+1){
                x=a.get(i);
            }else{
                if(x==y){
                    list.add(String.valueOf(y));
                }else{
                    list.add(y+"-"+x);
                }
                x=a.get(i);
                y=a.get(i);
            }
        } 
        if(x==y) list.add(String.valueOf(y));
        else list.add(y+"-"+x);
        return list;
    }

public static String dinhDang(ArrayList<String> a){
    int n=a.size();
    if(n==0) return "";
    if(n==1) return a.get(0);
    StringBuilder sb=new StringBuilder();
    for(int i=0;i<n-1;i++){
        sb.append(a.get(i));
        if(i==n-2){
            sb.append(" and ");
        
        }else{
            sb.append(", ");
        }
    }
    sb.append(a.get(n-1));
    return sb.toString();
}
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int m=sc.nextInt();
    int[] a=new int[m];
    ArrayList<Integer> loi=new ArrayList<>();
    for(int i=0;i<m;i++){
        a[i]=sc.nextInt();
        loi.add(a[i]);
    }
    ArrayList<Integer> ok=new ArrayList<>();
    int j=0;
    for(int i=1;i<=n;i++){
        if(j<m && i==loi.get(j)){
            j++;
        }else{
            ok.add(i);
        }
    }
    ArrayList<String> enror=chuanHoa(loi);
    ArrayList<String> okk=chuanHoa(ok);
    System.out.println("Errors: "+dinhDang(enror));
    System.out.println("Correct: "+dinhDang(okk));
}}