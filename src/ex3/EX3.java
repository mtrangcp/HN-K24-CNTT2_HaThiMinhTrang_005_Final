package ex3;

import java.util.Scanner;
import java.util.Stack;

public class EX3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhập biểu thức: ");
        String input = sc.nextLine().trim();

        if (input.isBlank()){
            System.out.println("Lỗi: Biểu thức không hợp lệ! ");
            return;
        }

        // Kiểm tra tính hợp lệ cảu các dấu ngoặc trong biểu thức
        Stack<Character> stack = new Stack<>();
        boolean check = true;

        for (int i = 0; i < input.length(); i++) {
            if(input.charAt(i) == '(' || input.charAt(i) == '[' || input.charAt(i) == '{'){
                stack.push(input.charAt(i));
            }

            if ((input.charAt(i) == ')' && stack.pop() != '(')
                    || (input.charAt(i) == ']' && stack.pop() != '[')
                    || (input.charAt(i) == '}' && stack.pop() != '{')){
                check = false;
                break;
            }
        }

        System.out.println(check);
    }
}
