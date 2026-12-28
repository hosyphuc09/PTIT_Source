import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
import java.util.zip.DataFormatException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

class KhachHang{
    private String ma,ten,gioiT,ngaySinh,diaChi;
    public KhachHang(int ma,String ten,String gioiT,String ngaySinh,String diaChi){
        this.ma=String.format("KH%03d",ma);
        this.ten=ten;
        this.gioiT=gioiT;
        this.ngaySinh=ngaySinh;
        this.diaChi=diaChi;
    }
    public String getNgaySinh(){
        return ngaySinh;
    }
    @Override
    public String toString(){
        return ma+" "+ten+" "+gioiT+" "+diaChi+" "+ngaySinh;
    }
}
public class J07025{
    public static String chuanHoa(String s){
        return Character.toUpperCase(s.charAt(0))+s.substring(1).toLowerCase();
    }
    public static void main(String[] args) throws Exception{
        Scanner sc=new Scanner(new File("KHACHHANG.in"));
        int t=Integer.parseInt(sc.nextLine().trim());
        ArrayList<KhachHang> ds=new ArrayList<>();
        int dem=0;
        while(t-->0){
            dem++;
            String ten=sc.nextLine().trim();
            String gioiT=sc.nextLine().trim();
            String ngaySinh=sc.nextLine().trim();
            String diaChi=sc.nextLine().trim();
            String[] a=ten.split("\\s+");
            String tenM="";
            for(int i=0;i<a.length;i++){
                if(i>0) tenM+=" ";
                tenM+=chuanHoa(a[i]);
            }
            String[] b=ngaySinh.split("/");
            
            if(b[0].length()==1){
                b[0]="0"+b[0];
            }
            if((b[1].length()==1)){
                b[1]="0"+b[1];
            }
            String ngayS=b[0]+"/"+b[1]+"/"+b[2];
            ds.add(new KhachHang(dem, tenM, gioiT, ngayS, diaChi));
        }
        Collections.sort(ds,new Comparator<KhachHang>() {
            @Override
            public int compare(KhachHang a,KhachHang b){
                DateTimeFormatter f=DateTimeFormatter.ofPattern("dd/MM/yyyy");
                return LocalDate.parse(a.getNgaySinh(),f).compareTo(LocalDate.parse(b.getNgaySinh(),f));

            }
        });
        for(KhachHang x:ds){
            System.out.println(x);
        }
    }
}