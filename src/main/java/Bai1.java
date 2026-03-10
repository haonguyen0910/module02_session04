import java.util.Scanner;

public class Bai1 {
    public static void main(String[] args) {
        int arr[], n;

        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("Nhập số lượng phần tử của mảng: ");
            n = sc.nextInt();

            if (n < 0){
                System.out.println("Nhập lại số lượng phần tử của mảng.");
            }
        } while (n < 0);

        //khởi tạo mảng
        arr=new int[n];

        // Nhập mảng
        System.out.println("Nhập các phần tử của mảng:");
        for (int i = 0; i < n; i++) {
            System.out.printf("Nhập phần tử thứ %d: ", (i+1));
            arr[i] = sc.nextInt();
        }

        // sắp xếp
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] < arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        // hiển thị mảng
        System.out.println("Mảng sau khi sắp xếp giảm dần: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + "\t");
        }
    }
}
