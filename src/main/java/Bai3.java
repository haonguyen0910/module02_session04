import java.util.Scanner;

public class Bai3 {
    public static void main(String[] args) {
        int arr[], n;

        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("Nhập số lượng phần tử của mảng: ");
            n = sc.nextInt();
            if(n < 0){
                System.out.println("Nhập lại số lương phần tử.");
            }
        } while (n < 0);

        // khởi tạo mảng
        arr = new int[n];

        // nhập phần tu mảng
        System.out.println("Nhập các phần tử của mảng: ");
        for (int i = 0; i < n; i++) {
            System.out.printf("Phần tử thứ %d: ", i);
            arr[i] = sc.nextInt();
        }

        // hiển thị mảng trước khi sắp xếp
        System.out.println("Mảng trước khi sắp xếp: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + "\t");
        }

        // sắp xếp chọn
        for (int i = 0; i < n; i++) {
            int max = i;
            for (int j = i+1; j < n; j++) {
                if(arr[j] > arr[max]){
                    max = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[max];
            arr[max] = temp;
        }

        // hiển thị mảng sau khi sắp xếp
        System.out.println("\nMảng sau khi sắp xếp: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + "\t");
        }

        // nhập số cần tìm
        System.out.print("\nNhập số cần tìm: ");
        int soCanTim = sc.nextInt();

        // tìm kiếm tuyến tính
        for (int i = 0; i < n; i++) {
            if(arr[i] == soCanTim){
                System.out.printf("\nTìm kiếm tuyến tính: số %d có tại vị trí %d", soCanTim, i);
            }
        }

        // tìm kiếm nhị phân
        int left = 0;
        int right = n-1;
        int mid;

        while (left <= right) {
            mid = (left + right) / 2;
            if(arr[mid] == soCanTim){
                System.out.printf("\nTìm kiếm nhị phân: số %d có tại vị trí %d", soCanTim, mid);
                return;
            } else if (soCanTim > arr[mid]) {
                right = mid - 1;
            } else if (soCanTim < arr[mid]) {
                left = mid + 1;
            }
        }

        System.out.println("Không tìm thấy phần tử.");
    }
}
