package ra.business;

import ra.entity.Person;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

public class PersonBusiness {

    public static Scanner scanner = new Scanner(System.in);
    public static LinkedList<Person> persons = new LinkedList<>();

    // Thêm người dùng
    public static void addPerson() {
        Person person = new Person();
        person.inputData(scanner);
        persons.add(person);
        System.out.println("Thêm thành công!");
    }

    // Xóa theo email
    public static void deletePerson() {
        System.out.print("Nhập email cần xóa: ");
        String email = scanner.nextLine();

        Iterator<Person> iterator = persons.iterator();

        while (iterator.hasNext()) {
            Person person = iterator.next();
            if (person.getEmail().equalsIgnoreCase(email)) {
                iterator.remove();
                System.out.println("Xóa thành công!");
                return;
            }
        }

        System.out.println("Không tìm thấy email!");
    }

    // Hiển thị danh sách
    public static void displayPersons() {
        if (persons.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }

        System.out.println("===== DANH SÁCH NGƯỜI DÙNG =====");

        for (Person person : persons) {
            person.displayData();
        }
    }
}