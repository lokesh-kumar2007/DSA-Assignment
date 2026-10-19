import java.util.*;
public class Q20_RemoveCharacter {
    static String remove(String s, char c, int i) {
        if (i == s.length()) return "";
        String rest = remove(s, c, i + 1);
        return s.charAt(i) == c ? rest : s.charAt(i) + rest;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        char c = sc.next().charAt(0);
        System.out.println(remove(s, c, 0));
    }
}
