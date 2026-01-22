package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); //er

        // 读取整数
        int n = sc.nextInt();

        // 读取数组
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // 调用解决方案
        int result = solution(arr);

        // 输出结果
        System.out.println(result);
    }

    public static int solution(int[] nums) {
        // 解决方案
        return 0;
    }
}