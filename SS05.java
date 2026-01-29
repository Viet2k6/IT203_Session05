import java.util.Scanner;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SS05 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            System.out.print("Chọn chức năng: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    twoSum();
                    break;
                case 2:
                    moveZeroes();
                    break;
                case 3:
                    validPalindrome();
                    break;
                case 4:
                    reverseWords();
                    break;
                case 5:
                    happyNumber();
                    break;
                case 0:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 0);
    }

    static void showMenu() {
        System.out.println("\n===== Menu =====");
        System.out.println("1. Tìm hai số có tổng bằng target");
        System.out.println("2. Đưa số 0 về cuối mảng");
        System.out.println("3. Kiểm tra chuỗi Palindrome");
        System.out.println("4. Đảo ngược thứ tự các từ");
        System.out.println("5. Kiểm tra số hạnh phúc");
        System.out.println("0. Thoát chương trình");
    }

    // FR1
    static void twoSum() {
        System.out.print("Nhập số phần tử mảng: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("arr[" + i + "] = ");
            arr[i] = sc.nextInt();
        }
        System.out.print("Nhập target: ");
        int target = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println("Tìm thấy: i = " + i + ", j = " + j);
                    found = true;
                    return;
                }
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy cặp số!");
        }
    }

    // FR2
    static void moveZeroes() {
        System.out.print("Nhập số phần tử mảng: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int index = 0;
        for (int num : arr) {
            if (num != 0) {
                arr[index++] = num;
            }
        }
        while (index < n) {
            arr[index++] = 0;
        }
        System.out.println("Mảng sau khi xử lý:");
        System.out.println(Arrays.toString(arr));
    }

    // FR3
    static void validPalindrome() {
        System.out.print("Nhập chuỗi: ");
        String s = sc.nextLine();
        Pattern pattern = Pattern.compile("[^a-zA-Z0-9]");
        Matcher matcher = pattern.matcher(s);
        s = matcher.replaceAll("").toLowerCase();
        int left = 0, right = s.length() - 1;
        boolean isPalindrome = true;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }
        System.out.println("Kết quả: " + isPalindrome);
    }


    // FR4
    static void reverseWords() {
        System.out.print("Nhập chuỗi: ");
        String s = sc.nextLine();
        s = s.trim().replaceAll("\\s+", " ");
        if (s.isEmpty()) {
            System.out.println("Chuỗi rỗng!");
            return;
        }
        String[] words = s.split(" ");
        StringBuilder result = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            result.append(words[i]).append(" ");
        }
        System.out.println("Kết quả: " + result.toString().trim());
    }

    // FR5
    static void happyNumber() {
        System.out.print("Nhập số n: ");
        int n = sc.nextInt();

        for (int i = 0; i < 20; i++) {
            if (n == 1) {
                System.out.println("Đây là số hạnh phúc");
                return;
            }
            n = sumSquareDigits(n);
        }
        System.out.println("Đây không phải số hạnh phúc");
    }


    static int sumSquareDigits(int n) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum += digit * digit;
            n /= 10;
        }
        return sum;
    }
}
