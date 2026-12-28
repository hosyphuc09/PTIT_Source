import java.util.*;
import java.io.*;

class LoaiPhong implements Comparable<LoaiPhong>{
    private String loai;
    public LoaiPhong(String loai){
        this.loai=loai;
    }
    public String GetTen(){
        String[] a=loai.split(" ");
        return a[1];
    }
    @Override
    public int compareTo(LoaiPhong b){
        return GetTen().compareTo(b.GetTen());
    }
    @Override
    public String toString(){
        return loai;
    }
}
public class J07045{
public static void main(String[] args) throws IOException {
        ArrayList<LoaiPhong> ds = new ArrayList<>();
        Scanner in = new Scanner(new File("PHONG.in"));
        int n = Integer.parseInt(in.nextLine());
        while(n-->0){
            ds.add(new LoaiPhong(in.nextLine()));
        }
        Collections.sort(ds);
        for(LoaiPhong tmp : ds){
            System.out.println(tmp);
        }
    }
}