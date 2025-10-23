import java.util.Optional;

public class OptionalClass {
    public static void main(String[] args) {
        String []s=new String[5];

        Optional<String> s1 = Optional.ofNullable(s[1]);
        if (s1.isPresent()){
            String s2=s[1].toUpperCase();
            System.out.println(s2);
        }
        else {
            System.out.println("value is not present:");
        }

    }
}
