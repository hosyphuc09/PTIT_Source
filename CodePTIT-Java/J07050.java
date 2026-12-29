import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

class MH{
    private String ma,ten,nhom;
    private double mua,ban;
    public MH(int ma,String ten,String nhom,double mua,double ban){
        this.ma=String.format("MH%02d",ma);
        this.ten=ten;
        this.nhom=nhom;
        this.mua=mua;
        this.ban=ban;
    }
    public double Tien(){
        return ban-mua;
    }
    @Override
    public String toString(){
        return ma+" "+ten+" "+nhom+" "+String.format("%.2f",Tien());
    }
}
public class J07050{
    public static void main(String[] args) throws Exception{
        Scanner sc=new Scanner(new File("MATHANG.in"));
        ArrayList<MH> ds=new ArrayList<>();
        int t=Integer.parseInt(sc.nextLine());
        int dem=0;
        while(t-->0){
            dem++;
            String ten=sc.nextLine();
            String nhom=sc.nextLine();
            double mua=Double.parseDouble(sc.nextLine());
            double ban=Double.parseDouble(sc.nextLine());
            ds.add(new MH(dem, ten, nhom, mua, ban));
        }
        ds.sort((a,b)->Double.compare(b.Tien(),a.Tien()));
        for(MH x:ds){
            System.out.println(x);
        }
    }
}