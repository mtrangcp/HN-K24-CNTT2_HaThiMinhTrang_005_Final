package ex1;

import java.util.*;

public class EX1 {

    public static void main(String[] args) {
        List<Double> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số lượng phí: ");
        int n = sc.nextInt();
        sc.nextLine();

        if (n <= 0){
            System.out.println("Số lượng đơn hàng không hợp lệ! ");
            return;
        }

        for (int i = 0; i < n; i++) {
            System.out.print("Nhập phí: ");
            double num = Double.parseDouble(sc.nextLine());
            list.add(num);
        }

        // tìm max & min trong list
        double min = list.get(0), max = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i) < min) {
                min = list.get(i);
            }
            if (list.get(i) > max) {
                max = list.get(i);
            }
        }
        System.out.println("Min: " + min + ", Max: " + max);

        // tìm Average trong list
        double sum = 0, avg = 0;
        for (int i = 0; i < list.size(); i++) {
            sum += list.get(i);
        }
        avg = sum / (double) list.size();
        System.out.println("Sum: "+ sum+", Average: " + avg);

        // hiển thị danh sách các mức phí duy nhất(không trùng) theo thứ tự  giảm dần
        Set set = new HashSet();
        for (int i = 1; i < list.size(); i++) {
            set.add(list.get(i));
        }

        List list2 = new ArrayList();
        Iterator iterator = set.iterator();
        while (iterator.hasNext()) {
            list2.add(iterator.next());
        }

        Collections.sort(list2,  Collections.reverseOrder());
        System.out.println("Unique(DESC): "+list2);

        // đếm số lượng đơn hàng có phí "Hỏa tốc" (phí >= 50.0)
        int count = 0;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) >= 50){
                count++;
            }
        }
        System.out.println("Express: "+count);

    }
}
