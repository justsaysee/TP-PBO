public abstract class PerangkatElektronik {
        protected String nama;
        protected double dayaDasar;
        protected boolean isHidup;

        public PerangkatElektronik(String nama, double dayaDasar) {
            this.nama = nama;
            this.dayaDasar = dayaDasar;
            this.isHidup = false;
        }

        // Method abstract (Wajib diisi oleh anak)
        public abstract double hitungKonsumsiReal();

        public void nyalakan() { this.isHidup = true; }
        public void matikan() { this.isHidup = false; }

        public String getNama() { return nama; }
        public boolean isHidup() { return isHidup; }

        public void tampilkanInfo() {
            String status = isHidup ? "[ON]" : "[OFF]";
            System.out.printf("%-15s %-8s", nama, status);
        }
    }

