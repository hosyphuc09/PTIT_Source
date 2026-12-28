import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

class DN{
    private String ma,ten;
    private int soLuong;
    public DN(String ma,String ten,int soLuong){
        this.ma=ma;
        this.ten=ten;
        this.soLuong=soLuong;
    }
    public String getMa(){
        return ma;
    }
    @Override
    public String toString(){
        return ma+" "+ten+" "+soLuong;
    }
}
public class J07037{
    public static void main(String[] args) throws Exception{
        Scanner sc=new Scanner(new File("DN.in"));
        ArrayList<DN> ds=new ArrayList<>();
        int t=Integer.parseInt(sc.nextLine().trim());
        while(t-->0){
            String ma=sc.nextLine().trim();
            String ten=sc.nextLine().trim();
            int soLuong=Integer.parseInt(sc.nextLine().trim());
            ds.add(new DN(ma, ten, soLuong));
        }
        ds.sort((a,b)->a.getMa().compareTo(b.getMa()));
        for(DN x:ds){
            System.out.println(x);
        }
    }
}