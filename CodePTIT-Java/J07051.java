import java.io.File;
import java.time.*;
import java.time.format.*;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Scanner;
class KhachHang{
    private String ma,ten,phong,ngayNhan,ngayTra;
    private long phi;
    public KhachHang(int ma,String ten,String phong,String ngayNhan,String ngayTra,long phi){
        this.ten=ten;
        this.phong=phong;
        this.ngayNhan=ngayNhan;
        this.ngayTra=ngayTra;
        this.phi=phi;
        this.ma=String.format("KH%02d", ma);
    }
    public long Gia(){
        char c=phong.charAt(0);
        if(c=='1') return 25;
        else if(c=='2') return 34;
        else if(c=='3') return 50;
        else return 80;
    }
    public long Tien(){
        return Ngay()*Gia()+phi;
    }
    public long Ngay(){
        DateTimeFormatter f=DateTimeFormatter.ofPattern("d/M/yyyy");
        LocalDate den=LocalDate.parse(ngayNhan,f);
        LocalDate di=LocalDate.parse(ngayTra,f);
        return ChronoUnit.DAYS.between(den, di)+1;
    }
    @Override
    public String toString(){
        return ma+" "+ten+" "+phong+" "+Ngay()+" "+Tien();
    }
}
public class J07051{
    public static String ChuanHoa(String s){
        return Character.toUpperCase(s.charAt(0))+s.substring(1).toLowerCase();
    }
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(new File("KHACHHANG.in"));
        ArrayList<KhachHang> ds=new ArrayList<>();
        int t=Integer.parseInt(sc.nextLine().trim());
        int dem=0;
        while(t-->0){
            dem++;
            String ten=sc.nextLine().trim();
            String phoong=sc.nextLine().trim();
            String ngayD=sc.nextLine().trim();
            String ngayDi=sc.nextLine().trim();
            long phi=Long.parseLong(sc.nextLine().trim());
            String[] a=ten.split("\\s+");
            String tenM="";
            for(int i=0;i<a.length;i++){
                if(i>0) tenM+=" ";
                tenM+=ChuanHoa(a[i]);
            }
            ds.add(new KhachHang(dem, tenM, phoong, ngayD, ngayDi, phi));
        }
        ds.sort((a,b)->Long.compare(b.Tien(),a.Tien()));
        for(KhachHang x:ds){
            System.out.println(x);
        }
    }
}