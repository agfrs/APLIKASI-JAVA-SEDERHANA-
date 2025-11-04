import java.util.Scanner;
import java.text.DecimalFormat;

public class AplikasiRestoran {
   
    static class Menu {
        String nama;
        double harga;
        String kategori;
        
        Menu(String nama, double harga, String kategori) {
            this.nama = nama;
            this.harga = harga;
            this.kategori = kategori;
        }
    }
    
    
    static class Pesanan {
        Menu menu;
        int jumlah;
        
        Pesanan(Menu menu, int jumlah) {
            this.menu = menu;
            this.jumlah = jumlah;
        }
    }
    
    
    static Menu[] daftarMenu = {
        new Menu("Nasi Padang", 25000, "makanan"),
        new Menu("Ayam Goreng", 20000, "makanan"),
        new Menu("Rendang", 30000, "makanan"),
        new Menu("Gado-gado", 15000, "makanan"),
        new Menu("Es Teh", 8000, "minuman"),
        new Menu("Jus Jeruk", 12000, "minuman"),
        new Menu("Kopi", 10000, "minuman"),
        new Menu("Air Mineral", 5000, "minuman")
    };
    
    static Scanner scanner = new Scanner(System.in);
    static DecimalFormat df = new DecimalFormat("#,###.00");
    
    public static void main(String[] args) {
        System.out.println("=== SELAMAT DATANG DI RESTORAN SEDERHANA ===");
        
       
        tampilkanMenu();
        
       
        Pesanan[] pesanan = prosesPemesanan();
        
        
        if (pesanan.length > 0) {
            hitungDanCetakStruk(pesanan);
        } else {
            System.out.println("Tidak ada pesanan. Terima kasih!");
        }
    }
    
    
    static void tampilkanMenu() {
        System.out.println("\n=== DAFTAR MENU ===");
        System.out.println("MAKANAN:");
        for (Menu menu : daftarMenu) {
            if (menu.kategori.equals("makanan")) {
                System.out.println("- " + menu.nama + " : Rp " + df.format(menu.harga));
            }
        }
        
        System.out.println("\nMINUMAN:");
        for (Menu menu : daftarMenu) {
            if (menu.kategori.equals("minuman")) {
                System.out.println("- " + menu.nama + " : Rp " + df.format(menu.harga));
            }
        }
        System.out.println();
    }
    
    static Pesanan[] prosesPemesanan() {
        Pesanan[] pesanan = new Pesanan[4];
        int jumlahPesanan = 0;
        
        System.out.println("=== PEMESANAN ===");
        System.out.println("Masukkan pesanan Anda (maksimal 4 menu)");
        System.out.println("Format: Nama Menu = Jumlah");
        System.out.println("Ketik 'selesai' untuk mengakhiri pemesanan\n");
        
        while (jumlahPesanan < 4) {
            System.out.print("Pesanan " + (jumlahPesanan + 1) + ": ");
            String input = scanner.nextLine().trim();
            
            if (input.equalsIgnoreCase("selesai")) {
                break;
            }
            
           
            String[] parts = input.split("=");
            if (parts.length != 2) {
                System.out.println("Format salah! Gunakan: Nama Menu = Jumlah");
                continue;
            }
            
            String namaMenu = parts[0].trim();
            int jumlah;
            
            try {
                jumlah = Integer.parseInt(parts[1].trim());
                if (jumlah <= 0) {
                    System.out.println("Jumlah harus lebih dari 0!");
                    continue;
                }
            } catch (NumberFormatException e) {
                System.out.println("Jumlah harus berupa angka!");
                continue;
            }
            
            
            Menu menuDitemukan = cariMenu(namaMenu);
            if (menuDitemukan == null) {
                System.out.println("Menu '" + namaMenu + "' tidak ditemukan!");
                continue;
            }
            
           
            pesanan[jumlahPesanan] = new Pesanan(menuDitemukan, jumlah);
            jumlahPesanan++;
            System.out.println("✓ " + menuDitemukan.nama + " x" + jumlah + " ditambahkan");
            
            if (jumlahPesanan >= 4) {
                System.out.println("Maksimal pesanan (4 menu) telah tercapai.");
                break;
            }
        }
        
        Pesanan[] result = new Pesanan[jumlahPesanan];
        for (int i = 0; i < jumlahPesanan; i++) {
            result[i] = pesanan[i];
        }
        
        return result;
    }
    
    
    static Menu cariMenu(String nama) {
        for (Menu menu : daftarMenu) {
            if (menu.nama.equalsIgnoreCase(nama)) {
                return menu;
            }
        }
        return null;
    }
    
   
    static void hitungDanCetakStruk(Pesanan[] pesanan) {
        System.out.println("\n=== STRUK PESANAN ===");
        
        double subtotal = 0;
        double totalMinuman = 0;
        boolean adaMinuman = false;
        int itemMinumanTermurah = -1;
        double hargaMinumanTermurah = Double.MAX_VALUE;
        
        
        for (int i = 0; i < pesanan.length; i++) {
            Pesanan p = pesanan[i];
            double totalItem = p.menu.harga * p.jumlah;
            subtotal += totalItem;
            
            
            if (p.menu.kategori.equals("minuman")) {
                adaMinuman = true;
                totalMinuman += totalItem;
                if (p.menu.harga < hargaMinumanTermurah) {
                    hargaMinumanTermurah = p.menu.harga;
                    itemMinumanTermurah = i;
                }
            }
            
           
            System.out.printf("%-15s x%-2d @ Rp %-8s = Rp %s%n",
                p.menu.nama, p.jumlah, 
                df.format(p.menu.harga), 
                df.format(totalItem));
        }
        
        System.out.println("-------------------------------");
        System.out.printf("Subtotal: Rp %s%n", df.format(subtotal));
        
        
        double pajak = subtotal * 0.1;
        System.out.printf("Pajak (10%%): Rp %s%n", df.format(pajak));
        
        double biayaPelayanan = 20000;
        System.out.printf("Biaya Pelayanan: Rp %s%n", df.format(biayaPelayanan));
        
        double totalSebelumDiskon = subtotal + pajak + biayaPelayanan;
        System.out.printf("Total Sebelum Diskon: Rp %s%n", df.format(totalSebelumDiskon));
        
        
        double diskon = 0;
        double potonganMinuman = 0;
        String infoDiskon = "";
        
        
        if (subtotal > 100000) {
            diskon = totalSebelumDiskon * 0.1;
            infoDiskon += "Diskon 10%: Rp " + df.format(diskon) + "\n";
        }
        
        
        if (subtotal > 50000 && adaMinuman && itemMinumanTermurah != -1) {
            potonganMinuman = hargaMinumanTermurah;
            infoDiskon += "Penawaran BOGO minuman: Rp " + df.format(potonganMinuman) + "\n";
        }
        
        if (!infoDiskon.isEmpty()) {
            System.out.println("\n=== PENAWARAN KHUSUS ===");
            System.out.print(infoDiskon);
        }
        
        
        double totalAkhir = totalSebelumDiskon - diskon - potonganMinuman;
        
        System.out.println("-------------------------------");
        System.out.printf("TOTAL AKHIR: Rp %s%n", df.format(totalAkhir));
        System.out.println("===============================");
        System.out.println("Terima kasih atas kunjungan Anda!");
    }
}