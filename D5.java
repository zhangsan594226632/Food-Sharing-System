package demo1;

import java.util.Arrays;
import java.util.Scanner;


public class D5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        // 输入10个数字
        for(int i = 0; i < arr.length; i++){
            System.out.print("请输入第"+(i+1)+"个整数：");
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);// 对数组进行排序
        System.out.println("排序后的数组为：" + Arrays.toString(arr));
    }
}
