import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class SanPham{
    private String ma,ten;
    private long gia,han;
    public SanPham(String ma,String ten,long gia,long han){
        this.ma=ma;
        this.ten=ten;
        this.gia=gia;
        this.han=han;
    }
    public long getGia(){
        return gia;
    }
    public String getMa(){
        return ma;
    }
    @Override
    public String toString(){
        return ma+" "+ten+" "+gia+" "+han;
    }
}
public class J07048{
    public static void main(String[] args) throws Exception{
        Scanner sc=new Scanner(new File("SANPHAM.in"));
        int t=Integer.parseInt(sc.nextLine());
        ArrayList<SanPham> ds=new ArrayList<>();
        while(t-->0){
            String ma=sc.nextLine();
            String ten=sc.nextLine();
            long gia=Long.parseLong(sc.nextLine());
            long han=Long.parseLong(sc.nextLine());
            ds.add(new SanPham(ma, ten, gia, han));
        }
        Collections.sort(ds,new Comparator<SanPham>() {
           @Override
           public int compare(SanPham a,SanPham b){
            int c=Long.compare(b.getGia(),a.getGia());
            if(c!=0) return c;
            return a.getMa().compareTo(b.getMa());
           } 
        });
        for(SanPham x:ds){
            System.out.println(x);
        }
    }
}