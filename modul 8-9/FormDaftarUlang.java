import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

public class FormDaftarUlang extends JFrame {

    // ── Color Palette ──────────────────────────────────────────────────────────
    private static final Color BG_DARK      = new Color(13, 17, 30);
    private static final Color CARD_BG      = new Color(22, 28, 45);
    private static final Color ACCENT       = new Color(99, 179, 237);
    private static final Color ACCENT2      = new Color(154, 117, 234);
    private static final Color TEXT_MAIN    = new Color(226, 232, 240);
    private static final Color TEXT_MUTED   = new Color(113, 128, 150);
    private static final Color FIELD_BG     = new Color(30, 38, 58);
    private static final Color FIELD_BORDER = new Color(55, 65, 90);
    private static final Color SUCCESS      = new Color(72, 199, 142);

    // ── Fonts ──────────────────────────────────────────────────────────────────
    private static final Font FONT_TITLE  = new Font("Segoe UI", Font.BOLD, 24);
    private static final Font FONT_SUB    = new Font("Segoe UI", Font.PLAIN, 12);
    private static final Font FONT_LABEL  = new Font("Segoe UI", Font.BOLD, 12);
    private static final Font FONT_INPUT  = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FONT_BTN    = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font FONT_BADGE  = new Font("Segoe UI", Font.BOLD, 10);

    // ── Form Fields ────────────────────────────────────────────────────────────
    private JTextField tfNama, tfTanggal, tfNoPendaftaran, tfTelp, tfEmail;
    private JTextArea  taAlamat;

    public FormDaftarUlang() {
        setTitle("✦ Portal Daftar Ulang Mahasiswa Baru");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel root = new GradientPanel();
        root.setLayout(new GridBagLayout());
        root.setPreferredSize(new Dimension(560, 680));

        // ── Card ──────────────────────────────────────────────────────────────
        JPanel card = new RoundedPanel(24, CARD_BG);
        card.setLayout(new BorderLayout(0, 0));
        card.setPreferredSize(new Dimension(480, 610));
        card.setBorder(new EmptyBorder(36, 40, 36, 40));

        // ── Header ────────────────────────────────────────────────────────────
        card.add(buildHeader(), BorderLayout.NORTH);

        // ── Fields ────────────────────────────────────────────────────────────
        card.add(buildFields(), BorderLayout.CENTER);

        // ── Button ────────────────────────────────────────────────────────────
        card.add(buildFooter(), BorderLayout.SOUTH);

        root.add(card);
        add(root);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ══════════════════════════════════════════════════════════════════════════
    // HEADER
    // ══════════════════════════════════════════════════════════════════════════
    private JPanel buildHeader() {
        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));

        // Badge
        JLabel badge = new JLabel("PENERIMAAN MAHASISWA BARU 2025/2026");
        badge.setFont(FONT_BADGE);
        badge.setForeground(ACCENT);
        badge.setAlignmentX(Component.CENTER_ALIGNMENT);
        badge.setBorder(new CompoundBorder(
            new LineBorder(new Color(99, 179, 237, 60), 1, true),
            new EmptyBorder(4, 12, 4, 12)));

        // Title
        JLabel title = new JLabel("Formulir Daftar Ulang");
        title.setFont(FONT_TITLE);
        title.setForeground(TEXT_MAIN);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Subtitle
        JLabel sub = new JLabel("Lengkapi semua data di bawah ini dengan benar");
        sub.setFont(FONT_SUB);
        sub.setForeground(TEXT_MUTED);
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Divider with gradient illusion
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(55, 65, 90));
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));

        p.add(badge);
        p.add(Box.createVerticalStrut(10));
        p.add(title);
        p.add(Box.createVerticalStrut(4));
        p.add(sub);
        p.add(Box.createVerticalStrut(20));
        p.add(sep);
        p.add(Box.createVerticalStrut(24));

        return p;
    }

    // ══════════════════════════════════════════════════════════════════════════
    // FIELDS
    // ══════════════════════════════════════════════════════════════════════════
    private JPanel buildFields() {
        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));

        // Row definitions: label, icon, type (text/area)
        tfNama          = createTextField();
        tfTanggal       = createTextField();
        tfTanggal.setToolTipText("Contoh: 17 Agustus 2001");
        tfNoPendaftaran = createTextField();
        tfTelp          = createTextField();
        tfEmail         = createTextField();
        taAlamat        = createTextArea();

        p.add(fieldRow("Nama Lengkap",       "👤", tfNama));
        p.add(Box.createVerticalStrut(14));
        p.add(fieldRow("Tanggal Lahir",      "📅", tfTanggal));
        p.add(Box.createVerticalStrut(14));
        p.add(fieldRow("Nomor Pendaftaran",  "🎫", tfNoPendaftaran));
        p.add(Box.createVerticalStrut(14));
        p.add(fieldRow("No. Telepon",        "📞", tfTelp));
        p.add(Box.createVerticalStrut(14));
        p.add(fieldRowArea("Alamat",         "📍", taAlamat));
        p.add(Box.createVerticalStrut(14));
        p.add(fieldRow("E-mail",             "✉", tfEmail));
        p.add(Box.createVerticalStrut(4));

        return p;
    }

    private JPanel fieldRow(String label, String icon, JTextField tf) {
        JPanel outer = new JPanel(new BorderLayout(0, 6));
        outer.setOpaque(false);
        outer.setMaximumSize(new Dimension(Integer.MAX_VALUE, 72));

        JLabel lbl = makeLabel(label, icon);
        outer.add(lbl, BorderLayout.NORTH);

        JPanel inputWrap = new RoundedPanel(10, FIELD_BG);
        inputWrap.setLayout(new BorderLayout());
        inputWrap.setBorder(new CompoundBorder(
            new LineBorder(FIELD_BORDER, 1, true),
            new EmptyBorder(0, 14, 0, 14)));
        inputWrap.setPreferredSize(new Dimension(0, 40));
        tf.setPreferredSize(new Dimension(0, 38));
        inputWrap.add(tf, BorderLayout.CENTER);

        outer.add(inputWrap, BorderLayout.CENTER);
        return outer;
    }

    private JPanel fieldRowArea(String label, String icon, JTextArea ta) {
        JPanel outer = new JPanel(new BorderLayout(0, 6));
        outer.setOpaque(false);
        outer.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        outer.add(makeLabel(label, icon), BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(ta);
        scroll.setBorder(new CompoundBorder(
            new LineBorder(FIELD_BORDER, 1, true),
            new EmptyBorder(6, 14, 6, 14)));
        scroll.setBackground(FIELD_BG);
        scroll.getViewport().setBackground(FIELD_BG);
        scroll.setPreferredSize(new Dimension(0, 68));
        scroll.setOpaque(false);

        outer.add(scroll, BorderLayout.CENTER);
        return outer;
    }

    private JLabel makeLabel(String text, String icon) {
        JLabel lbl = new JLabel(icon + "  " + text);
        lbl.setFont(FONT_LABEL);
        lbl.setForeground(TEXT_MUTED);
        return lbl;
    }

    // ══════════════════════════════════════════════════════════════════════════
    // FOOTER / BUTTON
    // ══════════════════════════════════════════════════════════════════════════
    private JPanel buildFooter() {
        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));

        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(55, 65, 90));
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        p.add(Box.createVerticalStrut(20));
        p.add(sep);
        p.add(Box.createVerticalStrut(20));

        GradientButton btn = new GradientButton("  SUBMIT PENDAFTARAN  →");
        btn.setFont(FONT_BTN);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        btn.addActionListener(e -> onSubmit());
        p.add(btn);

        JLabel note = new JLabel("Data yang dikirim akan diverifikasi oleh panitia");
        note.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        note.setForeground(new Color(90, 100, 120));
        note.setAlignmentX(Component.CENTER_ALIGNMENT);
        p.add(Box.createVerticalStrut(8));
        p.add(note);

        return p;
    }

    // ══════════════════════════════════════════════════════════════════════════
    // LOGIC
    // ══════════════════════════════════════════════════════════════════════════
    private void onSubmit() {
        String nama   = tfNama.getText().trim();
        String tgl    = tfTanggal.getText().trim();
        String noPend = tfNoPendaftaran.getText().trim();
        String telp   = tfTelp.getText().trim();
        String alamat = taAlamat.getText().trim();
        String email  = tfEmail.getText().trim();

        // Validation
        StringBuilder missing = new StringBuilder();
        if (nama.isEmpty())   missing.append("• Nama Lengkap\n");
        if (tgl.isEmpty())    missing.append("• Tanggal Lahir\n");
        if (noPend.isEmpty()) missing.append("• Nomor Pendaftaran\n");
        if (telp.isEmpty())   missing.append("• No. Telepon\n");
        if (alamat.isEmpty()) missing.append("• Alamat\n");
        if (email.isEmpty())  missing.append("• E-mail\n");

        if (missing.length() > 0) {
            showWarning("⚠  Kolom Belum Terisi",
                "Harap lengkapi kolom berikut:\n\n" + missing.toString());
            return;
        }

        // Confirmation dialog
        int choice = showConfirmDialog();
        if (choice == JOptionPane.OK_OPTION) {
            showResult(nama, tgl, noPend, telp, alamat, email);
        }
        // cancel → stays on form
    }

    private int showConfirmDialog() {
        JPanel msg = new JPanel();
        msg.setBackground(CARD_BG);
        msg.setLayout(new BoxLayout(msg, BoxLayout.Y_AXIS));
        msg.setBorder(new EmptyBorder(8, 8, 8, 8));

        JLabel icon = new JLabel("🔍", SwingConstants.CENTER);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 36));
        icon.setAlignmentX(CENTER_ALIGNMENT);

        JLabel title = new JLabel("Konfirmasi Data");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(TEXT_MAIN);
        title.setAlignmentX(CENTER_ALIGNMENT);

        JLabel body = new JLabel("<html><center>Apakah Anda yakin data yang Anda isi<br>sudah benar?</center></html>");
        body.setFont(FONT_SUB);
        body.setForeground(TEXT_MUTED);
        body.setAlignmentX(CENTER_ALIGNMENT);

        msg.add(icon);
        msg.add(Box.createVerticalStrut(8));
        msg.add(title);
        msg.add(Box.createVerticalStrut(6));
        msg.add(body);

        UIManager.put("OptionPane.background", CARD_BG);
        UIManager.put("Panel.background", CARD_BG);
        UIManager.put("OptionPane.messageForeground", TEXT_MAIN);
        UIManager.put("Button.background", FIELD_BG);
        UIManager.put("Button.foreground", TEXT_MAIN);
        UIManager.put("Button.font", FONT_BTN);

        return JOptionPane.showConfirmDialog(
            this, msg,
            "Konfirmasi Pengiriman",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE);
    }

    private void showWarning(String title, String message) {
        UIManager.put("OptionPane.background", CARD_BG);
        UIManager.put("Panel.background", CARD_BG);
        UIManager.put("OptionPane.messageForeground", new Color(255, 130, 100));
        UIManager.put("Button.background", FIELD_BG);
        UIManager.put("Button.foreground", TEXT_MAIN);
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.WARNING_MESSAGE);
    }

    // ══════════════════════════════════════════════════════════════════════════
    // RESULT WINDOW
    // ══════════════════════════════════════════════════════════════════════════
    private void showResult(String nama, String tgl, String noPend,
                             String telp, String alamat, String email) {
        JFrame result = new JFrame("✦ Data Mahasiswa Terdaftar");
        result.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new GradientPanel();
        root.setLayout(new GridBagLayout());
        root.setPreferredSize(new Dimension(480, 520));

        JPanel card = new RoundedPanel(24, CARD_BG);
        card.setLayout(new BorderLayout());
        card.setPreferredSize(new Dimension(400, 450));
        card.setBorder(new EmptyBorder(32, 36, 32, 36));

        // Header
        JPanel hdr = new JPanel();
        hdr.setOpaque(false);
        hdr.setLayout(new BoxLayout(hdr, BoxLayout.Y_AXIS));

        JLabel checkIcon = new JLabel("✅", SwingConstants.CENTER);
        checkIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
        checkIcon.setAlignmentX(CENTER_ALIGNMENT);

        JLabel hTitle = new JLabel("Pendaftaran Berhasil!");
        hTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        hTitle.setForeground(SUCCESS);
        hTitle.setAlignmentX(CENTER_ALIGNMENT);

        JLabel hSub = new JLabel("Berikut adalah data yang Anda daftarkan");
        hSub.setFont(FONT_SUB);
        hSub.setForeground(TEXT_MUTED);
        hSub.setAlignmentX(CENTER_ALIGNMENT);

        JSeparator sep = new JSeparator();
        sep.setForeground(FIELD_BORDER);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));

        hdr.add(checkIcon);
        hdr.add(Box.createVerticalStrut(8));
        hdr.add(hTitle);
        hdr.add(Box.createVerticalStrut(4));
        hdr.add(hSub);
        hdr.add(Box.createVerticalStrut(20));
        hdr.add(sep);
        hdr.add(Box.createVerticalStrut(20));
        card.add(hdr, BorderLayout.NORTH);

        // Data panel
        JPanel data = new JPanel(new GridBagLayout());
        data.setOpaque(false);
        GridBagConstraints gc = new GridBagConstraints();
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.insets = new Insets(5, 0, 5, 0);

        String[][] rows = {
            {"👤  Nama",             nama},
            {"📅  Tanggal Lahir",    tgl},
            {"🎫  No. Pendaftaran",  noPend},
            {"📞  No. Telepon",      telp},
            {"📍  Alamat",           alamat},
            {"✉   E-mail",           email},
        };

        for (int i = 0; i < rows.length; i++) {
            gc.gridx = 0; gc.gridy = i; gc.weightx = 0.4;
            JLabel key = new JLabel(rows[i][0]);
            key.setFont(FONT_LABEL);
            key.setForeground(TEXT_MUTED);
            data.add(key, gc);

            gc.gridx = 1; gc.weightx = 0.6;
            JLabel val = new JLabel(rows[i][1]);
            val.setFont(FONT_INPUT);
            val.setForeground(TEXT_MAIN);
            data.add(val, gc);
        }
        card.add(data, BorderLayout.CENTER);

        // Close button
        JPanel foot = new JPanel();
        foot.setOpaque(false);
        foot.setLayout(new BoxLayout(foot, BoxLayout.Y_AXIS));

        JSeparator sep2 = new JSeparator();
        sep2.setForeground(FIELD_BORDER);
        sep2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        foot.add(Box.createVerticalStrut(20));
        foot.add(sep2);
        foot.add(Box.createVerticalStrut(16));

        GradientButton closeBtn = new GradientButton("  Tutup  ");
        closeBtn.setFont(FONT_BTN);
        closeBtn.setAlignmentX(CENTER_ALIGNMENT);
        closeBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        closeBtn.addActionListener(e -> result.dispose());
        foot.add(closeBtn);
        card.add(foot, BorderLayout.SOUTH);

        root.add(card);
        result.add(root);
        result.pack();
        result.setLocationRelativeTo(this);
        result.setVisible(true);
    }

    // ══════════════════════════════════════════════════════════════════════════
    // HELPER FACTORIES
    // ══════════════════════════════════════════════════════════════════════════
    private JTextField createTextField() {
        JTextField tf = new JTextField();
        tf.setFont(FONT_INPUT);
        tf.setBackground(FIELD_BG);
        tf.setForeground(TEXT_MAIN);
        tf.setCaretColor(ACCENT);
        tf.setBorder(BorderFactory.createEmptyBorder());
        tf.setOpaque(true);
        return tf;
    }

    private JTextArea createTextArea() {
        JTextArea ta = new JTextArea(3, 20);
        ta.setFont(FONT_INPUT);
        ta.setBackground(FIELD_BG);
        ta.setForeground(TEXT_MAIN);
        ta.setCaretColor(ACCENT);
        ta.setLineWrap(true);
        ta.setWrapStyleWord(true);
        ta.setBorder(BorderFactory.createEmptyBorder());
        ta.setOpaque(true);
        return ta;
    }

    // ══════════════════════════════════════════════════════════════════════════
    // INNER CLASSES — custom painting
    // ══════════════════════════════════════════════════════════════════════════

    /** Full-window gradient background */
    static class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight();
            GradientPaint gp = new GradientPaint(0, 0, BG_DARK, w, h, new Color(10, 14, 28));
            g2.setPaint(gp);
            g2.fillRect(0, 0, w, h);
            // decorative blobs
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.12f));
            g2.setColor(ACCENT2);
            g2.fillOval(-40, -40, 260, 260);
            g2.setColor(ACCENT);
            g2.fillOval(w - 180, h - 180, 280, 280);
            g2.dispose();
        }
    }

    /** Rounded-corner card */
    static class RoundedPanel extends JPanel {
        private final int arc;
        private final Color bg;
        RoundedPanel(int arc, Color bg) {
            this.arc = arc; this.bg = bg;
            setOpaque(false);
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bg);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
            // subtle border
            g2.setColor(new Color(255, 255, 255, 14));
            g2.setStroke(new BasicStroke(1.2f));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, arc, arc);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /** Gradient submit button */
    static class GradientButton extends JButton {
        private boolean hover = false;
        GradientButton(String text) {
            super(text);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setForeground(Color.WHITE);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) { hover = true;  repaint(); }
                public void mouseExited (MouseEvent e) { hover = false; repaint(); }
            });
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color c1 = hover ? new Color(120, 190, 255) : ACCENT;
            Color c2 = hover ? new Color(180, 140, 255) : ACCENT2;
            GradientPaint gp = new GradientPaint(0, 0, c1, getWidth(), 0, c2);
            g2.setPaint(gp);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // ══════════════════════════════════════════════════════════════════════════
    // MAIN
    // ══════════════════════════════════════════════════════════════════════════
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(FormDaftarUlang::new);
    }
}