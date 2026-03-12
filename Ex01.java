package Session05;

import java.util.Scanner;

public class Ex01 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập email: ");
        String email = sc.nextLine().trim();

        String regex = "^[A-Za-z0-9._]+@[A-Za-z0-9.]+\\.[A-Za-z]{2,6}$";

        if (email.matches(regex)) {
            System.out.println("Email hợp lệ");
        } else {
            System.out.println("Email không hợp lệ");
        }

    }
}
