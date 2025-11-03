package org.tugas1.pbw;

import java.util.Scanner;

public class MainApp {
    static class MenuItem {
        String nama;
        int harga;
        String kategori;

        MenuItem(String nama, int harga, String kategori) {
            this.nama = nama;
            this.harga = harga;
            this.kategori = kategori;
        }
    }

    // data menu dalam array
    static final MenuItem[] MENU = new MenuItem[] {
            new MenuItem("Sate Ayam", 25000, "MAKANAN"),
            new MenuItem("Sate Kambing", 30000, "MAKANAN"),
            new MenuItem("Sop Ayam", 30000, "MAKANAN"),
            new MenuItem("Sop Kambing", 35000, "MAKANAN"),
            new MenuItem("Teh Manis", 5000, "MINUMAN"),
            new MenuItem("Es Jeruk", 7000, "MINUMAN"),
            new MenuItem("Kopi Liong", 6000, "MINUMAN"),
            new MenuItem("Kopi Mix", 7000, "MINUMAN"),
            new MenuItem("Air Mineral", 6000, "MINUMAN")
    };

    static void cetakBarisMenu(MenuItem m) {
        System.out.printf("%-18s %-12s (%s)%n", m.nama, m.harga, m.kategori);
    }

    // menampilkan menu
    static void tampilkanMenu() {
        System.out.println("=== MENU RESTORAN ===");

        System.out.println("\n-- MAKANAN --");
        cetakBarisMenu(MENU[0]);
        cetakBarisMenu(MENU[1]);
        cetakBarisMenu(MENU[2]);
        cetakBarisMenu(MENU[3]);

        System.out.println("\n-- MINUMAN --");
        cetakBarisMenu(MENU[4]);
        cetakBarisMenu(MENU[5]);
        cetakBarisMenu(MENU[6]);
        cetakBarisMenu(MENU[7]);
        cetakBarisMenu(MENU[8]);

        System.out.println("\nFormat input (maks 4 item): Nama Menu = jumlah");
        System.out.println("Contoh: Sate Ayam = 2");
        System.out.println("Kosongkan baris untuk melewati.\n");
    }

    static MenuItem cariMenu(String inputNama) {
        if (inputNama == null)
            return null;
        String k = inputNama.trim().toLowerCase();

        switch (k) {
            case "sate ayam":
                return MENU[0];
            case "sate kambing":
                return MENU[1];
            case "sop ayam":
                return MENU[2];
            case "sop kambing":
                return MENU[3];
            case "teh manis":
                return MENU[4];
            case "es jeruk":
                return MENU[5];
            case "kopi liong":
                return MENU[6];
            case "kopi mix":
                return MENU[7];
            case "air mineral":
                return MENU[8];
            default:
                return null;
        }
    }

    static class Pesanan {
        MenuItem item1;
        Integer qty1;
        MenuItem item2;
        Integer qty2;
        MenuItem item3;
        Integer qty3;
        MenuItem item4;
        Integer qty4;
    }

    static Pesanan terimaPesanan(Scanner sc) {
        Pesanan p = new Pesanan();
        p.item1 = null;
        p.qty1 = 0;
        p.item2 = null;
        p.qty2 = 0;
        p.item3 = null;
        p.qty3 = 0;
        p.item4 = null;
        p.qty4 = 0;

        System.out.print("Item 1: ");
        prosesSatuBaris(sc.nextLine(), p, 1);

        System.out.print("Item 2: ");
        prosesSatuBaris(sc.nextLine(), p, 2);

        System.out.print("Item 3: ");
        prosesSatuBaris(sc.nextLine(), p, 3);

        System.out.print("Item 4: ");
        prosesSatuBaris(sc.nextLine(), p, 4);

        return p;
    }

    static void prosesSatuBaris(String line, Pesanan p, int slot) {
        if (line == null || line.trim().isEmpty())
            return;
        String[] parts = line.split("=");
        if (parts.length != 2) {
            System.out.println("Format salah. Gunakan: Nama Menu = jumlah (slot " + slot + " diabaikan).");
            return;
        }
        String nama = parts[0].trim();
        String qtyStr = parts[1].trim();

        MenuItem item = cariMenu(nama);
        if (item == null) {
            System.out.println("Menu \"" + nama + "\" tidak ditemukan (slot " + slot + " diabaikan).");
            return;
        }
        int qty;
        try {
            qty = Integer.parseInt(qtyStr);
            if (qty <= 0)
                throw new NumberFormatException();
        } catch (NumberFormatException e) {
            System.out.println("Jumlah harus bilangan bulat > 0 (slot " + slot + " diabaikan).");
            return;
        }

        switch (slot) {
            case 1:
                p.item1 = item;
                p.qty1 = qty;
                break;
            case 2:
                p.item2 = item;
                p.qty2 = qty;
                break;
            case 3:
                p.item3 = item;
                p.qty3 = qty;
                break;
            case 4:
                p.item4 = item;
                p.qty4 = qty;
                break;
            default:
                break;
        }
    }

    // perhitungan
    static class HasilHitung {
        int subtotal;
        int pajak;
        int pelayanan;
        int potonganBogo;
        int setelahBogo;
        int setelahPajak;
        int diskon;
        int total;
        boolean bogoApplied;
        boolean diskonApplied;
    }

    static HasilHitung hitungTotal(Pesanan p) {
        HasilHitung h = new HasilHitung();

        // subtotal
        int lt1 = (p.item1 != null) ? p.item1.harga * p.qty1 : 0;
        int lt2 = (p.item2 != null) ? p.item2.harga * p.qty2 : 0;
        int lt3 = (p.item3 != null) ? p.item3.harga * p.qty3 : 0;
        int lt4 = (p.item4 != null) ? p.item4.harga * p.qty4 : 0;

        h.subtotal = lt1 + lt2 + lt3 + lt4;

        // beli 1 grasi 1 minuman jika subtotal lebih dari 50k
        int pot1 = (p.item1 != null && "MINUMAN".equals(p.item1.kategori)) ? p.item1.harga * (p.qty1 / 2) : 0;
        int pot2 = (p.item2 != null && "MINUMAN".equals(p.item2.kategori)) ? p.item2.harga * (p.qty2 / 2) : 0;
        int pot3 = (p.item3 != null && "MINUMAN".equals(p.item3.kategori)) ? p.item3.harga * (p.qty3 / 2) : 0;
        int pot4 = (p.item4 != null && "MINUMAN".equals(p.item4.kategori)) ? p.item4.harga * (p.qty4 / 2) : 0;
        
        if (h.subtotal > 50000) {
            h.potonganBogo = pot1 + pot2 + pot3 + pot4;
            h.bogoApplied = h.potonganBogo > 0;
        } else {
            h.potonganBogo = 0;
            h.bogoApplied = false;
        }
        
        h.setelahBogo = h.subtotal - h.potonganBogo;

        h.pajak = h.setelahBogo * 10/100;
        
        h.setelahPajak = h.setelahBogo + h.pajak;

        h.pelayanan = h.setelahPajak + 20000;

        // diskon 10% jika subtotal lebih dari 100k
        if (h.pelayanan > 100000) {
            h.diskon = (int)(h.pelayanan * 0.10);
            h.diskonApplied = true;
        } else {
            h.diskon = 0;
            h.diskonApplied = false;
        }

        h.total = h.pelayanan - h.diskon;
        return h;
    }

    static void cetakBarisStruk(MenuItem it, Integer qty) {
        if (it == null || qty == null || qty <= 0)
            return;
        int line = it.harga * qty;
        System.out.printf("%-20s %6d %12s %14s%n", it.nama, qty, it.harga, line);
    }

    // cetak struk
    static void cetakStruk(Pesanan p, HasilHitung h) {
        System.out.println("\n=========== STRUK PESANAN ===========");
        System.out.printf("%-20s %6s %12s %14s%n", "Item", "Qty", "Harga", "Total/Item");
        System.out.println("-----------------------------------------------");
        cetakBarisStruk(p.item1, p.qty1);
        cetakBarisStruk(p.item2, p.qty2);
        cetakBarisStruk(p.item3, p.qty3);
        cetakBarisStruk(p.item4, p.qty4);
        System.out.println("-----------------------------------------------");

        System.out.printf("%-28s %18s%n", "Subtotal", h.subtotal);
        if (h.bogoApplied) {
            System.out.printf("%-28s %18s%n", "Promo Beli 1 Gratis 1 (Minuman)", "-" + h.potonganBogo);
        }
        if (h.diskonApplied) {
            System.out.printf("%-28s %18s%n", "Diskon 10% (> 100.000)", "-" + h.diskon);
        }
        System.out.printf("%-28s %18s%n", "Pajak 10%", h.pajak);
        System.out.printf("%-28s %18s%n", "Biaya Pelayanan", 20000);
        System.out.println("-----------------------------------------------");
        System.out.printf("%-28s %18s%n", "TOTAL BAYAR", h.total);
        System.out.println("===============================================");
        System.out.println("Terima kasih sudah berkunjung!");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        tampilkanMenu();
        Pesanan p = terimaPesanan(sc);

        // jika tidak ada item valid, keluar
        if ((p.item1 == null || p.qty1 <= 0) &&
            (p.item2 == null || p.qty2 <= 0) &&
            (p.item3 == null || p.qty3 <= 0) &&
            (p.item4 == null || p.qty4 <= 0)) {
            System.out.println("Tidak ada pesanan valid. Terima kasih.");
            return;
        }

        HasilHitung h = hitungTotal(p);
        cetakStruk(p, h);
    }
}
