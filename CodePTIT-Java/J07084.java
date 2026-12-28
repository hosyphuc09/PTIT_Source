import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDate;
import java.time.format.*;
import java.time.temporal.ChronoUnit;

class Online{
    private String ten,tgBD,tgKT;
    public Online(String ten,String tgBD,String tgKT){
        this.ten=ten;
        this.tgBD=tgBD;
        this.tgKT=tgKT;
    }
    public long Phut(){
        DateTimeFormatter f=DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        LocalDateTime tgD=LocalDateTime.parse(tgBD,f);
        LocalDateTime tgDi=LocalDateTime.parse(tgKT,f);
        return ChronoUnit.MINUTES.between(tgD, tgDi);
    }
    public String getTen(){
        return ten;
    }
    @Override
    public String toString(){
        return ten+" "+Phut();
    }
}
public class J07084{
    public static void main(String[] args) throws Exception{
        Scanner sc=new Scanner(new File("ONLINE.in"));
        ArrayList<Online> ds=new ArrayList<>();
        int t=Integer.parseInt(sc.nextLine().trim());
        while(t-->0){
            String ten=sc.nextLine();
            String tgd=sc.nextLine();
            String tgdi=sc.nextLine();
            ds.add(new Online(ten, tgd, tgdi));
        }
        Collections.sort(ds,new Comparator<Online>() {
            @Override
            public int compare(Online a,Online b){
                int c=Long.compare(b.Phut(), a.Phut());
                if(c!=0) return c;
                return a.getTen().compareTo(b.getTen());
            }
        });
        for(Online x:ds){
            System.out.println(x);
        }
    }
}