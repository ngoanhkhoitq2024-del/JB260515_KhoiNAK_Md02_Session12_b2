import java.util.Scanner;

public class Main {
    static Asset[] list = new Asset[100];
    static int n = 0;

    public static void search(String code) {

        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (list[i].getAssetCode().equals(code)) {
                System.out.println("Mã: " + list[i].getAssetCode());
                System.out.println("Tên: " + list[i].getName());
                System.out.println("Giá mua: " + list[i].getPurchasePrice());
                System.out.println("Giá hiện tại: " + list[i].getMarketValue());

                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy");
        }
    }

    public static void search(double price) {

        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (list[i].getPurchasePrice() > price) {
                System.out.println("Mã: " + list[i].getAssetCode());
                System.out.println("Tên: " + list[i].getName());
                System.out.println("Giá mua: " + list[i].getPurchasePrice());
                System.out.println("Giá hiện tại: " + list[i].getMarketValue());

                found = true;
            }
        }
        if (!found) {
            System.out.println("Không có tài sản phù hợp");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhập tài sản");
            System.out.println("2. Xuất báo cáo");
            System.out.println("3. Tìm kiếm");
            System.out.println("4. Sửa giá mua");
            System.out.println("5. Thoát");
            System.out.print("Chọn: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    System.out.println("\n1. Computer");
                    System.out.println("2. Network Device");
                    System.out.print("Chọn: ");
                    int choose1 = Integer.parseInt(scanner.nextLine());

                    System.out.print("Mã: ");
                    String code = scanner.nextLine();
                    System.out.print("Tên: ");
                    String name = scanner.nextLine();
                    System.out.print("Giá mua: ");
                    double price = Double.parseDouble(scanner.nextLine());

                    if (choose1 == 1) {
                        System.out.print("RAM: ");
                        int ram = Integer.parseInt(scanner.nextLine());
                        System.out.print("CPU: ");
                        String cpu = scanner.nextLine();
                        list[n] = new Computer(code, name, price, ram, cpu);
                    } else {
                        System.out.print("Số cổng: ");
                        int port = Integer.parseInt(scanner.nextLine());
                        list[n] = new NetworkDevice(code, name, price, port);
                    }
                    n++;
                    break;

                case 2:
                    if (n == 0) {
                        System.out.println("Danh sách rỗng");
                    }
                    for (int i = 0; i < n; i++) {
                        System.out.println("Mã: " + list[i].getAssetCode());
                        System.out.println("Tên: " + list[i].getName());
                        System.out.println("Giá mua: " + list[i].getPurchasePrice());
                        System.out.println("Giá hiện tại: " + list[i].getMarketValue());
                        System.out.println();
                    }
                    break;

                case 3: // Tìm kiếm: tìm những máy có giá lớn hơn mức này
                    System.out.println("1. Tìm theo mã");
                    System.out.println("2. Tìm theo giá");
                    int choose3 = Integer.parseInt(scanner.nextLine());

                    if (choose3 == 1) {
                        System.out.print("Nhập mã: ");
                        String ma = scanner.nextLine();
                        search(ma);
                    } else {
                        System.out.print("Nhập giá: ");
                        double gia = Double.parseDouble(scanner.nextLine());
                        search(gia);
                    }
                    break;

                case 4:
                    System.out.print("Nhập mã cần sửa: ");
                    String codeUpdate = scanner.nextLine();

                    boolean found = false;
                    for (int i = 0; i < n; i++) {
                        if (list[i].getAssetCode().equals(codeUpdate)) {
                            System.out.print("Giá mới: ");
                            double newPrice = Double.parseDouble(scanner.nextLine());
                            list[i].setPurchasePrice(newPrice);

                            found = true;
                            System.out.println("Đã cập nhật");
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Không tìm thấy");
                    }
                    break;

                case 5:
                    System.exit(0);
            }
        } while (true);
    }
}