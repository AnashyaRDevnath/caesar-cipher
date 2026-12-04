/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cipher;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 *
 * @author Anash
 *
 * Separate guide window (page) explaining what a Caesar Cipher does and how to
 * use each feature in CipherStudioFrame
 */
public class HowToUseDialog extends JDialog {

    private static final Color BG_OBSIDIAN = new Color(13, 17, 25);
    private static final Color CARD_SURFACE = new Color(22, 28, 40);
    private static final Color BORDER_MUTED = new Color(45, 58, 82);
    private static final Color TEXT_PRIMARY = new Color(238, 244, 255);
    private static final Color TEXT_MUTED = new Color(148, 163, 184);
    private static final Color CYAN_ACCENT = new Color(0, 212, 255);
    private static final Color NEON_GREEN = new Color(34, 211, 153);

    public HowToUseDialog(JFrame owner) {
        // false makes it non-modal so you can keep the guide open while testing the cipher
        super(owner, "How to Use // Caesar Cipher Studio", false);
        setSize(640, 520);
        setMinimumSize(new Dimension(520, 420));
        setLocationRelativeTo(owner);

        JPanel root = new JPanel(new BorderLayout(14, 14));
        root.setBackground(BG_OBSIDIAN);
        root.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        root.add(buildHeader(), BorderLayout.NORTH);
        root.add(buildGuideBody(), BorderLayout.CENTER);
        root.add(buildFooter(), BorderLayout.SOUTH);

        setContentPane(root);
    }

    /**
     * Header banner for the guide dialog.
     */
    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout(0, 4));
        header.setOpaque(false);

        JLabel title = new JLabel("WHAT IT DOES & HOW TO USE IT");
        title.setForeground(CYAN_ACCENT);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));

        JLabel subtitle = new JLabel("Quick walkthrough of Caesar cipher mechanics and studio controls");
        subtitle.setForeground(TEXT_MUTED);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));

        header.add(title, BorderLayout.NORTH);
        header.add(subtitle, BorderLayout.SOUTH);
        return header;
    }

    /**
     * Scrollable guide text wrapped inside a styled card.
     */
    private JPanel buildGuideBody() {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(CARD_SURFACE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_MUTED, 1),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));

        // Read-only text area with soft word wrapping
        JTextArea guideArea = new JTextArea();
        guideArea.setEditable(false);
        guideArea.setLineWrap(true);
        guideArea.setWrapStyleWord(true);
        guideArea.setBackground(new Color(10, 13, 20));
        guideArea.setForeground(TEXT_PRIMARY);
        guideArea.setFont(new Font("SansSerif", Font.PLAIN, 13));
        guideArea.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        // Guide sections covering cipher overview, shift key purpose, and decryption
        guideArea.setText(
                "1. WHAT THIS APP DOES\n"
                + "A Caesar cipher is a classic substitution cipher that shifts letters forward or\n"
                + "backward through the 26-letter alphabet while wrapping around past Z or A.\n"
                + "Uppercase/lowercase casing is kept, and spaces, digits, and punctuation stay unchanged.\n\n"
                + "2. PURPOSE OF THE SHIFT KEY (0–25)\n"
                + "The shift key is the secret/shared number of alphabet steps used to scramble and\n"
                + "unscramble text. For example, shift 3 moves 'A' -> 'D' and wraps 'Z' -> 'C'.\n"
                + "Shift 0 leaves letters unchanged, and shifting by 26 wraps all the way back to the\n"
                + "start, which is why keys 0–25 cover every unique Caesar shift.\n"
                + "Both sides must use the matching key to decrypt a message cleanly.\n\n"
                + "3. HOW TO ENCRYPT\n"
                + "• Type or paste your plain message into INPUT MESSAGE.\n"
                + "• Choose a Shift Key (0–25) using the slider or number box.\n"
                + "• Click Encrypt to shift letters forward and display the cipher text.\n\n"
                + "4. HOW TO DECRYPT\n"
                + "• If you KNOW the shift key: Paste the encrypted text into INPUT MESSAGE,\n"
                + "  set the Shift Key to that exact number, and click Decrypt (this shifts\n"
                + "  letters backward by that key to restore the original text).\n"
                + "• If you DO NOT know the shift key: Paste the encrypted text into INPUT MESSAGE\n"
                + "  and click Brute Force (1–25). The output box lists all 25 possible shifts\n"
                + "  (Shift 01 to Shift 25) so you can scan for readable words.\n\n"
                + "5. TRY THIS SAMPLE\n"
                + "Paste 'Wms fytc y jckmlybc kmsrf!' into INPUT MESSAGE and click 'Brute Force (1–25)'\n"
                + "to find the readable message and see which shift key unlocks it."
        );
        guideArea.setCaretPosition(0); // Ensure scrolling starts at the top

        JScrollPane scrollPane = new JScrollPane(guideArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_MUTED, 1));
        card.add(scrollPane, BorderLayout.CENTER);
        return card;
    }

    /**
     * Footer with a close button to return to the cipher window.
     */
    private JPanel buildFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        footer.setOpaque(false);

        JButton closeBtn = new JButton("Got It") {
            {
                setContentAreaFilled(false);
                setFocusPainted(false);
                setBorderPainted(false);
                setOpaque(false);
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                setForeground(new Color(13, 17, 25));
                setFont(new Font("SansSerif", Font.BOLD, 12));
                setBorder(BorderFactory.createEmptyBorder(9, 18, 9, 18));
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(NEON_GREEN);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };

        closeBtn.addActionListener(e -> dispose());
        footer.add(closeBtn);
        return footer;
    }
}
