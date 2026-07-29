package ra.entity;

import java.util.Scanner;

public class Person {
    private String name;
    private String email;
    private String phone;

    public Person() {
    }

    public Person(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public void inputData(Scanner scanner) {
        System.out.print("Nhập tên: ");
        this.name = scanner.nextLine();

        System.out.print("Nhập email: ");
        this.email = scanner.nextLine();

        System.out.print("Nhập số điện thoại: ");
        this.phone = scanner.nextLine();
    }

    public void displayData() {
        System.out.printf("Tên: %s | Email: %s | SĐT: %s\n",
                name, email, phone);
    }

    public String getEmail() {
        return email;
    }
}