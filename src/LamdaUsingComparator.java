import java.util.ArrayList;
import java.util.Collections;

public class LamdaUsingComparator {

    public static void main(String[] args) {
        ArrayList<Mobile> al = new ArrayList<>();
        al.add(new Mobile(16,32,"vivo"));
        al.add(new Mobile(8,64,"Opppo"));

        Collections.sort(al,(b,a)->{ return a.name.compareTo(b.name);});
        System.out.println(al);
    }
}
