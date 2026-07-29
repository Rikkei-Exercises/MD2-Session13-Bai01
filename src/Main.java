package ra;

import ra.business.PersonBusiness;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("\n******** MENU ********");
            System.out.println("1. Thêm người dùng");
            System.out.println("2. Xóa theo email");
            System.out.println("3. Hiển thị danh sách");
            System.out.println("4. Thoát");

            System.out.print("Lựa chọn: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    PersonBusiness.addPerson();
                    break;

                case 2:
                    PersonBusiness.deletePerson();
                    break;

                case 3:
                    PersonBusiness.displayPersons();
                    break;

                case 4:
                    System.exit(0);

                default:
                    System.out.println("Vui lòng nhập từ 1-4!");
            }

        } while (true);
    }
}