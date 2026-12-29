import java.util.Scanner;
class Ngay{
    private int ngay,thang,nam;
    public Ngay(int ngay,int thang,int nam){
        this.ngay=ngay;
        this.thang=thang;
        this.nam=nam;
    }
    public boolean Nhuan(){
        if(nam%400==0||(nam%4==0 && nam%100!=0)){
            return true;
        }
        return false;
    }
    public int soNgay(){
        if(thang==2){
            return Nhuan() ?29:28;
        }
        if(thang==4||thang==6||thang==9||thang==11){
            return 30;
        }
        return 31;
    }
    public int soNgayThangCu(){
        int thangCu=thang;
        thang--;
        int kq=soNgay();
        thang=thangCu;
        return kq;
    }
    public Ngay truoc(){
        if(ngay>1) return new Ngay(ngay-1,thang,nam);
        if(thang>1) return new Ngay(soNgayThangCu(),thang-1,nam);
        return new Ngay(31,12,nam-1);
    }
    public Ngay sau(){
        if(ngay<soNgay()){
            return new Ngay(ngay+1,thang,nam);
        }
        if(thang<12){
            return new Ngay(1,thang+1,nam);
        }
        return new Ngay(1,1,nam+1);
    }
    @Override
    public String toString(){
        return String.format("%02d/%02d/%04d",ngay,thang,nam);
    }
}
public class bai20{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            String[] w=sc.next().split("/");
            Ngay n=new Ngay(Integer.parseInt(w[0]),Integer.parseInt(w[1]),Integer.parseInt(w[2]));
            System.out.println(n.truoc()+" "+n.sau());
        }
    }
}