import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.*;
class MonHoc{
    private String ma,ten,hinhThuc;
    public MonHoc(String ma,String ten,String hinhThuc){
        this.ma=ma;
        this.ten=ten;
        this.hinhThuc=hinhThuc;
    }
    public String getMa(){
        return ma;
    }
    public String getTen(){
        return ten;
    }
}
class CaThi{
    private String ma,ngay,gio,phong;
    public CaThi(int  ma,String ngay,String gio,String phong){
        this.ma=String.format("C%03d",ma);
        this.ngay=ngay;
        this.gio=gio;
        this.phong=phong;
    }
    public String getNgay(){
        return ngay;
    }
    public String getGio(){
        return gio;
    }
    public String getPhong(){
        return phong;
    }
    public String getMa(){
        return ma;
    }
}
class LichThi{
    private String maCa,maMon,nhom;
    private int soLuong;
    private CaThi ct;
    private MonHoc mh;
    public LichThi(String maCa,String maMon,String nhom,int soLuong,CaThi ct,MonHoc mh){
        this.maCa=maCa;
        this.maMon=maMon;
        this.nhom=nhom;
        this.soLuong=soLuong;
        this.mh=mh;
        this.ct=ct;
    }
    public String TG(){
        return ct.getNgay()+" "+ct.getGio();
    }
    public String getCa(){
        return ct.getMa();
    }
    @Override
    public String toString(){
        return ct.getNgay()+" "+ct.getGio()+" "+ct.getPhong()+" "
        +mh.getTen()+" "+nhom+" "+soLuong;
    }
}
public class J07060{
    public static void main(String[] args) throws Exception{
        Scanner sc1=new Scanner(new File("MONTHI.in"));
        ArrayList<MonHoc> dsMH=new ArrayList<>();
        ArrayList<CaThi> dsCT=new ArrayList<>();
        ArrayList<LichThi> dsLT=new ArrayList<>();
        int t=Integer.parseInt(sc1.nextLine());
        while(t-->0){
            String ma=sc1.nextLine();
            String ten=sc1.nextLine();
            String hinhThuc=sc1.nextLine();
            dsMH.add(new MonHoc(ma, ten, hinhThuc));
        }
        Scanner sc2=new Scanner(new File("CATHI.in"));
        int t1=Integer.parseInt(sc2.nextLine());
        int dem=0;
        while(t1-->0){
            dem++;
            String ngay=sc2.nextLine();
            String gio=sc2.nextLine();
            String phong=sc2.nextLine();
            dsCT.add(new CaThi(dem, ngay, gio, phong));
        }
        Scanner sc3=new Scanner(new File("LICHTHI.in"));
        int k=Integer.parseInt(sc3.nextLine());
        while(k-->0){
            String maC=sc3.next();
            String maM=sc3.next();
            String nhom=sc3.next();
            int soLuong=sc3.nextInt();
            for(MonHoc x:dsMH){
                for(CaThi y:dsCT){
                    if(x.getMa().equals(maM)&&y.getMa().equals(maC)){
                        dsLT.add(new LichThi(maC, maM, nhom, soLuong,y,x));
                    }
                }
            }
        }
        Collections.sort(dsLT,new Comparator<LichThi>() {
            @Override
            public int compare(LichThi a,LichThi b){
                DateTimeFormatter f=DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
                int c=LocalDateTime.parse(a.TG(),f).compareTo(LocalDateTime.parse(b.TG(),f));
                if(c!=0) return c;
                return a.getCa().compareTo(b.getCa());
            }
        });
        for(LichThi x:dsLT){
            System.out.println(x);
        }
    }
}