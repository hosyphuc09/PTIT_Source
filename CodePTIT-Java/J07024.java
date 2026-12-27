import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.TreeSet;

class WordSet{
    private String s;
    public WordSet(String s){
        this.s=s;
    }
    public String getS(){
        return s;
    }
    public String difference(WordSet s1){
        TreeSet<String> set=new TreeSet<>();
        String[] a=this.s.split("\\s+");
        String[] b=s1.getS().split("\\s+");
        for(String x:a){
            boolean f=false;
            for(String y:b){
                if(x.equals(y)){
                    f=true;
                    break;
                }
            }
            if(!f) set.add(x);
        }
        String day="";
        for(String x:set){
            day+=x+" ";
        }
        return day;
    }
}
public class J07024{
    public static void main(String[] args) throws IOException {
        WordSet s1 = new WordSet("DATA1.in");
        WordSet s2 = new WordSet("DATA2.in");
        System.out.println(s1.difference(s2));
        System.out.println(s2.difference(s1));
    }
}