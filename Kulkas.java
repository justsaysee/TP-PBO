public class Kulkas extends PerangkatElektronik {
    private int suhu;

    public Kulkas(String nama, double daya) {
        super(nama, daya);
        this.suhu = 4;
    }

    @Override
    public double hitungKonsumsiReal() {
        if (!isHidup) return 0;
        if (suhu < 0) {
            return dayaDasar * 1.3;
        }
        return dayaDasar;
    }

    public void aturSuhu(int s) {
        if (s < -10) s = -10;
        if (s > 10) s = 10;
        this.suhu = s;
        System.out.println(">> Suhu " + nama + " diatur ke " + suhu + "C");
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println(" | Pendingin: " + suhu + "C");
    }
}