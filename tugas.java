
import java.util.Scanner;

public class tugas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan Tinggi Segitiga: ");
        double tinggi = scanner.nextDouble();
        System.out.println("Masukkan Alas Segitiga");
        double alas= scanner.nextDouble();
        double luas = 0.5 * tinggi * alas;
        double sisi_miring = Math.sqrt((alas*alas)+(tinggi*tinggi));
        double keliling = alas + sisi_miring + sisi_miring;
        System.out.println("Luas segitiga adalah" + luas );
        System.out.println("Keliling segitiga adalah" + keliling);

        
       
    }
}