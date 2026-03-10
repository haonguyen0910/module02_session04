import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args) {
        int arr[][], n, m;

        Scanner sc = new Scanner(System.in);

        // nhập số hàng
        do {
            System.out.println("Nhập số hàng của mảng: ");
            n = sc.nextInt();
            if(n <0){
                System.out.println("Nhập lại số hàng của mảng.");
            }

        } while (n < 0);

        // nhập số cột
        do {
            System.out.println("Nhập số cột của mảng: ");
            m = sc.nextInt();
            if(m <0){
                System.out.println("Nhập lại số cột của mảng.");
            }

        } while (m < 0);

        // khởi tạo mảng 2 chiều
        arr = new int[n][m];

        // nhập phần tử
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.printf("Phần tử [%d][%d]: ", i, j);
                arr[i][j] = sc.nextInt();
            }
        }

        // hiển thị mảng
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(arr[i][j] + "\t");
            }
            System.out.println();
        }

        // tính tổng số chẵn, số lẻ trong mảng 2 chiều
        int tongChan = 0;
        int tongLe = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (arr[i][j] % 2 == 0){
                    tongChan += arr[i][j];
                } else {
                    tongLe += arr[i][j];
                }
            }
        }

        System.out.printf("Tổng các số chẵn: %d\n", tongChan);
        System.out.printf("Tổng các số lẻ: %d", tongLe);

    }
}
