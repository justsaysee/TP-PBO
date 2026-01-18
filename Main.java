import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Naikkan daya rumah sedikit biar kuat nampung Kompor (misal 2200 VA)
        RumahController rumah = new RumahController(2200);

        // --- MENAMBAHKAN ALAT BARU DI SINI ---
        rumah.tambahPerangkat(new LampuPintar("Lampu Teras", 20));
        rumah.tambahPerangkat(new AC("AC Kamar", 400));
        rumah.tambahPerangkat(new LampuPintar("Lampu R.Tamu", 25));
        rumah.tambahPerangkat(new Kulkas("Kulkas 2 Pintu", 150));       // BARU
        rumah.tambahPerangkat(new KomporListrik("Kompor Induksi", 800)); // BARU

        while (true) {
            System.out.println("\n\n");
            System.out.println("=========================================");
            System.out.println("       DASHBOARD SMART HOME v3.0         ");
            System.out.println("   Beban Listrik: " + rumah.hitungTotalLoad() + " / 2200 Watt");
            System.out.println("=========================================");

            for (int i = 0; i < rumah.getList().size(); i++) {
                System.out.print((i + 1) + ". ");
                rumah.getList().get(i).tampilkanInfo();
            }
            System.out.println("=========================================");
            System.out.println("PILIH AKSI:");
            System.out.println("[1] Saklar Utama (Nyala/Mati)");
            System.out.println("[2] Khusus Pengaturan AC (Suhu)");
            System.out.println("[3] Khusus Pengaturan Lampu (Terang)");
            System.out.println("[4] Khusus Pengaturan Kulkas (Suhu)");      // MENU BARU
            System.out.println("[5] Khusus Pengaturan Kompor (Level)");     // MENU BARU
            System.out.println("[0] Keluar");
            System.out.print(">> Masukkan Pilihan Menu: ");

            int menu = input.nextInt();

            if (menu == 0) {
                System.out.println("Sistem dimatikan. Sampai jumpa!");
                break;
            }

            // --- MENU 1: SAKLAR ON/OFF ---
            if (menu == 1) {
                System.out.print("Masukkan Nomor Alat (1-" + rumah.getList().size() + "): ");
                int idx = input.nextInt() - 1;

                if (idx >= 0 && idx < rumah.getList().size()) {
                    PerangkatElektronik p = rumah.getList().get(idx);
                    if (p.isHidup()) {
                        rumah.matikanAlat(idx);
                    } else {
                        rumah.nyalakanAlat(idx);
                    }
                } else {
                    System.out.println("[X] Nomor alat tidak ditemukan!");
                }
            }

            // --- MENU 2: KHUSUS AC ---
            else if (menu == 2) {
                System.out.println("\n--- DAFTAR KHUSUS AC ---");
                boolean adaAC = false;
                for (int i = 0; i < rumah.getList().size(); i++) {
                    PerangkatElektronik p = rumah.getList().get(i);
                    if (p instanceof AC) {
                        System.out.println("Nomor " + (i + 1) + " : " + p.getNama());
                        adaAC = true;
                    }
                }
                if (adaAC) {
                    System.out.print("Pilih Nomor AC di atas: ");
                    int idx = input.nextInt() - 1;
                    if (idx >= 0 && idx < rumah.getList().size() && rumah.getList().get(idx) instanceof AC) {
                        System.out.print("Masukkan Suhu Baru (16-30): ");
                        int suhu = input.nextInt();
                        ((AC) rumah.getList().get(idx)).aturSuhu(suhu);
                    } else {
                        System.out.println("[X] Salah nomor! Itu bukan AC.");
                    }
                } else {
                    System.out.println("(Tidak ada AC di rumah ini)");
                }
            }

            // --- MENU 3: KHUSUS LAMPU ---
            else if (menu == 3) {
                System.out.println("\n--- DAFTAR KHUSUS LAMPU ---");
                boolean adaLampu = false;
                for (int i = 0; i < rumah.getList().size(); i++) {
                    PerangkatElektronik p = rumah.getList().get(i);
                    if (p instanceof LampuPintar) {
                        System.out.println("Nomor " + (i + 1) + " : " + p.getNama());
                        adaLampu = true;
                    }
                }
                if (adaLampu) {
                    System.out.print("Pilih Nomor Lampu di atas: ");
                    int idx = input.nextInt() - 1;
                    if (idx >= 0 && idx < rumah.getList().size() && rumah.getList().get(idx) instanceof LampuPintar) {
                        System.out.print("Masukkan Tingkat Terang (1-100): ");
                        int trg = input.nextInt();
                        ((LampuPintar) rumah.getList().get(idx)).aturKecerahan(trg);
                    } else {
                        System.out.println("[X] Salah nomor! Itu bukan Lampu.");
                    }
                } else {
                    System.out.println("(Tidak ada Lampu di rumah ini)");
                }
            }

            // --- MENU 4: KHUSUS KULKAS (BARU) ---
            else if (menu == 4) {
                System.out.println("\n--- DAFTAR KHUSUS KULKAS ---");
                boolean adaKulkas = false;
                for (int i = 0; i < rumah.getList().size(); i++) {
                    PerangkatElektronik p = rumah.getList().get(i);
                    if (p instanceof Kulkas) {
                        System.out.println("Nomor " + (i + 1) + " : " + p.getNama());
                        adaKulkas = true;
                    }
                }
                if (adaKulkas) {
                    System.out.print("Pilih Nomor Kulkas di atas: ");
                    int idx = input.nextInt() - 1;
                    if (idx >= 0 && idx < rumah.getList().size() && rumah.getList().get(idx) instanceof Kulkas) {
                        System.out.print("Masukkan Suhu Kulkas (-10 s/d 10): ");
                        int suhu = input.nextInt();
                        ((Kulkas) rumah.getList().get(idx)).aturSuhu(suhu);
                    } else {
                        System.out.println("[X] Salah nomor! Itu bukan Kulkas.");
                    }
                } else {
                    System.out.println("(Tidak ada Kulkas di rumah ini)");
                }
            }

            // --- MENU 5: KHUSUS KOMPOR (BARU) ---
            else if (menu == 5) {
                System.out.println("\n--- DAFTAR KHUSUS KOMPOR ---");
                boolean adaKompor = false;
                for (int i = 0; i < rumah.getList().size(); i++) {
                    PerangkatElektronik p = rumah.getList().get(i);
                    if (p instanceof KomporListrik) {
                        System.out.println("Nomor " + (i + 1) + " : " + p.getNama());
                        adaKompor = true;
                    }
                }
                if (adaKompor) {
                    System.out.print("Pilih Nomor Kompor di atas: ");
                    int idx = input.nextInt() - 1;
                    if (idx >= 0 && idx < rumah.getList().size() && rumah.getList().get(idx) instanceof KomporListrik) {
                        System.out.print("Masukkan Level Panas (1-5): ");
                        int level = input.nextInt();
                        ((KomporListrik) rumah.getList().get(idx)).aturLevelPanas(level);
                    } else {
                        System.out.println("[X] Salah nomor! Itu bukan Kompor.");
                    }
                } else {
                    System.out.println("(Tidak ada Kompor di rumah ini)");
                }
            }
        }
    }
}