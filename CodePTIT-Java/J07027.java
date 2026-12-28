import java.io.File;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class SinhVien{
    private String ma,ten,sdt,baiTap;
    public SinhVien(String ma,String ten,String sdt){
        this.ma=ma;
        this.ten=ten;
        this.sdt=sdt;
    }
    public void ThemBai(String baiT){
        this.baiTap=baiT;
    }
    public String getBai(){
        return baiTap;
    }
    public String getMa(){
        return ma;
    }
    public String getTen(){
        return ten;
    }
    public String getSDT(){
        return sdt;
    }
}
class Nhom{
    private String ma;
    private int bai;
    private SinhVien sv;
    public Nhom(String ma,int bai,SinhVien sv){
        this.ma=ma;
        this.bai=bai;
        this.sv=sv;
    }
    public String getMa(){
        return ma;
    }
    @Override
    public String toString(){
        return ma+" "+sv.getTen()+" "+sv.getSDT()+" "+bai+" "+sv.getBai();
    }
}
public class J07027{
    public static void main(String[] args) throws Exception{
        Scanner sc1=new Scanner(new File("SINHVIEN.in"));
        Scanner sc2=new Scanner(new File("BAITAP.in"));
        Scanner sc3=new Scanner(new File("NHOM.in"));
        int t1=Integer.parseInt(sc1.nextLine().trim());
        
        
        ArrayList<SinhVien> dsSV=new ArrayList<>();
        ArrayList<String> dsBT=new ArrayList<>();
        ArrayList<Nhom> dsN=new ArrayList<>();
        while(t1-->0){
            String ma=sc1.nextLine().trim();
            String ten=sc1.nextLine().trim();
            String sdt=sc1.nextLine().trim();
            dsSV.add(new SinhVien(ma, ten, sdt));
        }
        int t2=Integer.parseInt(sc2.nextLine().trim());
        while(t2-->0){
            String bai=sc2.nextLine().trim();
            dsBT.add(bai);
        }
        while(sc3.hasNext()){
            String ma=sc3.next();
            int bai=Integer.parseInt(sc3.nextLine().trim());
            for(int i=0;i<dsBT.size();i++){
                for(SinhVien sv:dsSV){
                    if(sv.getMa().equals(ma) && bai==i+1){
                        sv.ThemBai(dsBT.get(i));
                        dsN.add(new Nhom(ma, bai,sv));
                    }
                }
            }
        }
        Collections.sort(dsN,new Comparator<Nhom>() {
            @Override
            public int compare(Nhom a,Nhom b){
                return a.getMa().compareTo(b.getMa());
            }
        });
        for(Nhom x: dsN){
            System.out.println(x);
        }
    }
}