import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.TreeSet;

class WordSet{
    private TreeSet<String> set=new TreeSet<>();
    public WordSet(String file) throws IOException{
        Scanner sc=new Scanner(new File(file));
        while(sc.hasNext()){
            String s=sc.next().toLowerCase();
            set.add(s);
        }
    }
    public String difference(WordSet s1){
        TreeSet<String> res=new TreeSet<>(set);
        res.removeAll(s1.set);
        return String.join(" ",res);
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