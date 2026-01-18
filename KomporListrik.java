public class KomporListrik extends PerangkatElektronik {
    private int levelPanas;

    public KomporListrik(String nama, double daya) {
        super(nama, daya);
        this.levelPanas = 1;
    }

    @Override
    public double hitungKonsumsiReal() {
        if (!isHidup) return 0;
        return dayaDasar * (levelPanas / 5.0);
    }

    public void aturLevelPanas(int level) {
        if (level < 1) level = 1;
        if (level > 5) level = 5;
        this.levelPanas = level;
        System.out.println(">> Level Panas " + nama + " diatur ke " + levelPanas);
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println(" | Heat Level: " + levelPanas);
    }
}