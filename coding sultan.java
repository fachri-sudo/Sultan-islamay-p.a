public class Sultan {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int n, jumlahBahaya = 0;
        double arus, min, max, total = 0;
        double batasAman;
        int sampelTerbesar = 1;

        // Input jumlah sampel
        System.out.print("Masukkan jumlah sampel: ");
        n = input.nextInt();

        // Input batas aman
        System.out.print("Masukkan batas aman arus (A): ");
        batasAman = input.nextDouble();

        // Input arus pertama
        System.out.print("Masukkan arus sampel ke-1: ");
        arus = input.nextDouble();

        min = arus;
        max = arus;
        total = arus;

        if (arus > batasAman) {
            jumlahBahaya++;
        }

        // Input sampel berikutnya
        for (int i = 2; i <= n; i++) {
            System.out.print("Masukkan arus sampel ke-" + i + ": ");
            arus = input.nextDouble();

            total += arus;

            if (arus < min) {
                min = arus;
            }

            if (arus > max) {
                max = arus;
                sampelTerbesar = i;
            }

            if (arus > batasAman) {
                jumlahBahaya++;
            }
        }

        // Menghitung rata-rata
        double rataRata = total / n;

        // Menampilkan hasil
        System.out.println("\n=== HASIL ANALISIS ARUS ===");
        System.out.println("Arus minimum       : " + min + " A");
        System.out.println("Arus maksimum      : " + max + " A");
        System.out.println("Arus rata-rata     : " + rataRata + " A");
        System.out.println("Sampel terbesar    : " + sampelTerbesar);
        System.out.println("Jumlah melewati batas aman: " + jumlahBahaya);

        // Rekomendasi
        if (jumlahBahaya > 0) {
            System.out.println("Rekomendasi: Periksa rangkaian karena terdapat arus yang melewati batas aman.");
        } else {
            System.out.println("Rekomendasi: Arus masih berada dalam batas aman yang ditentukan.");
        }

        input.close();
    }
}
