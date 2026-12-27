import java.io.File;
import java.util.*;

public class J07022 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DATA.in"));
        ArrayList<String> a = new ArrayList<>();

        while (sc.hasNext()) {
            String s = sc.next();

            try {
                Integer.parseInt(s);
            } catch (NumberFormatException e) {
                a.add(s);
            }
        }

        Collections.sort(a);

        for (String s : a) {
            System.out.print(s + " ");
        }
        System.out.println();
    }
}