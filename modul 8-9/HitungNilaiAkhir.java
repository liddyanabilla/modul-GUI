import java.awt.*;
import java.awt.event.*;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.border.*;

// ══════════════════════════════════════════════════════════════════════════════
//  BASE CLASS  ─ MataKuliah
// ══════════════════════════════════════════════════════════════════════════════
abstract class MataKuliah {
    protected String nama;
    protected double tugas, kuis, uts, uas;

    public MataKuliah(String nama) { this.nama = nama; }

    public void setNilai(double tugas, double kuis, double uts, double uas) {
        this.tugas = tugas;
        this.kuis  = kuis;
        this.uts   = uts;
        this.uas   = uas;
    }

    /** Setiap subclass mengimplementasikan rumus sendiri */
    public abstract double hitungNilaiAkhir();

    public abstract String getRumus();   // deskripsi rumus untuk tooltip

    public String getNama() { return nama; }
}

// ══════════════════════════════════════════════════════════════════════════════
//  SUBCLASS 1 ─ Pemlan  (Pemrograman Lanjut)
//  Rumus: 20%Tugas + 20%Kuis + 25%UTS + 35%UAS
// ══════════════════════════════════════════════════════════════════════════════
class Pemlan extends MataKuliah {
    public Pemlan() { super("Pemlan"); }

    @Override public double hitungNilaiAkhir() {
        return (tugas * 0.20) + (kuis * 0.20) + (uts * 0.25) + (uas * 0.35);
    }
    @Override public String getRumus() {
        return "20% Tugas + 20% Kuis + 25% UTS + 35% UAS";
    }
}

// ══════════════════════════════════════════════════════════════════════════════
//  SUBCLASS 2 ─ ASD  (Algoritma & Struktur Data)
//  Rumus: 30%Tugas + 10%Kuis + 30%UTS + 30%UAS
// ══════════════════════════════════════════════════════════════════════════════
class ASD extends MataKuliah {
    public ASD() { super("ASD"); }

    @Override public double hitungNilaiAkhir() {
        return (tugas * 0.30) + (kuis * 0.10) + (uts * 0.30) + (uas * 0.30);
    }
    @Override public String getRumus() {
        return "30% Tugas + 10% Kuis + 30% UTS + 30% UAS";
    }
}

// ══════════════════════════════════════════════════════════════════════════════
//  SUBCLASS 3 ─ Matkomlan  (Matematika Komputasi Lanjut)
//  Rumus: 15%Tugas + 25%Kuis + 30%UTS + 30%UAS
// ══════════════════════════════════════════════════════════════════════════════
class Matkomlan extends MataKuliah {
    public Matkomlan() { super("Matkomlan"); }

    @Override public double hitungNilaiAkhir() {
        return (tugas * 0.15) + (kuis * 0.25) + (uts * 0.30) + (uas * 0.30);
    }
    @Override public String getRumus() {
        return "15% Tugas + 25% Kuis + 30% UTS + 30% UAS";
    }
}

// ══════════════════════════════════════════════════════════════════════════════
//  SUBCLASS 4 ─ Probstat  (Probabilitas & Statistika)
//  Rumus: 10%Tugas + 30%Kuis + 20%UTS + 40%UAS
// ══════════════════════════════════════════════════════════════════════════════
class Probstat extends MataKuliah {
    public Probstat() { super("Probstat"); }

    @Override public double hitungNilaiAkhir() {
        return (tugas * 0.10) + (kuis * 0.30) + (uts * 0.20) + (uas * 0.40);
    }
    @Override public String getRumus() {
        return "10% Tugas + 30% Kuis + 20% UTS + 40% UAS";
    }
}

// ══════════════════════════════════════════════════════════════════════════════
//  MAIN GUI CLASS
// ══════════════════════════════════════════════════════════════════════════════
public class HitungNilaiAkhir extends JFrame {

    // ── Color palette ─────────────────────────────────────────────────────────
    private static final Color BG          = new Color(15, 20, 35);
    private static final Color CARD        = new Color(24, 30, 50);
    private static final Color CARD2       = new Color(30, 38, 62);
    private static final Color ACCENT      = new Color(94, 161, 255);
    private static final Color ACCENT2     = new Color(160, 110, 255);
    private static final Color TEXT        = new Color(220, 228, 245);
    private static final Color MUTED       = new Color(110, 125, 155);
    private static final Color FIELD_BG    = new Color(18, 24, 42);
    private static final Color FIELD_BOR   = new Color(50, 62, 95);
    private static final Color SUCCESS     = new Color(72, 205, 148);
    private static final Color RADIO_SEL   = new Color(94, 161, 255, 50);

    // ── Fonts ─────────────────────────────────────────────────────────────────
    private static final Font FT = new Font("Segoe UI", Font.BOLD,   22);
    private static final Font FL = new Font("Segoe UI", Font.BOLD,   12);
    private static final Font FI = new Font("Segoe UI", Font.PLAIN,  13);
    private static final Font FB = new Font("Segoe UI", Font.BOLD,   13);
    private static final Font FM = new Font("Consolas",  Font.PLAIN, 12);

    // ── Domain objects ────────────────────────────────────────────────────────
    private final MataKuliah[] matkuls = {
        new Pemlan(), new ASD(), new Matkomlan(), new Probstat()
    };
    private final Map<String, Double> hasilMap = new LinkedHashMap<>();
    private MataKuliah current = matkuls[0];

    // ── Widgets ───────────────────────────────────────────────────────────────
    private JTextField tfTugas, tfKuis, tfUTS, tfUAS, tfHasil;
    private JTextArea  taRekap;
    private JLabel     lblRumus;
    private JRadioButton[] rbMatkul;

    // ══════════════════════════════════════════════════════════════════════════
    public HitungNilaiAkhir() {
        setTitle("✦ Hitung Nilai Akhir Mata Kuliah");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        // Root panel
        GradPanel root = new GradPanel();
        root.setLayout(new GridBagLayout());
        root.setPreferredSize(new Dimension(560, 760));

        // Main card
        RoundPanel card = new RoundPanel(20, CARD);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(490, 710));
        card.setBorder(new EmptyBorder(28, 32, 28, 32));

        card.add(buildHeader());
        card.add(vgap(16));
        card.add(buildRadioBar());
        card.add(vgap(4));
        card.add(buildRumusLabel());
        card.add(vgap(14));
        card.add(buildInputGrid());
        card.add(vgap(18));
        card.add(buildHitungBtn());
        card.add(vgap(18));
        card.add(buildRekapPanel());
        card.add(vgap(14));
        card.add(buildTampilBtn());

        root.add(card);
        add(root);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ══════════════════════════════════════════════════════════════════════════
    // SECTIONS
    // ══════════════════════════════════════════════════════════════════════════

    private JPanel buildHeader() {
        JPanel p = new JPanel(); p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));

        JLabel badge = styledBadge("SISTEM NILAI AKADEMIK");
        badge.setAlignmentX(CENTER_ALIGNMENT);

        JLabel title = new JLabel("Hitung Nilai Akhir");
        title.setFont(FT); title.setForeground(TEXT);
        title.setAlignmentX(CENTER_ALIGNMENT);

        JSeparator sep = new JSeparator();
        sep.setForeground(FIELD_BOR);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));

        p.add(badge); p.add(vgap(8)); p.add(title);
        p.add(vgap(16)); p.add(sep);
        return p;
    }

    private JPanel buildRadioBar() {
        JPanel p = new RoundPanel(12, CARD2);
        p.setLayout(new FlowLayout(FlowLayout.CENTER, 6, 8));
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 52));

        ButtonGroup bg = new ButtonGroup();
        rbMatkul = new JRadioButton[matkuls.length];

        for (int i = 0; i < matkuls.length; i++) {
            final int idx = i;
            JRadioButton rb = new JRadioButton(matkuls[i].getNama());
            rb.setFont(FB); rb.setForeground(MUTED);
            rb.setOpaque(false); rb.setFocusPainted(false);
            rb.setSelected(i == 0);
            rb.addActionListener(e -> {
                current = matkuls[idx];
                clearFields();
                updateRumus();
                updateRadioColors();
            });
            bg.add(rb); p.add(rb);
            rbMatkul[i] = rb;
        }
        updateRadioColors();
        return p;
    }

    private JLabel buildRumusLabel() {
        lblRumus = new JLabel("Rumus: " + current.getRumus());
        lblRumus.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        lblRumus.setForeground(new Color(94, 161, 255, 180));
        lblRumus.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lblRumus;
    }

    private JPanel buildInputGrid() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setOpaque(false);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 230));

        GridBagConstraints gc = new GridBagConstraints();
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.insets = new Insets(6, 4, 6, 4);

        tfTugas = makeField(); tfKuis = makeField();
        tfUTS   = makeField(); tfUAS  = makeField();
        tfHasil = makeField(); tfHasil.setEditable(false);
        tfHasil.setBackground(new Color(18, 28, 48));
        tfHasil.setForeground(SUCCESS);
        tfHasil.setFont(new Font("Segoe UI", Font.BOLD, 14));

        String[][] rows = {
            {"📚  Tugas :", null},
            {"🎯  Kuis :",  null},
            {"📝  UTS :",   null},
            {"📋  UAS :",   null},
            {"🏆  Hasil :", null},
        };
        JTextField[] tfs = {tfTugas, tfKuis, tfUTS, tfUAS, tfHasil};

        for (int i = 0; i < rows.length; i++) {
            gc.gridx = 0; gc.gridy = i; gc.weightx = 0.38;
            JLabel lbl = new JLabel(rows[i][0], SwingConstants.RIGHT);
            lbl.setFont(FL); lbl.setForeground(MUTED);
            p.add(lbl, gc);

            gc.gridx = 1; gc.weightx = 0.62;
            JPanel wrap = fieldWrap(tfs[i]);
            p.add(wrap, gc);
        }
        return p;
    }

    private Component buildHitungBtn() {
        JPanel p = new JPanel(); p.setOpaque(false);
        GradBtn btn = new GradBtn("  ▶  HITUNG NILAI  ");
        btn.setFont(FB);
        btn.setPreferredSize(new Dimension(220, 44));
        btn.addActionListener(e -> hitung());
        p.add(btn);
        return p;
    }

    private JPanel buildRekapPanel() {
        JPanel outer = new RoundPanel(14, CARD2);
        outer.setLayout(new BorderLayout(0, 8));
        outer.setBorder(new EmptyBorder(14, 16, 14, 16));
        outer.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));

        JLabel title = styledBadge("REKAP NILAI SEMUA MATA KULIAH");
        title.setAlignmentX(LEFT_ALIGNMENT);
        outer.add(title, BorderLayout.NORTH);

        taRekap = new JTextArea();
        taRekap.setFont(FM); taRekap.setEditable(false);
        taRekap.setBackground(FIELD_BG); taRekap.setForeground(TEXT);
        taRekap.setLineWrap(true); taRekap.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(taRekap);
        scroll.setBorder(new LineBorder(FIELD_BOR, 1, true));
        scroll.getViewport().setBackground(FIELD_BG);
        scroll.setPreferredSize(new Dimension(0, 130));
        outer.add(scroll, BorderLayout.CENTER);
        return outer;
    }

    private Component buildTampilBtn() {
        JPanel p = new JPanel(); p.setOpaque(false);
        OutlineBtn btn = new OutlineBtn("  📊  Tampilkan Nilai Semua Matkul  ");
        btn.setFont(FB);
        btn.setPreferredSize(new Dimension(310, 42));
        btn.addActionListener(e -> tampilkanSemua());
        p.add(btn);
        return p;
    }

    // ══════════════════════════════════════════════════════════════════════════
    // LOGIC
    // ══════════════════════════════════════════════════════════════════════════
    private void hitung() {
        try {
            double t = Double.parseDouble(tfTugas.getText().trim());
            double k = Double.parseDouble(tfKuis.getText().trim());
            double u = Double.parseDouble(tfUTS.getText().trim());
            double a = Double.parseDouble(tfUAS.getText().trim());

            if (t < 0 || t > 100 || k < 0 || k > 100 ||
                u < 0 || u > 100 || a < 0 || a > 100) {
                warn("Nilai harus antara 0 – 100!"); return;
            }

            current.setNilai(t, k, u, a);
            double hasil = current.hitungNilaiAkhir();
            hasilMap.put(current.getNama(), hasil);

            tfHasil.setText(String.format("%.2f", hasil));
            tfHasil.setForeground(hasil >= 75 ? SUCCESS :
                                  hasil >= 60 ? new Color(255, 210, 80) :
                                               new Color(255, 100, 100));
        } catch (NumberFormatException ex) {
            warn("Pastikan semua kolom terisi dengan angka yang valid!");
        }
    }

    private void tampilkanSemua() {
        if (hasilMap.isEmpty()) {
            warn("Belum ada nilai yang dihitung!\nPilih mata kuliah, isi nilai, lalu klik Hitung.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-14s  %s%n", "Mata Kuliah", "Nilai Akhir"));
        sb.append("─".repeat(30)).append("\n");
        for (Map.Entry<String, Double> e : hasilMap.entrySet()) {
            sb.append(String.format("%-14s: %.2f%n", e.getKey(), e.getValue()));
        }
        // rata-rata
        double avg = hasilMap.values().stream().mapToDouble(d -> d).average().orElse(0);
        sb.append("─".repeat(30)).append("\n");
        sb.append(String.format("%-14s: %.2f%n", "Rata-rata", avg));
        taRekap.setText(sb.toString());
    }

    private void clearFields() {
        tfTugas.setText(""); tfKuis.setText("");
        tfUTS.setText(""); tfUAS.setText(""); tfHasil.setText("");
        tfHasil.setForeground(SUCCESS);
    }

    private void updateRumus() {
        lblRumus.setText("Rumus: " + current.getRumus());
    }

    private void updateRadioColors() {
        for (int i = 0; i < rbMatkul.length; i++) {
            boolean sel = matkuls[i] == current;
            rbMatkul[i].setForeground(sel ? ACCENT : MUTED);
        }
    }

    private void warn(String msg) {
        UIManager.put("OptionPane.background", CARD);
        UIManager.put("Panel.background",      CARD);
        UIManager.put("OptionPane.messageForeground", new Color(255,130,100));
        UIManager.put("Button.background", FIELD_BG);
        UIManager.put("Button.foreground", TEXT);
        JOptionPane.showMessageDialog(this, msg, "⚠  Perhatian",
            JOptionPane.WARNING_MESSAGE);
    }

    // ══════════════════════════════════════════════════════════════════════════
    // HELPERS
    // ══════════════════════════════════════════════════════════════════════════
    private JTextField makeField() {
        JTextField tf = new JTextField();
        tf.setFont(FI); tf.setBackground(FIELD_BG);
        tf.setForeground(TEXT); tf.setCaretColor(ACCENT);
        tf.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
        return tf;
    }

    private JPanel fieldWrap(JTextField tf) {
        JPanel w = new RoundPanel(8, FIELD_BG);
        w.setLayout(new BorderLayout());
        w.setBorder(new CompoundBorder(
            new LineBorder(FIELD_BOR, 1, true),
            new EmptyBorder(0, 0, 0, 0)));
        w.setPreferredSize(new Dimension(0, 36));
        tf.setPreferredSize(new Dimension(0, 34));
        w.add(tf, BorderLayout.CENTER);
        return w;
    }

    private JLabel styledBadge(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.BOLD, 10));
        l.setForeground(ACCENT);
        l.setBorder(new CompoundBorder(
            new LineBorder(new Color(94, 161, 255, 60), 1, true),
            new EmptyBorder(3, 10, 3, 10)));
        return l;
    }

    private Component vgap(int h) {
        return Box.createRigidArea(new Dimension(0, h));
    }

    // ══════════════════════════════════════════════════════════════════════════
    // INNER CLASSES
    // ══════════════════════════════════════════════════════════════════════════
    static class GradPanel extends JPanel {
        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight();
            g2.setPaint(new GradientPaint(0, 0, BG, w, h, new Color(8,12,24)));
            g2.fillRect(0, 0, w, h);
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.10f));
            g2.setColor(ACCENT2); g2.fillOval(-60, -60, 280, 280);
            g2.setColor(ACCENT);  g2.fillOval(w - 200, h - 200, 300, 300);
            g2.dispose();
        }
    }

    static class RoundPanel extends JPanel {
        private final int arc; private final Color bg;
        RoundPanel(int arc, Color bg) { this.arc = arc; this.bg = bg; setOpaque(false); }
        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bg); g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
            g2.setColor(new Color(255,255,255,12)); g2.setStroke(new BasicStroke(1f));
            g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, arc, arc);
            g2.dispose(); super.paintComponent(g);
        }
    }

    static class GradBtn extends JButton {
        private boolean hov = false;
        GradBtn(String t) {
            super(t); setContentAreaFilled(false); setBorderPainted(false);
            setFocusPainted(false); setForeground(Color.WHITE);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) { hov = true;  repaint(); }
                public void mouseExited (MouseEvent e) { hov = false; repaint(); }
            });
        }
        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color c1 = hov ? new Color(120,190,255) : ACCENT;
            Color c2 = hov ? new Color(190,140,255) : ACCENT2;
            g2.setPaint(new GradientPaint(0, 0, c1, getWidth(), 0, c2));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
            g2.dispose(); super.paintComponent(g);
        }
    }

    static class OutlineBtn extends JButton {
        private boolean hov = false;
        OutlineBtn(String t) {
            super(t); setContentAreaFilled(false); setBorderPainted(false);
            setFocusPainted(false); setForeground(ACCENT);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) { hov = true;  repaint(); }
                public void mouseExited (MouseEvent e) { hov = false; repaint(); }
            });
        }
        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (hov) { g2.setColor(new Color(94,161,255,30)); g2.fillRoundRect(0,0,getWidth(),getHeight(),12,12); }
            g2.setColor(new Color(94,161,255,150));
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRoundRect(1, 1, getWidth()-2, getHeight()-2, 12, 12);
            g2.dispose(); super.paintComponent(g);
        }
    }

    // ══════════════════════════════════════════════════════════════════════════
    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) {}
        SwingUtilities.invokeLater(HitungNilaiAkhir::new);
    }
}