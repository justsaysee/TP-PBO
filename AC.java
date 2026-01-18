public class AC extends PerangkatElektronik {
    private int suhu;

    public AC(String nama, double daya) {
        super(nama, daya);
        this.suhu = 24; // Default suhu ruang
    }

    @Override
    public double hitungKonsumsiReal() {
        if (!isHidup) return 0;
        // Rumus: Semakin dingin (suhu rendah), daya semakin naik drastis
        double faktorBeban = 1.0;
        if (suhu < 24) {
            faktorBeban += (24 - suhu) * 0.15; // Naik 15% tiap turun 1 derajat
        }
        return dayaDasar * faktorBeban;
    }

    public void aturSuhu(int s) {
        if (s < 16) s = 16;
        if (s > 30) s = 30;
        this.suhu = s;
        System.out.println(">> Suhu " + nama + " diatur ke " + s + " Derajat");
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println(" | Mode: Pendingin " + suhu + "C");
    }
}