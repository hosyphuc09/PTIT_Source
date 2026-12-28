import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

class GiangVien{
    private String ma,ten;
    public GiangVien(String ma,String ten){
        this.ma=ma;
        this.ten=ten;
        
    }
    public  String getMa(){
        return ma;
    }
    public String getTen(){
        return ten;
    }
}
class GioChuan{
    private String maGV,maMH;
    private float diem;
    private GiangVien gv;
    public GioChuan(String maGV,float diem,GiangVien gv){
        this.maGV=maGV;
        this.diem=diem;
        this.gv=gv;
    }
    public String getMaGV(){
        return maGV;
    }
    public void CongD(float diem){
        this.diem+=diem;
    }
    @Override
    public String toString(){
        return gv.getTen()+" "+String.format("%.2f",diem);
    }
}
public class J07028{
    public static void main(String[] args) throws Exception{
        
        Scanner sc1=new Scanner(new File("MONHOC.in"));
        int t=Integer.parseInt(sc1.nextLine().trim());
        ArrayList<GiangVien> dsGV=new ArrayList<>();
        ArrayList<GioChuan> dsG=new ArrayList<>();
        while(t-->0){
            String ma=sc1.next();
            String mon=sc1.nextLine().trim();
        }
        Scanner sc2=new Scanner(new File("GIANGVIEN.in"));
        int t1=Integer.parseInt(sc2.nextLine().trim());
        while(t1-->0){
            String ma=sc2.next();
            String ten=sc2.nextLine().trim();
            dsGV.add(new GiangVien(ma, ten));
        }
        Scanner sc3=new Scanner(new File("GIOCHUAN.in"));
        int t3=Integer.parseInt(sc3.nextLine().trim());
        while(t3-->0){
            String ma=sc3.next();
            String maM=sc3.next();
            float diem=Float.parseFloat(sc3.nextLine().trim());
            boolean f=false;
            for(GioChuan x:dsG){
                if(x.getMaGV().equals(ma)){
                    x.CongD(diem);
                    f=true;
                    break;
                }
            }
            if(!f){
                for(GiangVien x:dsGV){
                    if(x.getMa().equals(ma)){
                        dsG.add(new GioChuan(ma, diem,x));
                        break;
                    }
                }
            }
            
        }
        for(GioChuan x:dsG){
            System.out.println(x);
        }
    }
}