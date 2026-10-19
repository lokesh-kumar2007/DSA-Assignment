import java.util.*;
public class Q19_CountCharacter {
    static int count(String s, char c, int i) {
        if (i == s.length()) return 0;
        return (s.charAt(i) == c ? 1 : 0) + count(s, c, i + 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        char c = sc.next().charAt(0);
        System.out.println(count(s, c, 0));
    }
}
