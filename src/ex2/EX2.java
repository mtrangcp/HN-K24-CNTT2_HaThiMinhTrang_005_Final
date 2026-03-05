package ex2;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class EX2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhập chuỗi danh mục(Các danh mục cách nhau dấu ','): ");
        String input = sc.nextLine().trim().toLowerCase();

        if (input.isBlank()){
            System.out.println("Lỗi: chuỗi không hợp lệ!");
            return;
        }

        String[] inputArray = input.split(",");

        Map<String, Integer> map = new HashMap<String, Integer>();
        for (String s : inputArray) {
            if (!map.containsKey(s)) {
                map.put(s, 1);
            }else {
                map.put(s, map.get(s) + 1);
            }
        }

        // thống kê số lần xuất hiện của từng danh mục
        System.out.println(map);

        // Nhập tên danh mục tra cứu
        System.out.println("Nhập tên danh mục cần tìm:  ");
        String search = sc.nextLine().trim().toLowerCase();

        if (map.containsKey(search)) {
            System.out.println("Search " +  search + ":" +  map.get(search));
        }else{
            System.out.println("Search: khoong tìm thấy");
        }

    }
}
