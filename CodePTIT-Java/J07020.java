import java.io.File;

import java.util.ArrayList;
import java.util.Scanner;

class KhachHang{
    private String ma,tenKH,gioiT,ngaySinh,diaChi;
    public KhachHang(int ma,String tenKH,String gioiT,String ngaySinh,String diaChi){
        this.ma=String.format("KH%03d",ma);
        this.tenKH=tenKH;
        this.gioiT=gioiT;
        this.ngaySinh=ngaySinh;
        this.diaChi=diaChi;
    }
    public String getDiaChi(){
        return diaChi;
    }
    public String getTenKH(){
        return  tenKH;
    }
    public String getMaKH(){
        return ma;
    }
}
class MatHang{
    private String ma,tenMH,donVi;
    private long giaM,giaB;
    public MatHang(int ma,String tenMH,String donVi,long giaB,long giaM){
        this.ma=String.format("MH%03d",ma);
        this.tenMH=tenMH;
        this.donVi=donVi;
        this.giaB=giaB;
        this.giaM=giaM;
    }
    public String getMaMH(){
        return ma;
    }
    public long getGiaM(){
        return giaM;
    }
    public long getGiaB(){
        return giaB;
    }
    public String getMa(){
        return ma;
    }
    public String getTenMH(){
        return tenMH;
    }
    public String getDonVi(){
        return donVi;
    }
}
class HoaDon{
    private String maHD,KH,MH;
    private long soLuong;
    private MatHang mh;
    private KhachHang kh;
    public HoaDon(int maHD,String KH,String MH,long soLuong,MatHang mh,KhachHang kh ){
        this.maHD=String.format("HD%03d",maHD);
        this.KH=KH;
        this.MH=MH;
        this.soLuong=soLuong;
        this.mh=mh;
        this.kh=kh;
    }
    public long ThanhTien(){
        long tien=mh.getGiaB()*soLuong;
        return tien;
    }
    @Override
    public String toString(){
        return maHD+" "+kh.getTenKH()+" "+kh.getDiaChi()+" "+
        mh.getTenMH()+" "+mh.getDonVi()+" "+mh.getGiaM()+" "+
        mh.getGiaB()+" "+soLuong+" "+ThanhTien();
    }
}
public class J07020{
    public static void main(String[] args) throws Exception{
        Scanner sc1=new Scanner(new File("KH.in"));
        Scanner sc2=new Scanner(new File("MH.in"));
        Scanner sc3=new Scanner(new File("HD.in"));
        int t=Integer.parseInt(sc1.nextLine().trim());
        ArrayList<KhachHang> dsKH=new ArrayList<>();
        ArrayList<MatHang> dsMH=new ArrayList<>();
        ArrayList<HoaDon> dsHD=new ArrayList<>();
        int dem1=0;
        while(t-->0){
            dem1++;
            String ten=sc1.nextLine().trim();
            String gioiT=sc1.nextLine().trim();
            String ngaySinh=sc1.nextLine().trim();
            String diaChi=sc1.nextLine().trim();
            dsKH.add(new KhachHang(dem1, ten, gioiT, ngaySinh, diaChi));
        }
        int dem2=0;
        int t2=Integer.parseInt(sc2.nextLine().trim());
        while(t2-->0){
            dem2++;
            String tenMH=sc2.nextLine().trim();
            String donVi=sc2.nextLine().trim();
            long giaM=Long.parseLong(sc2.nextLine().trim());
            long giaB=Long.parseLong(sc2.nextLine().trim());
            dsMH.add(new MatHang(dem2, tenMH, donVi, giaB, giaM));

        }
        int t3=Integer.parseInt(sc3.nextLine().trim());
        int dem3=0;
        while(t3-->0){
            dem3++;
            String KH=sc3.next();
            String MH=sc3.next();
            long soLuong=Long.parseLong(sc3.nextLine().trim());
            for(KhachHang x:dsKH){
                for(MatHang y:dsMH){
                    if(x.getMaKH().equals(KH) &&y.getMaMH().equals(MH)){
                        dsHD.add(new HoaDon(dem3, KH, MH, soLuong,y,x));
                    }
                }
            }
        }
        for(HoaDon x:dsHD){
            System.out.println(x);
        }
    }
}