import java.util.ArrayList;

public class RumahController {
    private ArrayList<PerangkatElektronik> daftarAlat;
    private double batasDayaMCB; // Kapasitas Listrik Rumah

    public RumahController(double batas) {
        this.daftarAlat = new ArrayList<>();
        this.batasDayaMCB = batas;
    }

    public void tambahPerangkat(PerangkatElektronik p) {
        daftarAlat.add(p);
    }

    public ArrayList<PerangkatElektronik> getList() {
        return daftarAlat;
    }

    public void nyalakanAlat(int index) {
        PerangkatElektronik alat = daftarAlat.get(index);

        alat.nyalakan();

        double totalLoad = hitungTotalLoad();

        if (totalLoad > batasDayaMCB) {
            System.out.println("\n[BAHAYA] JEPRET!! MCB TURUN!");
            System.out.println("Total Beban: " + totalLoad + " Watt > Kapasitas: " + batasDayaMCB + " Watt");
            System.out.println("Mematikan " + alat.getNama() + " secara paksa...");
            alat.matikan(); // Auto cut-off
        } else {
            System.out.println("\n>> Berhasil menyalakan " + alat.getNama());
            System.out.println(">> Beban Terkini: " + totalLoad + " Watt");
        }
    }

    public void matikanAlat(int index) {
        daftarAlat.get(index).matikan();
        System.out.println(">> " + daftarAlat.get(index).getNama() + " dimatikan.");
    }

    public double hitungTotalLoad() {
        double total = 0;
        for (PerangkatElektronik p : daftarAlat) {
            total += p.hitungKonsumsiReal(); // Polimorfisme bekerja disini
        }
        return total;
    }
}