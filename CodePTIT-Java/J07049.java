import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

class SanPham{
    private String ma,ten;
    private int gia,han;
    public SanPham(String ma,String ten,int gia,int han){
        this.ma=ma;
        this.ten=ten;
        this.gia=gia;
        this.han=han;
    }
    public String getMa(){
        return ma;
    }
    public String getTen(){
        return ten;
    
    }
    public int getGia(){
        return gia;
    }
    public int getHan(){
        return han;
    }
}
class KhachHang{
    private String maKH,ten,diaChi,maSP,ngayMua;
    private int soLuong;
    private SanPham sp;
    public KhachHang(SanPham sp,int dem,String ten,String diaChi,String maSP,String ngayMua,int soLuong){
        this.maKH=String.format("KH%02d",dem);
        this.ten=ten;
        this.diaChi=diaChi;
        this.maSP=maSP;
        this.ngayMua=ngayMua;
        this.soLuong=soLuong;
        this.sp=sp;
    }
    public String getMaKH(){
        return maKH;
    }
    public int getHan(){
        return sp.getHan();
    }
    public int Tien(){
        return soLuong*sp.getGia();
    }
    public String ngayHan(){
        DateTimeFormatter f=DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate ngay=LocalDate.parse(ngayMua,f);
        ngay=ngay.plusMonths(sp.getHan());
        return ngay.format(f);
    }
    @Override
    public String toString(){
        return maKH+" "+ten+" "+diaChi+" "+maSP+" "+Tien()+" "+ngayHan();
    }
}
public class J07049{
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(new File("MUAHANG.in"));
        ArrayList<SanPham>dsSP=new ArrayList<>();
        ArrayList<KhachHang> dsKH=new ArrayList<>();
        int dem=0;
        int t=Integer.parseInt(sc.nextLine());
        while(t-->0){
            String ma=sc.nextLine();
            String ten=sc.nextLine();
            int gia=Integer.parseInt(sc.nextLine());
            int han=Integer.parseInt(sc.nextLine());
            dsSP.add(new SanPham(ma, ten, gia, han));
        }
        int t1=Integer.parseInt(sc.nextLine());
        while(t1-->0){
            dem++;
            String ten=sc.nextLine();
            String diaChi=sc.nextLine();
            String maSP=sc.nextLine();
            int soLuong=Integer.parseInt(sc.nextLine());
            String ngayMua=sc.nextLine();
            for(SanPham x:dsSP){
                if(x.getMa().equals(maSP)){
                    dsKH.add(new KhachHang(x, dem, ten, diaChi, maSP,ngayMua, soLuong));
                }
            }
        }
        Collections.sort(dsKH,new Comparator<KhachHang>() {
            @Override
            public int compare(KhachHang a,KhachHang b){
                DateTimeFormatter f=DateTimeFormatter.ofPattern("dd/MM/yyyy");
                int c=LocalDate.parse(a.ngayHan(),f).compareTo(LocalDate.parse(b.ngayHan(),f));
                if(c!=0) return c;
                return a.getMaKH().compareTo(b.getMaKH());
            }
        });
        for(KhachHang x:dsKH){
            System.out.println(x);
        }
    }
}