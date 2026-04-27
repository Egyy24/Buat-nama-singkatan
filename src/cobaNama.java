import java.util.Scanner;

public class cobaNama {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukan nama lengkap (akhiri dengan titik): ");
        String nama = input.nextLine();

        String singkatan = "";
        boolean tadiSpasi = true;

        for (int i = 0; i < nama.length(); i++) {
            char huruf = nama.charAt(i);

            if (tadiSpasi && huruf != ' ') {
                singkatan += huruf;
            }

            if (huruf == '.') {
                break;
            }

            if (huruf == ' ') {
                tadiSpasi = true;
            } else {
                tadiSpasi = false;
            }
        }

        System.out.println(singkatan);
    }
}