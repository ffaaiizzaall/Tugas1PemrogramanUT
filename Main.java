import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

        
        Menu[] menu = {
            new Menu("Nasi Goreng", 20000, "Makanan"),
            new Menu("Ayam Bakar", 30000, "Makanan"),
            new Menu("Sate Ayam", 25000, "Makanan"),
            new Menu("Nasi Padang", 20000, "Makanan"),
            new Menu("Es Teh", 5000, "Minuman"),
            new Menu("Es Jeruk", 10000, "Minuman"),
            new Menu("Kopi Hitam", 10000, "Minuman"),
            new Menu("Jus Alpukat", 15000, "Minuman")
        };

        System.out.println("===== MENU RESTORAN =====");
        System.out.println("Kategori: Makanan");
        System.out.println("1. " + menu[0].nama + " - " + formatHarga(menu[0].harga));
        System.out.println("2. " + menu[1].nama + " - " + formatHarga(menu[1].harga));
        System.out.println("3. " + menu[2].nama + " - " + formatHarga(menu[2].harga));
        System.out.println("4. " + menu[3].nama + " - " + formatHarga(menu[3].harga));

        System.out.println("\nKategori: Minuman");
        System.out.println("5. " + menu[4].nama + " - " + formatHarga(menu[4].harga));
        System.out.println("6. " + menu[5].nama + " - " + formatHarga(menu[5].harga));
        System.out.println("7. " + menu[6].nama + " - " + formatHarga(menu[6].harga));
        System.out.println("8. " + menu[7].nama + " - " + formatHarga(menu[7].harga));



        System.out.println("\nMasukkan pesanan Anda (maksimal 4 menu):");

        System.out.print("Menu 1: ");
        String menu1 = input.nextLine();
        System.out.print("Jumlah: ");
        int jumlah1 = input.nextInt();
        input.nextLine();

        
        System.out.print("Apakah ingin pesan menu lain? (y/n): ");
        String lanjut2 = input.nextLine();
        String menu2 = "";
        int jumlah2 = 0;
        String menu3 = "";
        int jumlah3 = 0;
        String menu4 = "";
        int jumlah4 = 0;

        if (lanjut2.equalsIgnoreCase("y")) {
            System.out.print("Menu 2: ");
            menu2 = input.nextLine();
            System.out.print("Jumlah: ");
            jumlah2 = input.nextInt();
            input.nextLine();

            
            System.out.print("Apakah ingin pesan menu lain? (y/n): ");
            String lanjut3 = input.nextLine();
            if (lanjut3.equalsIgnoreCase("y")) {
                System.out.print("Menu 3: ");
                menu3 = input.nextLine();
                System.out.print("Jumlah: ");
                jumlah3 = input.nextInt();
                input.nextLine();

                
                System.out.print("Apakah ingin pesan menu lain? (y/n): ");
                String lanjut4 = input.nextLine();
                if (lanjut4.equalsIgnoreCase("y")) {
                    System.out.print("Menu 4: ");
                    menu4 = input.nextLine();
                    System.out.print("Jumlah: ");
                    jumlah4 = input.nextInt();
                    input.nextLine();
                }
            }
        }

    
        double total = 0;
        double harga1 = cariHarga(menu, menu1) * jumlah1;
        total += harga1;

        double harga2 = cariHarga(menu, menu2) * jumlah2;
        total += harga2;

        double harga3 = cariHarga(menu, menu3) * jumlah3;
        total += harga3;

        double harga4 = cariHarga(menu, menu4) * jumlah4;
        total += harga4;

        double pajak = total * 0.10;
        double layanan = 20000;

        double diskon = 0;
        boolean promoMinuman = false;

        if (total > 100000) {
            diskon = total * 0.10;
        } else if (total > 50000) {
            promoMinuman = true;
        }

        double totalAkhir = total + pajak + layanan - diskon;

        System.out.println("\n===== STRUK PEMBAYARAN =====");
        if (!menu1.isEmpty()) System.out.println(menu1 + " x" + jumlah1 + " = " + formatHarga(harga1));
        if (!menu2.isEmpty()) System.out.println(menu2 + " x" + jumlah2 + " = " + formatHarga(harga2));
        if (!menu3.isEmpty()) System.out.println(menu3 + " x" + jumlah3 + " = " + formatHarga(harga3));
        if (!menu4.isEmpty()) System.out.println(menu4 + " x" + jumlah4 + " = " + formatHarga(harga4));

        System.out.println("----------------------------");
        System.out.println("Total Pesanan : " + formatHarga(total));
        System.out.println("Pajak (10%)   : " + formatHarga(pajak));
        System.out.println("Biaya Layanan : " + formatHarga(layanan));

        if (diskon > 0) {
            System.out.println("Diskon 10%    : -" + formatHarga(diskon));
        } else if (promoMinuman) {
            System.out.println("Promo         : Beli 1 Gratis 1 (Minuman)");
        }

        System.out.println("----------------------------");
        System.out.println("Total Bayar   : " + formatHarga(totalAkhir));
        System.out.println("===== TERIMA KASIH =====");

        input.close();
    }

    public static String formatHarga(double harga) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        return nf.format(harga).replace(",00", "");
    }

    public static double cariHarga(Menu[] menu, String nama) {
        if (nama == null || nama.isEmpty()) return 0;
        nama = nama.replaceAll("\\s+", "").toLowerCase(); 

        for (Menu m : menu) {
            String namaBersih = m.nama.replaceAll("\\s+", "").toLowerCase();
            if (namaBersih.equals(nama)) {
                return m.harga;
            }
        }
        return 0;
    }
}
