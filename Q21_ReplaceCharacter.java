import java.util.*;
public class Q21_ReplaceCharacter {
    static String replace(String s, char a, char b, int i) {
        if (i == s.length()) return "";
        char ch = s.charAt(i) == a ? b : s.charAt(i);
        return ch + replace(s, a, b, i + 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        char a = sc.next().charAt(0), b = sc.next().charAt(0);
        System.out.println(replace(s, a, b, 0));
    }
}
