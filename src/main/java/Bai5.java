import java.util.Scanner;

public class Bai5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        System.out.print("Nhập số lượng sinh viên: ");
        n = sc.nextInt();

        double[] diem = new double[n];

        // nhập điểm
        for (int i = 0; i < n; i++) {
            System.out.print("Nhập điểm sinh viên thứ " + (i + 1) + ": ");
            diem[i] = sc.nextDouble();
        }

        int choice;

        do {
            System.out.println("\n--- QUẢN LÝ ĐIỂM SINH VIÊN ---");
            System.out.println("1. Xem tất cả điểm");
            System.out.println("2. Sắp xếp điểm");
            System.out.println("3. Tìm kiếm điểm");
            System.out.println("4. Thống kê điểm");
            System.out.println("5. Thoát");

            System.out.print("Lựa chọn của bạn: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Danh sách điểm:");
                    for (int i = 0; i < n; i++) {
                        System.out.println("Sinh viên " + (i + 1) + ": " + diem[i]);
                    }
                    break;

                case 2:
                    System.out.println("1. Tăng dần");
                    System.out.println("2. Giảm dần");
                    int kieu = sc.nextInt();

                    for (int i = 0; i < n - 1; i++) {
                        for (int j = 0; j < n - i - 1; j++) {

                            if (kieu == 1 && diem[j] > diem[j + 1]) {
                                double temp = diem[j];
                                diem[j] = diem[j + 1];
                                diem[j + 1] = temp;
                            }

                            if (kieu == 2 && diem[j] < diem[j + 1]) {
                                double temp = diem[j];
                                diem[j] = diem[j + 1];
                                diem[j + 1] = temp;
                            }
                        }
                    }

                    System.out.println("Đã sắp xếp.");
                    break;

                case 3:

                    System.out.print("Nhập điểm cần tìm: ");
                    double x = sc.nextDouble();

                    boolean found = false;

                    // Linear search
                    for (int i = 0; i < n; i++) {
                        if (diem[i] == x) {
                            System.out.println("Tìm kiếm tuyến tính: Tìm thấy tại vị trí " + (i + 1));
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Tìm kiếm tuyến tính: Không tìm thấy");
                    }

                    // Binary search (giả sử mảng đã tăng dần)
                    int left = 0;
                    int right = n - 1;

                    boolean foundBinary = false;

                    while (left <= right) {

                        int mid = (left + right) / 2;

                        if (diem[mid] == x) {
                            System.out.println("Tìm kiếm nhị phân: Tìm thấy tại vị trí " + (mid + 1));
                            foundBinary = true;
                            break;
                        }

                        if (x < diem[mid]) {
                            right = mid - 1;
                        } else {
                            left = mid + 1;
                        }
                    }

                    if (!foundBinary) {
                        System.out.println("Tìm kiếm nhị phân: Không tìm thấy");
                    }

                    break;

                case 4:

                    double sum = 0;
                    double max = diem[0];
                    double min = diem[0];

                    for (int i = 0; i < n; i++) {

                        sum += diem[i];

                        if (diem[i] > max) {
                            max = diem[i];
                        }

                        if (diem[i] < min) {
                            min = diem[i];
                        }
                    }

                    double avg = sum / n;

                    int dem = 0;

                    for (int i = 0; i < n; i++) {
                        if (diem[i] > avg) {
                            dem++;
                        }
                    }

                    System.out.println("Điểm trung bình: " + avg);
                    System.out.println("Điểm cao nhất: " + max);
                    System.out.println("Điểm thấp nhất: " + min);
                    System.out.println("Số sinh viên có điểm trên trung bình: " + dem);

                    break;

                case 5:
                    System.out.println("Thoát chương trình.");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ.");

            }

        } while (choice != 5);
    }
}
