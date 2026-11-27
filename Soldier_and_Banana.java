import java.util.*;

public class soldier_and_banana {
    public static void main(String[] args) {
        int[] arr = new int[3];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 3; i++) {
            arr[i] = sc.nextInt();
        }
        int cost = arr[0];
        int money = arr[1];
        int banana = arr[2];

        for (int i = 1; i <= banana; i++) {
            money = money - (cost * i);
        }
        if (money < 0) {
            System.out.print(Math.abs(money));
        } else {
            System.out.print(0);
        }
    }
}
