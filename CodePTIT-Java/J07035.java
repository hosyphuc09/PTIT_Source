import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
import java.text.*;
class MonHoc{
    private String ma,ten;
    private int tin;
    public MonHoc(String ma,String ten,int tin){
        this.ma=ma;
        this.ten=ten;
        this.tin=tin;
    }
    public String getMa(){
        return ma;
    }
    public String getTen(){
        return ten;
    }
}
class SinhVien{
    private String ma,ten,lop,email;
    public SinhVien(String ma,String ten,String lop,String email){
        this.ma=ma;
        this.ten=ten;
        this.lop=lop;
        this.email=email;
    }
    public String getMa(){
        return ma;
    }
    public String getTen(){
        return ten;
    }
    public String getLop(){
        return lop;
    }
    public String getEmail(){
        return email;
    }

}
class BangDiem{
    private String maSV,maMH;
    private double diem;
    private MonHoc mh;
    private SinhVien sv;
    public BangDiem(SinhVien sv,MonHoc mh,String maSV,String maMH,double diem){
        this.mh=mh;
        this.sv=sv;
        this.maSV=maSV;
        this.maMH=maMH;
        this.diem=diem;
    }
    public double getDiem(){
        return diem;
    }
    public String getMa(){
        return maSV;
    }
    public String getMaMon(){
        return maMH;
    }
    public String getTenM(){
        return mh.getTen();
    }
    @Override
    public String toString(){
        DecimalFormat df=new DecimalFormat("0.#");
        return maSV+" "+sv.getTen()+" "+sv.getLop()+" "+df.format(diem);
    }
}
public class J07035{
    public static String ChuanHoa(String s){
        return Character.toUpperCase(s.charAt(0))+s.substring(1).toLowerCase();
    }
    
    public static void main(String[] args) throws Exception{
        Scanner sc1=new Scanner(new File("SINHVIEN.in"));
        Scanner sc2=new Scanner(new File("MONHOC.in"));
        Scanner sc3=new Scanner(new File("BANGDIEM.in"));
        ArrayList<MonHoc> dsMH=new ArrayList<>();
        ArrayList<SinhVien> dsSV=new ArrayList<>();
        ArrayList<BangDiem> dsBD=new ArrayList<>();
        int t=Integer.parseInt(sc1.nextLine());
        while(t-->0){
            String ma=sc1.nextLine();
            String ten=sc1.nextLine();
            String lop=sc1.nextLine();
            String email=sc1.nextLine();
            String[] a=ten.split("\\s+");
            String tenM="";
            for(int i=0;i<a.length;i++){
                if(i>0){
                    tenM+=" ";
                }
                tenM+=ChuanHoa(a[i]);
            }
            dsSV.add(new SinhVien(ma, tenM, lop, email));
        }
        int t1=Integer.parseInt(sc2.nextLine());
        while(t1-->0){
            String ma=sc2.nextLine();
            String ten=sc2.nextLine();
            int tin=Integer.parseInt(sc2.nextLine());
            dsMH.add(new MonHoc(ma, ten, tin));
        }
        
        int k = sc3.nextInt();

while (k-- > 0) {
    String maSV = sc3.next();
    String maM = sc3.next();
    double diem = sc3.nextDouble();

    for (MonHoc x : dsMH) {
        for (SinhVien y : dsSV) {
            if (x.getMa().equals(maM) && y.getMa().equals(maSV)) {
                dsBD.add(new BangDiem(y, x, maSV, maM, diem));
            }
        }
    }
}
Collections.sort(dsBD,new Comparator<BangDiem>() {
            @Override
            public int compare(BangDiem a,BangDiem b){
                int c=Double.compare(b.getDiem(), a.getDiem());
                if(c!=0) return c;
                return a.getMa().compareTo(b.getMa());
             }
        });
int tt = sc3.nextInt();

while (tt-- > 0) {
    String ma = sc3.next();

    for (MonHoc x : dsMH) {
        if (x.getMa().equals(ma)) {
            System.out.println("BANG DIEM MON " + x.getTen() + ":");
            break;
        }
    }

    for (BangDiem x : dsBD) {
        if (x.getMaMon().equals(ma)) {
            System.out.println(x);
        }
    }
}}}