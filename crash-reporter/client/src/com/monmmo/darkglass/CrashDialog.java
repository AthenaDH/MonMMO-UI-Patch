package com.monmmo.darkglass;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.net.URL;
import java.util.Properties;
import java.util.concurrent.CountDownLatch;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.WindowConstants;
import javax.swing.border.Border;

/** The "MonMMO crashed - what were you doing?" window, styled like the Dark Glass launcher. */
final class CrashDialog {
    static final class Answer {
        boolean send;
        String sentId; // null when sending failed (kept for a retry)
    }

    static final Color BG_TOP = new Color(0x141b2b);
    static final Color BG_BOTTOM = new Color(0x0a0e17);
    static final Color FIELD = new Color(0x1a2233);
    static final Color EDGE = new Color(0x2c3a55);
    static final Color TEXT = new Color(0xe8eef8);
    static final Color MUTED = new Color(0x8d9ab3);
    static final Color ACCENT = new Color(0x38d6ff);
    static final Color OK = new Color(0x5fe3a1);
    static final Color BAD = new Color(0xff8a7a);

    private final Properties report;
    private final boolean leftover;
    private final Answer answer = new Answer();
    private final CountDownLatch done = new CountDownLatch(1);

    private JFrame frame;
    private JTextArea message;
    private JTextField contact;
    private JCheckBox includeLog;
    private JLabel status;
    private GlassButton sendBtn, skipBtn;
    private boolean finished;

    private CrashDialog(Properties report, boolean leftover) {
        this.report = report;
        this.leftover = leftover;
    }

    /** Shows the window and blocks until the player closes it. */
    static Answer ask(Properties report, boolean leftover) {
        CrashDialog d = new CrashDialog(report, leftover);
        try {
            SwingUtilities.invokeAndWait(d::build);
            d.done.await();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        return d.answer;
    }

    private static Font font(int style, float size) {
        Font f = new Font("Segoe UI", style, 12);
        if (!"Segoe UI".equals(f.getFamily())) f = new Font(Font.SANS_SERIF, style, 12);
        return f.deriveFont(size);
    }

    private void build() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        frame = new JFrame(leftover ? "MonMMO - problem report" : "MonMMO crashed");
        frame.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (sendBtn.isEnabled() || finished) close(false);
            }
        });
        try {
            URL icon = CrashDialog.class.getClassLoader().getResource("monmmo/icon/monmmo-64.png");
            if (icon != null) {
                Image img = ImageIO.read(icon);
                frame.setIconImage(img);
            }
        } catch (IOException ignored) {
        }

        JPanel root = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(0, 0, BG_TOP, 0, getHeight(), BG_BOTTOM));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setPaint(new GradientPaint(0, 0, ACCENT, getWidth(), 0, new Color(0x7a5cff)));
                g2.fillRect(0, 0, getWidth(), 3);
            }
        };
        root.setBorder(BorderFactory.createEmptyBorder(22, 26, 20, 26));
        frame.setContentPane(root);

        JPanel body = new JPanel();
        body.setOpaque(false);
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        root.add(body, BorderLayout.CENTER);

        JLabel title = label(leftover ? "MonMMO closed unexpectedly last time" : "MonMMO crashed", font(Font.BOLD, 21f), TEXT);
        body.add(title);
        body.add(Box.createVerticalStrut(6));
        body.add(wrapLabel("Sorry about that. Tell us what you were doing right before it happened and send the report. "
            + "The Dark Glass team gets your message together with the game log, so the bug can be found and fixed.", MUTED));
        body.add(Box.createVerticalStrut(16));

        body.add(label("What were you doing?", font(Font.BOLD, 13f), TEXT));
        body.add(Box.createVerticalStrut(6));
        message = new JTextArea(6, 44);
        message.setLineWrap(true);
        message.setWrapStyleWord(true);
        styleField(message);
        Hint.attach(message, "For example: I was fishing with a Good Rod on Route 32 and it crashed when something bit.");
        JScrollPane ms = new JScrollPane(message);
        ms.setBorder(fieldBorder());
        ms.getViewport().setBackground(FIELD);
        ms.setAlignmentX(0f);
        body.add(ms);
        body.add(Box.createVerticalStrut(12));

        body.add(label("Your in-game name or Discord (optional, so we can ask you about it)", font(Font.BOLD, 13f), TEXT));
        body.add(Box.createVerticalStrut(6));
        contact = new JTextField();
        styleField(contact);
        contact.setBorder(BorderFactory.createCompoundBorder(fieldBorder(), BorderFactory.createEmptyBorder(6, 8, 6, 8)));
        contact.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        contact.setAlignmentX(0f);
        body.add(contact);
        body.add(Box.createVerticalStrut(12));

        JPanel logRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        logRow.setOpaque(false);
        logRow.setAlignmentX(0f);
        includeLog = new JCheckBox("Include the game log (recommended)", true);
        includeLog.setOpaque(false);
        includeLog.setForeground(TEXT);
        includeLog.setFont(font(Font.PLAIN, 13f));
        includeLog.setFocusPainted(false);
        logRow.add(includeLog);
        logRow.add(Box.createHorizontalStrut(14));
        JButton preview = new JButton("See what gets sent");
        preview.setBorderPainted(false);
        preview.setContentAreaFilled(false);
        preview.setFocusPainted(false);
        preview.setForeground(ACCENT);
        preview.setFont(font(Font.PLAIN, 13f));
        preview.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        preview.setMargin(new Insets(0, 0, 0, 0));
        preview.addActionListener(e -> showPreview());
        logRow.add(preview);
        logRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        body.add(logRow);
        body.add(Box.createVerticalStrut(8));

        String first = firstLine(report.getProperty("error", ""));
        if (!first.isEmpty()) {
            JLabel err = label("Error: " + clip(first, 90), font(Font.PLAIN, 12f), MUTED);
            err.setToolTipText(first);
            body.add(err);
        }
        body.add(Box.createVerticalStrut(4));
        body.add(wrapLabel("Passwords and your Windows user name are removed before sending.", MUTED));

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        bottom.setBorder(BorderFactory.createEmptyBorder(16, 0, 0, 0));
        status = label(" ", font(Font.PLAIN, 13f), MUTED);
        bottom.add(status, BorderLayout.CENTER);
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttons.setOpaque(false);
        skipBtn = new GlassButton("Don't send", false);
        sendBtn = new GlassButton("Send report", true);
        skipBtn.addActionListener(e -> close(false));
        sendBtn.addActionListener(e -> {
            if (finished) close(true);
            else send();
        });
        buttons.add(skipBtn);
        buttons.add(sendBtn);
        bottom.add(buttons, BorderLayout.EAST);
        root.add(bottom, BorderLayout.SOUTH);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setAlwaysOnTop(true);
        frame.setVisible(true);
        frame.toFront();
        message.requestFocusInWindow();
        String shot = System.getProperty("darkglass.crash.shot");
        if (shot != null) shotAndClose(shot); // build check: render the window to a PNG
    }

    private void shotAndClose(String png) {
        javax.swing.Timer t = new javax.swing.Timer(700, e -> {
            java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(frame.getContentPane().getWidth(),
                frame.getContentPane().getHeight(), java.awt.image.BufferedImage.TYPE_INT_RGB);
            frame.getContentPane().paint(img.getGraphics());
            try {
                ImageIO.write(img, "png", new java.io.File(png));
            } catch (IOException ex) {
                ex.printStackTrace();
            }
            if (Boolean.getBoolean("darkglass.crash.shotsend")) {
                message.setText("I was fishing on Route 32 with the Good Rod and the game froze, then closed.");
                contact.setText("Tester#0001");
                System.clearProperty("darkglass.crash.shot");
                System.clearProperty("darkglass.crash.shotsend");
                send();
                new javax.swing.Timer(2500, e2 -> { shotAndClose(png.replace(".png", "-sent.png")); }) {{ setRepeats(false); }}.start();
                return;
            }
            close(false);
        });
        t.setRepeats(false);
        t.start();
    }

    private void send() {
        report.setProperty("message", message.getText().trim());
        report.setProperty("contact", contact.getText().trim());
        report.setProperty("include_log", Boolean.toString(includeLog.isSelected()));
        answer.send = true;
        sendBtn.setEnabled(false);
        skipBtn.setEnabled(false);
        message.setEditable(false);
        contact.setEditable(false);
        includeLog.setEnabled(false);
        status.setForeground(MUTED);
        status.setText("Sending to darkglass.nl...");
        Thread t = new Thread(() -> {
            String id = null;
            String error = null;
            try {
                id = CrashReporter.send(report);
            } catch (IOException e) {
                error = e.getMessage() == null ? e.getClass().getSimpleName() : e.getMessage();
            }
            String fid = id, ferr = error;
            SwingUtilities.invokeLater(() -> sent(fid, ferr));
        }, "DarkGlass-CrashSend");
        t.setDaemon(true);
        t.start();
    }

    private void sent(String id, String error) {
        finished = true;
        if (id != null) {
            answer.sentId = id;
            status.setForeground(OK);
            status.setText("Sent, thank you! Report ID: " + id);
        } else {
            report.setProperty("state", "retry");
            status.setForeground(BAD);
            status.setText("<html>Could not reach darkglass.nl (" + escape(clip(error, 60)) + ").<br>It will be sent automatically next time you start the game.</html>");
        }
        sendBtn.setText("Close");
        sendBtn.setEnabled(true);
        skipBtn.setVisible(false);
        frame.setSize(frame.getWidth(), Math.max(frame.getHeight(), frame.getPreferredSize().height));
        frame.validate();
    }

    private void close(boolean keep) {
        if (!finished) answer.send = false;
        frame.dispose();
        done.countDown();
    }

    private void showPreview() {
        report.setProperty("message", message.getText().trim());
        report.setProperty("contact", contact.getText().trim());
        String log = includeLog.isSelected() ? report.getProperty("log", "") : "(not included)";
        StringBuilder b = new StringBuilder();
        for (String k : new String[] {"kind", "when", "patch", "game", "os", "java", "memory", "uptime", "thread", "contact", "message"}) {
            String v = report.getProperty(k);
            if (v != null && !v.isEmpty()) b.append(k).append(": ").append(v).append('\n');
        }
        b.append("\n--- error ---\n").append(report.getProperty("error", "")).append("\n--- game log ---\n").append(log);
        JDialog d = new JDialog(frame, "What gets sent to darkglass.nl", true);
        JTextArea a = new JTextArea(b.toString(), 30, 100);
        a.setEditable(false);
        a.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        a.setBackground(FIELD);
        a.setForeground(TEXT);
        a.setCaretPosition(0);
        JScrollPane s = new JScrollPane(a);
        s.setBorder(BorderFactory.createEmptyBorder());
        d.setContentPane(s);
        d.pack();
        d.setLocationRelativeTo(frame);
        d.setVisible(true);
    }

    // ------------------------------------------------------------------ look

    private static JLabel label(String text, Font f, Color c) {
        JLabel l = new JLabel(text);
        l.setFont(f);
        l.setForeground(c);
        l.setAlignmentX(0f);
        return l;
    }

    private static JComponent wrapLabel(String text, Color c) {
        JLabel l = label("<html><div style='width:540px'>" + escape(text) + "</div></html>", font(Font.PLAIN, 13f), c);
        return l;
    }

    private static void styleField(JComponent c) {
        c.setBackground(FIELD);
        c.setForeground(TEXT);
        c.setFont(font(Font.PLAIN, 14f));
        if (c instanceof javax.swing.text.JTextComponent) {
            ((javax.swing.text.JTextComponent) c).setCaretColor(ACCENT);
            ((javax.swing.text.JTextComponent) c).setSelectionColor(new Color(0x2a5d7a));
            ((javax.swing.text.JTextComponent) c).setSelectedTextColor(TEXT);
        }
        if (c instanceof JTextArea) c.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
    }

    private static Border fieldBorder() {
        return BorderFactory.createLineBorder(EDGE, 1, true);
    }

    /** The first line that says something (hs_err files start with a block of bare "#" lines). */
    static String firstLine(String s) {
        for (String line : s.split("\n")) {
            String t = line.replaceFirst("^#+", "").trim();
            if (t.chars().anyMatch(Character::isLetter)) return t;
        }
        return "";
    }

    static String clip(String s, int n) {
        return s == null ? "" : s.length() <= n ? s : s.substring(0, n - 1) + "…";
    }

    static String escape(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    /** Grey example text inside an empty text area. */
    static final class Hint {
        static void attach(JTextArea area, String hint) {
            area.putClientProperty("dg.hint", hint);
            area.setUI(new javax.swing.plaf.basic.BasicTextAreaUI() {
                @Override
                protected void paintSafely(Graphics g) {
                    super.paintSafely(g);
                    if (area.getText().isEmpty()) {
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                        g2.setColor(new Color(0x5d6a82));
                        g2.setFont(area.getFont());
                        Insets in = area.getInsets();
                        int y = in.top + g2.getFontMetrics().getAscent();
                        int w = area.getWidth() - in.left - in.right;
                        StringBuilder line = new StringBuilder();
                        for (String word : hint.split(" ")) {
                            String tryLine = line.length() == 0 ? word : line + " " + word;
                            if (g2.getFontMetrics().stringWidth(tryLine) > w && line.length() > 0) {
                                g2.drawString(line.toString(), in.left, y);
                                y += g2.getFontMetrics().getHeight();
                                line = new StringBuilder(word);
                            } else {
                                line = new StringBuilder(tryLine);
                            }
                        }
                        g2.drawString(line.toString(), in.left, y);
                        g2.dispose();
                    }
                }
            });
            styleField(area);
        }
    }

    /** Rounded glass button; the primary one glows cyan like the launcher's Play button. */
    static final class GlassButton extends JButton {
        private final boolean primary;

        GlassButton(String text, boolean primary) {
            super(text);
            this.primary = primary;
            setFont(font(Font.BOLD, 14f));
            setForeground(primary ? new Color(0x06121c) : TEXT);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setOpaque(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setPreferredSize(new Dimension(primary ? 150 : 120, 38));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight();
            boolean hot = getModel().isRollover() && isEnabled();
            if (primary) {
                Color a = isEnabled() ? ACCENT : new Color(0x2c5566);
                Color b = isEnabled() ? new Color(0x1fa8e0) : new Color(0x234552);
                if (hot) a = a.brighter();
                g2.setPaint(new GradientPaint(0, 0, a, 0, h, b));
                g2.fillRoundRect(0, 0, w - 1, h - 1, 12, 12);
            } else {
                g2.setColor(hot ? new Color(0x243049) : new Color(0x1a2233));
                g2.fillRoundRect(0, 0, w - 1, h - 1, 12, 12);
                g2.setColor(EDGE);
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0, 0, w - 1, h - 1, 12, 12);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }

}
