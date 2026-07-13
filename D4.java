package demo1;

import java.io.FileReader;
import java.io.IOException;

public class D4 {
    public static void main(String[] args) {
        int[] upper = new int[26]; // A-Z  0-25
        int[] lower = new int[26]; // a-z  0-25
        try (FileReader fr = new FileReader("C:\\javadev\\calcCharNum.txt")) {
            int ch;
            while ((ch = fr.read()) != -1) {
                if (ch >= 'A' && ch <= 'Z') {
                    upper[ch - 'A']++;
                } else if (ch >= 'a' && ch <= 'z') {
                    lower[ch - 'a']++;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        // 输出大写
        for (int i = 0; i < 26; i++) {
            System.out.print((char) ('A' + i) + "(" + upper[i] + "),");
        }
        System.out.println("\n");
        // 输出小写
        for (int i = 0; i < 26; i++) {
            System.out.print((char) ('a' + i) + "(" + lower[i] + "),");
        }
    }
}
