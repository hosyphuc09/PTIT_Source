import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class MonHoc{
    private String ma,ten;
    private int tin;
    public MonHoc(String ma,String ten,int tin){
        this.ma=ma;
        this.ten=ten;
        this.tin=tin;
    }
    public String getTen(){
        return ten;
    }
    @Override
    public String toString(){
        return ma+" "+ten+" "+tin;
    }
}
public class J07034{
    public static void main(String[] args) throws Exception{
        Scanner sc=new Scanner(new File("MONHOC.in"));
        int t=Integer.parseInt(sc.nextLine().trim());
        ArrayList<MonHoc> ds=new ArrayList<>();
        while(t-->0){
            String ma=sc.nextLine();
            String ten=sc.nextLine();
            int tin=Integer.parseInt(sc.nextLine());
            ds.add(new MonHoc(ma, ten, tin));
        }
        ds.sort((a,b)->a.getTen().compareTo(b.getTen()));
        for(MonHoc x:ds){
            System.out.println(x);
        }
    }
}