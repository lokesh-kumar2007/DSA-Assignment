import java.util.*;
public class Q18_BinaryToDecimal {
    static long convert(String s, int i) {
        if (i == s.length()) return 0;
        return (s.charAt(i) - '0') * (1L << (s.length() - 1 - i)) + convert(s, i + 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(convert(s, 0));
    }
}
