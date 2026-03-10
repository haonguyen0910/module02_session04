import java.util.Scanner;

public class Bai4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Nhập số phần tử của mảng: ");
        n = sc.nextInt();

        if(n == 0){
            System.out.println("Mảng không có phần tử");
            return;
        }

        int[] arr = new int[n];

        // nhập mảng
        System.out.println("Nhập các phần tử:");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Mảng sau khi sắp xếp:");

        // in số chẵn trước
        for(int i = 0; i < n; i++){
            if(arr[i] % 2 == 0){
                System.out.print(arr[i] + " ");
            }
        }

        // in số lẻ sau
        for(int i = 0; i < n; i++){
            if(arr[i] % 2 != 0){
                System.out.print(arr[i] + " ");
            }
        }
    }
}
