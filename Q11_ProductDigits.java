import java.util.*;
public class Q11_ProductDigits {
    static long product(long n) {
        if (n == 0) return 0;
        if (n < 10) return n;
        return (n % 10) * product(n / 10);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(product(sc.nextLong()));
    }
}
