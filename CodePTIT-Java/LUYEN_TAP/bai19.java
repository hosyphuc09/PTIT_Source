import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class SinhVien implements Comparable<SinhVien>{
    private String ma,ten,lop;
    public SinhVien(String ma,String ten,String lop){
        this.ma=ma;
        this.ten=ten;
        this.lop=lop;
    }
    @Override
    public int compareTo(SinhVien o){
        String[] a=this.ten.split("\\s+");
        String[] b=o.ten.split("\\s+");
        int c=a[a.length-1].compareTo(b[b.length-1]);
        if(c!=0) return c;
        String hodem1=ten.substring(0,ten.lastIndexOf(" "));
        String hodem2=o.ten.substring(0,o.ten.lastIndexOf(" "));
        c=hodem1.compareTo(hodem2);
        if(c!=0) return c;
        return ma.compareTo(o.ma);
    }
    @Override
    public String toString(){
        return ma+" "+ten+" "+lop;
    }
}
public class bai19{
    public static void main(String[] args) throws Exception{
        Scanner sc=new Scanner(System.in);
        int n=Integer.parseInt(sc.nextLine().trim());
        List<SinhVien> ds=new ArrayList<>();
        while(n-->0){
            ds.add(new SinhVien(sc.nextLine().trim(),sc.nextLine().trim(),sc.nextLine().trim()));
            Collections.sort(ds);
            ds.forEach(System.out::println);
        }
    }
}