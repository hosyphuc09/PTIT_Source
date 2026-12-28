import java.io.File;
import java.time.LocalDate;
import java.time.format.*;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Scanner;
class LuuTru{
    private String ma,ten,maP,ngayDen,ngayDi;
    public LuuTru(int dem,String ten,String maP,String ngayDen,String ngayDi){
        this.ma=String.format("KH%02d",dem);
        this.ten=ten;
        this.maP=maP;
        this.ngayDen=ngayDen;
        this.ngayDi=ngayDi;
    }
    public long Ngay(){
        DateTimeFormatter f=DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate ngayD=LocalDate.parse(ngayDen,f);
        LocalDate ngaydi=LocalDate.parse(ngayDi,f);
        return ChronoUnit.DAYS.between(ngayD, ngaydi);
    }
    @Override
    public String toString(){
        return ma+" "+ten+" "+maP+" "+Ngay();
    }
}
public class J07046{
    public static void main(String[] args) throws Exception{
        Scanner sc=new Scanner(new File("KHACH.in"));
        ArrayList<LuuTru> ds=new ArrayList<>();
        int t=Integer.parseInt(sc.nextLine());
        int dem=0;
        while(t-->0){
            dem++;
            String ten=sc.nextLine();
            String maP=sc.nextLine();
            String ngayDen=sc.nextLine();
            String ngayDi=sc.nextLine();
            LuuTru lt=new LuuTru(dem,ten,maP,ngayDen,ngayDi);
            ds.add(lt);
        }
        ds.sort((a,b)->Long.compare(b.Ngay(),a.Ngay()));
        for(LuuTru x:ds){
            System.out.println(x);
        }
    }
}