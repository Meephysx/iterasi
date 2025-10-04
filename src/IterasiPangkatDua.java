import java.util.Scanner;

public class IterasiPangkatDua {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan bilangan yang ingin dipangkatkan 2: ");
        int n = input.nextInt();
        
        // Proses iteratif menghitung n^2
        int hasil = 0;
        for (int i = 1; i <= n; i++) {
            hasil += n; // penjumlahan n sebanyak n kali
        }
        
        System.out.println("Hasil dari " + n + "^2 adalah: " + hasil);
        input.close();
    }
}
