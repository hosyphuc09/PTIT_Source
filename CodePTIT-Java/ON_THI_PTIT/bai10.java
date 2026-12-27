import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class Phim{
    private String ma, maL,ten,ngay,theLoai;
    private int tap;
    public Phim(int dem1,String maL,String ten,String ngay,int tap){
        this.maL=maL;
        this.ten=ten;
        this.ngay=ngay;
        this.tap=tap;
        this.ma=String.format("P%03d", dem1);
    }
    public String getMaL(){
        return maL;
    }
    
    public void setTheLoai(String loai){
        this.theLoai=loai;
    }
    public String NgayChieu(){
        return ngay;
    }
    public String TenPhim(){
        return ten;
    }
    public int TapPhim(){
        return tap;
    }
    @Override
    public String toString(){
        return ma+" "+theLoai+" "+ngay+" "+ten+" "+tap;
    }
}
public class bai10{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<String> dsL=new ArrayList<>();
        ArrayList<Phim> dsP=new ArrayList<>();
        int n=sc.nextInt();
        int m=sc.nextInt();
        sc.nextLine();
        for (int i=0;i<n;i++){
            String s=sc.nextLine();
            dsL.add(s);
        }
        int dem1=0;
        while(m-->0){
            dem1++;
            String ma=sc.nextLine();
            String ngay=sc.nextLine();
            String ten=sc.nextLine();
            int tap=Integer.parseInt(sc.nextLine().trim());
            dsP.add(new Phim(dem1,ma,ten,ngay,tap));
        }
        int dem=0;
        for(String x:dsL){
            dem++;
            for(Phim y:dsP){
                String maS=y.getMaL().substring(2);
                if(dem==Integer.parseInt(maS)){
                    y.setTheLoai(x);
                }
            }
        }
        Collections.sort(dsP,new Comparator<Phim>() {
            @Override
            public int compare(Phim a,Phim b){
                DateTimeFormatter f=DateTimeFormatter.ofPattern("dd/MM/yyyy");
                int c=LocalDate.parse(a.NgayChieu(),f).compareTo(LocalDate.parse(b.NgayChieu(),f));
                if(c!=0) return c;
                
                c=a.TenPhim().compareTo(b.TenPhim());
                if(c!=0) return c;
                return Integer.compare(b.TapPhim(),a.TapPhim());
            }
        });
        for(Phim x:dsP){
            System.out.println(x);
        }
    }
}