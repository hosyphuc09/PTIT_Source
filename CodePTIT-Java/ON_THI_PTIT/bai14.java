import java.io.File;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class DanhSach{
    private String ma,ten,lop,email,sdt;
    public DanhSach(String ma,String ten,String lop,String email,String sdt){
        this.ma=ma;
        this.ten=ten;
        this.lop=lop;
        this.email=email;
        this.sdt="0"+sdt;
    }
    public String getMa(){
        return  ma;
    }
    public String getLop(){
        return lop;
    }

    @Override
    public String toString(){
        return ma+" "+ten+" "+lop+" "+email+" "+sdt;
    }
}
public class bai14{
    public static void main(String[] args) throws Exception{
        Scanner sc=new  Scanner(new File("DANHSACH.in"));
        ArrayList<DanhSach> ds=new ArrayList<>();
        while(sc.hasNext()){
            String ma=sc.nextLine();
            String ten=sc.nextLine();
            String lop=sc.nextLine();
            String email=sc.nextLine();
            String sdt=sc.nextLine();
            ds.add(new DanhSach(ma, ten, lop, email, sdt));
        }
        Collections.sort(ds,new Comparator<DanhSach>() {
            @Override
            public int compare(DanhSach a,DanhSach b){
                int c=a.getLop().compareTo(b.getLop());
                if(c!=0) return c;
                return a.getMa().compareTo(b.getMa());
            }
        });
        for(DanhSach x:ds){
            System.out.println(x);
        }
    }
}