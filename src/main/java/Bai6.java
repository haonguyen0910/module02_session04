import java.util.Scanner;

public class Bai6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Nhập số lượng nhân viên: ");
        n = sc.nextInt();

        double[] salaries = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Nhập lương nhân viên " + (i + 1) + ": ");
            salaries[i] = sc.nextDouble();
        }

        int choice;

        do {
            System.out.println("\n--- QUẢN LÝ LƯƠNG NHÂN VIÊN ---");
            System.out.println("1. Xem danh sách lương");
            System.out.println("2. Sắp xếp lương");
            System.out.println("3. Tìm kiếm lương");
            System.out.println("4. Thống kê lương");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Danh sách lương nhân viên:");
                    for (int i = 0; i < n; i++) {
                        System.out.println("Nhân viên " + (i + 1) + ": " + salaries[i]);
                    }
                    break;

                case 2:

                    System.out.println("Chọn cách sắp xếp:");
                    System.out.println("1. Tăng dần");
                    System.out.println("2. Giảm dần");

                    int sortChoice = sc.nextInt();

                    for (int i = 0; i < n - 1; i++) {
                        for (int j = 0; j < n - i - 1; j++) {

                            if (sortChoice == 1) {
                                if (salaries[j] > salaries[j + 1]) {
                                    double temp = salaries[j];
                                    salaries[j] = salaries[j + 1];
                                    salaries[j + 1] = temp;
                                }
                            } else {
                                if (salaries[j] < salaries[j + 1]) {
                                    double temp = salaries[j];
                                    salaries[j] = salaries[j + 1];
                                    salaries[j + 1] = temp;
                                }
                            }

                        }
                    }

                    System.out.println("Đã sắp xếp xong.");
                    break;

                case 3:

                    System.out.print("Nhập lương cần tìm: ");
                    double key = sc.nextDouble();

                    boolean found = false;

                    for (int i = 0; i < n; i++) {
                        if (salaries[i] == key) {
                            System.out.println("Linear Search: tìm thấy tại vị trí " + i);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Linear Search: Không tìm thấy");
                    }

                    int left = 0;
                    int right = n - 1;

                    while (left <= right) {

                        int mid = (left + right) / 2;

                        if (salaries[mid] == key) {
                            System.out.println("Binary Search: tìm thấy tại vị trí " + mid);
                            break;
                        }

                        if (key > salaries[mid]) {
                            left = mid + 1;
                        } else {
                            right = mid - 1;
                        }

                        if (left > right) {
                            System.out.println("Binary Search: Không tìm thấy");
                        }

                    }

                    break;

                case 4:

                    double sum = 0;
                    double max = salaries[0];
                    double min = salaries[0];

                    for (int i = 0; i < n; i++) {

                        sum += salaries[i];

                        if (salaries[i] > max) {
                            max = salaries[i];
                        }

                        if (salaries[i] < min) {
                            min = salaries[i];
                        }
                    }

                    double avg = sum / n;

                    int count = 0;

                    for (int i = 0; i < n; i++) {
                        if (salaries[i] > avg) {
                            count++;
                        }
                    }

                    System.out.println("Tổng lương: " + sum);
                    System.out.println("Lương trung bình: " + avg);
                    System.out.println("Lương cao nhất: " + max);
                    System.out.println("Lương thấp nhất: " + min);
                    System.out.println("Số nhân viên lương trên trung bình: " + count);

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
