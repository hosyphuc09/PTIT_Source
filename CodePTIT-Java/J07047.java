import java.util.*;
import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
class KhachSan{
    private String ten;
    private char ma;
    private long gia;
    private double phi;
    public KhachSan(char ma,String ten,long gia,double phi){
        this.ma=ma;
        this.ten=ten;
        this.gia=gia;
        this.phi=phi;
    }
    public long getGia(){
        return gia;
    }
    public double getPhi(){
        return phi;
    }
    public char getMa(){
        return ma;
    }
}
class KhachHang{
    private String maK,ten,maP,ngayDen,ngayDi;
    private KhachSan ks;
    public KhachHang(KhachSan ks,int dem,String ten,String maP,String ngayDen,String ngayDi){
        this.maK=String.format("KH%02d",dem);
        
        this.ten=ten;
        this.maP=maP;
        this.ngayDen=ngayDen;
        this.ngayDi=ngayDi;
        this.ks=ks;
    }
    public long ThoiGian(){
        DateTimeFormatter f=DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate den=LocalDate.parse(ngayDen,f);
        LocalDate di=LocalDate.parse(ngayDi,f);
        long tg=ChronoUnit.DAYS.between(den, di);
        return Math.max(1,tg);
    }
    public double Tien(){
        double tien=ThoiGian()*ks.getGia();
        return tien*ks.getPhi()+tien;
    }
    public  double Giam(){
        long tg=ThoiGian();
        double giam=0;
        if(tg>=10 &&tg<20) giam=0.02;
        else if(tg>=20&&tg<30) giam=0.04;
        else if(tg>30) giam=0.06;
        else giam=0;
        return giam;

    }
    @Override
    public  String toString(){
        return maK+" "+ten+" "+maP+" "+ThoiGian()+" "+String.format("%.2f",Tien()-Giam()*Tien());
    }
}
public class J07047{
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(new File("DATA.in"));
        int t=Integer.parseInt(sc.nextLine());
        ArrayList<KhachSan> dsKS=new ArrayList<>();
        ArrayList<KhachHang> dsKH=new ArrayList<>();
        while(t-->0){
            String ma=sc.next();
            String ten=sc.next();
            long gia=sc.nextLong();
            double phi=Double.parseDouble(sc.nextLine());
            dsKS.add(new KhachSan(ma.charAt(0), ten, gia, phi));
        }
        int t1=Integer.parseInt(sc.nextLine());
        int dem=0;
        while(t1-->0){
            dem++;
            String ten=sc.nextLine();
            String ma=sc.nextLine();
            String ngayDen=sc.nextLine();
            String ngayDi=sc.nextLine();
            for(KhachSan x:dsKS){
                if(x.getMa()==ma.charAt(2)){
                    dsKH.add(new KhachHang(x, dem,ten, ma, ngayDen, ngayDi));
                }
            }
            
        }
        
        dsKH.sort((a,b)->Double.compare(b.ThoiGian(),a.ThoiGian()));
            for(KhachHang x:dsKH){
                System.out.println(x);
    }
}}