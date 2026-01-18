import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicProgressBarUI;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class MainGUI extends JFrame {

    private RumahController rumah;


    private JTextPane areaLog;
    private JComboBox<String> comboAlat;
    private JLabel labelTotalDaya;
    private JProgressBar barBeban;

    private final Color BG_DARK = new Color(30, 30, 30);
    private final Color BG_PANEL = new Color(45, 45, 45);
    private final Color ACCENT_CYAN = new Color(0, 255, 255);
    private final Color ACCENT_GREEN = new Color(0, 200, 83);
    private final Color ACCENT_RED = new Color(255, 82, 82);

    public MainGUI() {
        rumah = new RumahController(2200);
        rumah.tambahPerangkat(new LampuPintar("Lampu Teras", 20));
        rumah.tambahPerangkat(new AC("AC Kamar", 400));
        rumah.tambahPerangkat(new LampuPintar("Lampu R.Tamu", 25));
        rumah.tambahPerangkat(new Kulkas("Kulkas 2 Pintu", 150));
        rumah.tambahPerangkat(new KomporListrik("Kompor Induksi", 800));

        setTitle("Smart Home Hub 2026 (HTML View)");
        setSize(750, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG_DARK);

        JPanel panelAtas = new JPanel(new GridLayout(2, 1, 10, 10));
        panelAtas.setBackground(BG_PANEL);
        panelAtas.setBorder(new EmptyBorder(20, 20, 20, 20));

        labelTotalDaya = new JLabel("⚡ LOAD: 0 / 2200 W");
        labelTotalDaya.setForeground(ACCENT_CYAN);
        labelTotalDaya.setHorizontalAlignment(SwingConstants.CENTER);
        labelTotalDaya.setFont(new Font("Segoe UI", Font.BOLD, 28));

        barBeban = new JProgressBar(0, 2200);
        barBeban.setStringPainted(true);
        barBeban.setForeground(ACCENT_GREEN);
        barBeban.setBackground(BG_DARK);
        barBeban.setBorderPainted(false);
        barBeban.setFont(new Font("Consolas", Font.BOLD, 14));
        barBeban.setUI(new BasicProgressBarUI() {
            protected Color getSelectionBackground() { return Color.WHITE; }
            protected Color getSelectionForeground() { return Color.BLACK; }
        });

        panelAtas.add(labelTotalDaya);
        panelAtas.add(barBeban);
        add(panelAtas, BorderLayout.NORTH);

        areaLog = new JTextPane();
        areaLog.setEditable(false);
        areaLog.setContentType("text/html");
        areaLog.setBackground(BG_DARK);
        areaLog.putClientProperty(JEditorPane.HONOR_DISPLAY_PROPERTIES, Boolean.TRUE);

        JScrollPane scroll = new JScrollPane(areaLog);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(BG_DARK);
        add(scroll, BorderLayout.CENTER);

        JPanel panelBawah = new JPanel(new BorderLayout(15, 15));
        panelBawah.setBackground(BG_PANEL);
        panelBawah.setBorder(new EmptyBorder(20, 20, 20, 20));

        comboAlat = new JComboBox<>();
        comboAlat.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        comboAlat.setBackground(Color.WHITE);
        updateDropdown();

        JLabel lblPilih = new JLabel("Pilih Device:");
        lblPilih.setForeground(Color.WHITE);
        lblPilih.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JPanel panelPilih = new JPanel(new BorderLayout(10, 0));
        panelPilih.setBackground(BG_PANEL);
        panelPilih.add(lblPilih, BorderLayout.WEST);
        panelPilih.add(comboAlat, BorderLayout.CENTER);

        JPanel panelTombol = new JPanel(new GridLayout(1, 3, 15, 0));
        panelTombol.setBackground(BG_PANEL);

        JButton btnNyala = new ModernButton("POWER ON", new Color(0, 200, 83));
        JButton btnMati = new ModernButton("POWER OFF", new Color(211, 47, 47));
        JButton btnSetting = new ModernButton("SETTINGS ⚙", new Color(41, 121, 255));

        panelTombol.add(btnNyala);
        panelTombol.add(btnMati);
        panelTombol.add(btnSetting);

        panelBawah.add(panelPilih, BorderLayout.NORTH);
        panelBawah.add(panelTombol, BorderLayout.SOUTH);

        add(panelBawah, BorderLayout.SOUTH);

        btnNyala.addActionListener(e -> {
            int idx = comboAlat.getSelectedIndex();
            rumah.nyalakanAlat(idx);
            refreshTampilan();
        });

        btnMati.addActionListener(e -> {
            int idx = comboAlat.getSelectedIndex();
            rumah.matikanAlat(idx);
            refreshTampilan();
        });

        btnSetting.addActionListener(e -> {
            int idx = comboAlat.getSelectedIndex();
            PerangkatElektronik p = rumah.getList().get(idx);
            String input = null;
            if (p instanceof AC) {
                input = JOptionPane.showInputDialog(this, "Set Suhu AC (16-30°C):");
                if (isValid(input)) ((AC) p).aturSuhu(Integer.parseInt(input));
            } else if (p instanceof LampuPintar) {
                input = JOptionPane.showInputDialog(this, "Set Brightness (1-100%):");
                if (isValid(input)) ((LampuPintar) p).aturKecerahan(Integer.parseInt(input));
            } else if (p instanceof Kulkas) {
                input = JOptionPane.showInputDialog(this, "Set Suhu Kulkas (-10 s/d 10°C):");
                if (isValid(input)) ((Kulkas) p).aturSuhu(Integer.parseInt(input));
            } else if (p instanceof KomporListrik) {
                input = JOptionPane.showInputDialog(this, "Set Level Panas (1-5):");
                if (isValid(input)) ((KomporListrik) p).aturLevelPanas(Integer.parseInt(input));
            }
            refreshTampilan();
        });

        refreshTampilan();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private boolean isValid(String input) {
        return input != null && input.matches("-?\\d+");
    }
    private void refreshTampilan() {
        double total = rumah.hitungTotalLoad();

        labelTotalDaya.setText("⚡ LOAD: " + String.format("%.0f", total) + " / 2200 W");
        barBeban.setValue((int) total);
        if (total > 2200) {
            barBeban.setForeground(ACCENT_RED);
            labelTotalDaya.setForeground(ACCENT_RED);
            labelTotalDaya.setText("⚠️ OVERLOAD: " + total + " W");
        } else {
            barBeban.setForeground(ACCENT_GREEN);
            labelTotalDaya.setForeground(ACCENT_CYAN);
        }

        StringBuilder sb = new StringBuilder();

        sb.append("<html><head><style>");
        sb.append("body { font-family: 'Segoe UI', sans-serif; background-color: #1E1E1E; color: #f0f0f0; margin: 10px; }");
        sb.append("table { width: 100%; border-collapse: collapse; }");
        sb.append("th { text-align: left; padding: 12px; background-color: #333333; color: #00ffff; border-bottom: 2px solid #00aaaa; }");
        sb.append("td { padding: 10px; border-bottom: 1px solid #444444; }");
        sb.append(".on { color: #00ff00; font-weight: bold; text-shadow: 0 0 5px #00ff00; }"); // Efek Neon Hijau
        sb.append(".off { color: #ff5555; font-weight: bold; }"); // Merah redup
        sb.append("</style></head><body>");

        sb.append("<table>");
        sb.append("<tr>");
        sb.append("<th width='10%'>ID</th>");
        sb.append("<th width='40%'>DEVICE NAME</th>");
        sb.append("<th width='20%'>STATUS</th>");
        sb.append("<th width='30%'>DETAILS</th>");
        sb.append("</tr>");

        ArrayList<PerangkatElektronik> list = rumah.getList();
        for (int i = 0; i < list.size(); i++) {
            PerangkatElektronik p = list.get(i);

            String statusClass = p.isHidup() ? "on" : "off";
            String statusText = p.isHidup() ? "ACTIVE" : "SHUTDOWN";
            String detail = "-";

            if (p.isHidup()) {
                if (p instanceof AC) detail = "Cooling Mode";
                else if (p instanceof LampuPintar) detail = "Illuminating";
                else if (p instanceof Kulkas) detail = "Freezing";
                else if (p instanceof KomporListrik) detail = "Heating Element";
            }

            sb.append("<tr>");
            sb.append("<td>").append(i + 1).append("</td>");
            sb.append("<td><b>").append(p.getNama()).append("</b></td>");
            sb.append("<td class='").append(statusClass).append("'>").append(statusText).append("</td>");
            sb.append("<td><small>").append(detail).append("</small></td>");
            sb.append("</tr>");
        }
        sb.append("</table></body></html>");


        areaLog.setText(sb.toString());
    }

    private void updateDropdown() {
        comboAlat.removeAllItems();
        for (PerangkatElektronik p : rumah.getList()) {
            comboAlat.addItem(p.getNama());
        }
    }
    private static class ModernButton extends JButton {
        private Color baseColor;
        private Color hoverColor;
        public ModernButton(String text, Color color) {
            super(text);
            this.baseColor = color;
            this.hoverColor = color.brighter();
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setForeground(Color.WHITE);
            setFont(new Font("Segoe UI", Font.BOLD, 14));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) { setBackground(hoverColor); repaint(); }
                public void mouseExited(MouseEvent e) { setBackground(baseColor); repaint(); }
            });
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (getModel().isRollover()) g2.setColor(hoverColor);
            else g2.setColor(baseColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
            super.paintComponent(g);
            g2.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainGUI());
    }
}