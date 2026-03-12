package Session05;

import java.util.Random;
import java.util.Scanner;

public class Ex04 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = sc.nextInt();
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random rand = new Random();
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int index = rand.nextInt(chars.length());
            result.append(chars.charAt(index));
        }
        System.out.println("Chuỗi ngẫu nhiên: " + result.toString());
    }
}
