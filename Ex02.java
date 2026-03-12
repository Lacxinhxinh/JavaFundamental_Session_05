package Session05;

public class Ex02 {
    static void main() {

        int n = 1000000;
        String str = "Hello";
        long start1 = System.currentTimeMillis();
        for (int i = 0; i < n; i++) {
            str = str + " World";
        }
        long end1 = System.currentTimeMillis();
        System.out.println("Thời gian thực hiện với String: " + (end1 - start1) + " ms");
        StringBuilder sb = new StringBuilder("Hello");
        long start2 = System.currentTimeMillis();

        for (int i = 0; i < n; i++) {
            sb.append(" World");
        }
        long end2 = System.currentTimeMillis();
        System.out.println("Thời gian thực hiện với StringBuilder: " + (end2 - start2) + " ms");

        StringBuffer sbf = new StringBuffer("Hello");
        long start3 = System.currentTimeMillis();

        for (int i = 0; i < n; i++) {
            sbf.append(" World");
        }
        long end3 = System.currentTimeMillis();
        System.out.println("Thời gian thực hiện với StringBuffer: " + (end3 - start3) + " ms");

        System.out.println("\nNhận xét:");
        System.out.println("- String: chậm vì mỗi lần nối tạo ra đối tượng mới.");
        System.out.println("- StringBuilder: nhanh nhất, phù hợp khi nối chuỗi nhiều.");
        System.out.println("- StringBuffer: giống StringBuilder nhưng an toàn cho đa luồng nên chậm hơn chút.");
    }
}
