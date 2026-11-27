import java.util.*;

public class bear_and_bigbrother {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int limuk = sc.nextInt();
        int bob = sc.nextInt();
        int count = 0;
        while (limuk <= bob) {
            limuk = limuk * 3;
            bob = bob * 2;
            count++;
        }
        System.out.println(count);

    }
}
