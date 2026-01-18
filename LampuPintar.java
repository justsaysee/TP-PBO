public class LampuPintar extends PerangkatElektronik {
    private int kecerahan;

    public LampuPintar(String nama, double daya) {
        super(nama, daya);
        this.kecerahan = 100;
    }

    @Override
    public double hitungKonsumsiReal() {
        if (!isHidup) return 0;
        return dayaDasar * (kecerahan / 100.0);
    }

    public void aturKecerahan(int level) {
        if (level < 1) level = 1;
        if (level > 100) level = 100;
        this.kecerahan = level;
        System.out.println(">> Kecerahan " + nama + " diatur ke " + level + "%");
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println(" | Mode: " + kecerahan + "% Brightness");
    }
}