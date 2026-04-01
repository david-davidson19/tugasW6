package JavaProblems; // 

import java.util.Arrays; // 

public class ProblemThree {
    public static void main(String[] args) {
        int arr[] = {12, 4, 3, 1, 9, 657}; // 
        int n = 3; // Mencari elemen terbesar ke-3 

        int ans = Arrays.stream(arr)                 // [1] Ubah array menjadi IntStream 
                .boxed()                             // [2] Konversi ke Stream<Integer> agar bisa sorted 
                .sorted((a, b) -> Integer.compare(b, a)) // Urutkan secara descending 
                .skip(n - 1)                         // [3] Lewati 2 elemen pertama (terbesar ke-1 dan ke-2) 
                .findFirst()                         // [4] Ambil elemen pertama yang tersisa 
                .orElse(0);                          // [5] Nilai default jika stream kosong 

        System.out.println("Elemen terbesar ke-3 adalah: " + ans); // 
    }
}