import java.util.*;

public class Laura_and_Operations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int arr[] = new int[3];
            for (int j = 0; j < 3; j++) {
                arr[j] = sc.nextInt();
            }
            if ((arr[0] % 2 == 0 && arr[1] % 2 == 0 && arr[2] % 2 == 0)
                    || (arr[0] % 2 != 0 && arr[1] % 2 != 0 && arr[2] % 2 != 0)) {
                System.out.println(1 + " " + 1 + " " + 1);
            } else if ((arr[0] % 2 != 0 && arr[1] % 2 == 0 && arr[2] % 2 == 0)
                    || (arr[0] % 2 == 0 && arr[1] % 2 != 0 && arr[2] % 2 != 0)) {
                System.out.println(1 + " " + 0 + " " + 0);
            } else if ((arr[0] % 2 == 0 && arr[1] % 2 != 0 && arr[2] % 2 == 0)
                    || (arr[0] % 2 != 0 && arr[1] % 2 == 0 && arr[2] % 2 != 0)) {
                System.out.println(0 + " " + 1 + " " + 0);
            } else if ((arr[0] % 2 == 0 && arr[1] % 2 == 0 && arr[2] % 2 != 0)
                    || (arr[0] % 2 != 0 && arr[1] % 2 != 0 && arr[2] % 2 == 0)) {
                System.out.println(0 + " " + 0 + " " + 1);
            }
        }
    }

}
