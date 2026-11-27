package easy;

import java.util.Scanner;

public class Q138 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();
        
        // n만큼 순회하며 출력
        for (int i = 0; i < n; i++) {
            // n - i만큼 반복해서 별 출력
            System.out.println("*".repeat(n - i));
    }
    }
}