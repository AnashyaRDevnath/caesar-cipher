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
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 *
 * @author Anash
 *
 * Swing desktop window for encrypting, decrypting and brute-forcing Caesar
 * ciphers.
 */
public class CipherStudioFrame extends JFrame {
    // High-contrast dark palette with cyan, neon green, and magenta accents

    private static final Color BG_OBSIDIAN = new Color(13, 17, 25);
    private static final Color CARD_SURFACE = new Color(22, 28, 40);
    private static final Color INPUT_SURFACE = new Color(10, 13, 20);
    private static final Color BORDER_MUTED = new Color(45, 58, 82);
    private static final Color TEXT_PRIMARY = new Color(238, 244, 255);
    private static final Color TEXT_MUTED = new Color(148, 163, 184);

    private static final Color CYAN_ACCENT = new Color(0, 212, 255);
    private static final Color NEON_GREEN = new Color(34, 211, 153);
    private static final Color MAGENTA_ACCENT = new Color(217, 70, 239);
    private static final Color SLATE_BTN = new Color(51, 65, 85);

    private final JTextArea inputArea = new JTextArea(6, 42);
    private final JTextArea outputArea = new JTextArea(8, 42);
    private final JSpinner shiftSpinner = new JSpinner(new SpinnerNumberModel(3, 0, 25, 1));
    private final JSlider shiftSlider = new JSlider(0, 25, 3);
    private final JLabel statusLabel = new JLabel("Ready  •  Active Shift: 3");

    public CipherStudioFrame() {
        super("CAESAR CIPHER // STUDIO");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(780, 580));

        // Main container with outer margin
        JPanel root = new JPanel(new BorderLayout(14, 14));
        root.setBackground(BG_OBSIDIAN);
        root.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        root.add(buildHeaderAndControls(), BorderLayout.NORTH);
        root.add(buildEditors(), BorderLayout.CENTER);
        root.add(buildBottomBar(), BorderLayout.SOUTH);

        setContentPane(root);
        pack();
        setLocationRelativeTo(null);
    }

    /**
     * Builds the top section of the window: a title + "How to Use" button on
     * top, and the shift key slider/spinner controls directly underneath.
     */
    private JPanel buildHeaderAndControls() {
        // Outer container stacking the header row above the shift controls card
        JPanel wrapper = new JPanel(new BorderLayout(0, 10));
        wrapper.setOpaque(false);

        // Header row using BorderLayout so text sits on the left/center and the button on the right
        JPanel header = new JPanel(new BorderLayout(12, 0));
        header.setOpaque(false);

        // Group the main title and subtitle vertically on the left side of the header
        JPanel titleGroup = new JPanel(new BorderLayout(0, 2));
        titleGroup.setOpaque(false);

        JLabel title = new JLabel("CAESAR CIPHER STUDIO");
        title.setForeground(CYAN_ACCENT);
        title.setFont(new Font("SansSerif", Font.BOLD, 20));

        JLabel subtitle = new JLabel("Shift alphabetic characters (A–Z / a–z) while preserving punctuation & numbers");
        subtitle.setForeground(TEXT_MUTED);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));

        titleGroup.add(title, BorderLayout.NORTH);
        titleGroup.add(subtitle, BorderLayout.SOUTH);

        // Create the "How to Use" button and open the guide dialog when clicked
        JButton howToBtn = createStyledButton("How to Use", SLATE_BTN, TEXT_PRIMARY);
        howToBtn.addActionListener(e -> new HowToUseDialog(this).setVisible(true));

        // Add titleGroup in the center/left and howToBtn pinned to the right (EAST)
        header.add(titleGroup, BorderLayout.CENTER);
        header.add(howToBtn, BorderLayout.EAST);

        // Shift controls card below the header
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 6));
        controls.setBackground(CARD_SURFACE);
        controls.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_MUTED, 1),
                BorderFactory.createEmptyBorder(8, 14, 8, 14)
        ));

        JLabel shiftLabel = new JLabel("Shift Key:");
        shiftLabel.setForeground(TEXT_PRIMARY);
        shiftLabel.setFont(new Font("SansSerif", Font.BOLD, 13));

        // Configure slider range (0-25) and tick labels
        shiftSlider.setBackground(CARD_SURFACE);
        shiftSlider.setForeground(CYAN_ACCENT);
        shiftSlider.setPreferredSize(new Dimension(320, 44));
        shiftSlider.setMajorTickSpacing(5);
        shiftSlider.setMinorTickSpacing(1);
        shiftSlider.setPaintTicks(true);
        shiftSlider.setPaintLabels(true);
        shiftSlider.setFont(new Font("SansSerif", Font.PLAIN, 11));

        // Style the spinner's text box to match the dark theme
        JSpinner.DefaultEditor spinnerEditor = (JSpinner.DefaultEditor) shiftSpinner.getEditor();
        spinnerEditor.getTextField().setBackground(INPUT_SURFACE);
        spinnerEditor.getTextField().setForeground(NEON_GREEN);
        spinnerEditor.getTextField().setFont(new Font("Monospaced", Font.BOLD, 14));
        spinnerEditor.getTextField().setColumns(2);

        // Keep slider, spinner, and status bar synchronized when dragging the slider
        shiftSlider.addChangeListener(e -> {
            int val = shiftSlider.getValue();
            if ((int) shiftSpinner.getValue() != val) {
                shiftSpinner.setValue(val);
            }
            updateStatus("Shift updated to " + val);
        });

        // Keep slider, spinner, and status bar synchronized when changing the spinner
        shiftSpinner.addChangeListener(e -> {
            int val = (int) shiftSpinner.getValue();
            if (shiftSlider.getValue() != val) {
                shiftSlider.setValue(val);
            }
            updateStatus("Shift updated to " + val);
        });

        // Add shift controls in left-to-right order
        controls.add(shiftLabel);
        controls.add(shiftSlider);
        controls.add(shiftSpinner);

        // Assemble header at the top and controls below it inside wrapper
        wrapper.add(header, BorderLayout.NORTH);
        wrapper.add(controls, BorderLayout.CENTER);
        return wrapper;

    }

    /**
     * Stacked input and output cards with scrollbars and monospaced text.
     */
    private JPanel buildEditors() {
        JPanel grid = new JPanel(new GridLayout(2, 1, 0, 14));
        grid.setOpaque(false);

        configureTextArea(inputArea, true, TEXT_PRIMARY);
        configureTextArea(outputArea, false, NEON_GREEN);

        grid.add(createCard("INPUT MESSAGE", CYAN_ACCENT, inputArea));
        grid.add(createCard("OUTPUT / BRUTE-FORCE CANDIDATES (SHIFTS 1–25)", MAGENTA_ACCENT, outputArea));
        return grid;
    }

    private void configureTextArea(JTextArea area, boolean editable, Color textColor) {
        area.setEditable(editable);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBackground(INPUT_SURFACE);
        area.setForeground(textColor);
        area.setCaretColor(CYAN_ACCENT);
        area.setSelectedTextColor(BG_OBSIDIAN);
        area.setSelectionColor(CYAN_ACCENT);
        area.setFont(new Font("Monospaced", Font.PLAIN, 14));
        area.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
    }

    private JPanel createCard(String heading, Color accentColor, JTextArea area) {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(CARD_SURFACE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_MUTED, 1),
                BorderFactory.createEmptyBorder(10, 12, 12, 12)
        ));

        JLabel title = new JLabel(heading);
        title.setForeground(accentColor);
        title.setFont(new Font("SansSerif", Font.BOLD, 12));

        JScrollPane scrollPane = new JScrollPane(area);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_MUTED, 1));

        card.add(title, BorderLayout.NORTH);
        card.add(scrollPane, BorderLayout.CENTER);
        return card;
    }

    /**
     * Bottom bar with status feedback on the left and clear action buttons on
     * the right.
     */
    private JPanel buildBottomBar() {
        JPanel bottom = new JPanel(new BorderLayout(12, 0));
        bottom.setOpaque(false);

        statusLabel.setForeground(TEXT_MUTED);
        statusLabel.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttons.setOpaque(false);

        JButton encryptBtn = createStyledButton("Encrypt", CYAN_ACCENT, BG_OBSIDIAN);
        JButton decryptBtn = createStyledButton("Decrypt", NEON_GREEN, BG_OBSIDIAN);
        JButton bruteBtn = createStyledButton("Brute Force (1–25)", MAGENTA_ACCENT, TEXT_PRIMARY);
        JButton copyBtn = createStyledButton("Copy Output", SLATE_BTN, TEXT_PRIMARY);
        JButton clearBtn = createStyledButton("Clear", SLATE_BTN, TEXT_PRIMARY);

        // Encrypt input text using current shift
        encryptBtn.addActionListener(e -> {
            int shift = shiftSlider.getValue();
            String result = CaesarCipher.encrypt(inputArea.getText(), shift);
            outputArea.setText(result);
            updateStatus("Encrypted with shift +" + shift);
        });

        // Decrypt input text using current shift
        decryptBtn.addActionListener(e -> {
            int shift = shiftSlider.getValue();
            String result = CaesarCipher.decrypt(inputArea.getText(), shift);
            outputArea.setText(result);
            updateStatus("Decrypted with shift -" + shift);
        });

        // Test all 25 possible shifts
        bruteBtn.addActionListener(e -> {
            String allShifts = String.join("\n", CaesarCipher.bruteForce(inputArea.getText()));
            outputArea.setText(allShifts);
            outputArea.setCaretPosition(0); // Scroll back to Shift 01
            updateStatus("Generated all 25 shift candidates");
        });

        // Copy output to clipboard
        copyBtn.addActionListener(e -> {
            String text = outputArea.getText();
            if (!text.isEmpty()) {
                Toolkit.getDefaultToolkit().getSystemClipboard()
                        .setContents(new StringSelection(text), null);
                updateStatus("Copied output to clipboard");
            } else {
                updateStatus("Nothing to copy");
            }
        });

        // Reset both text areas
        clearBtn.addActionListener(e -> {
            inputArea.setText("");
            outputArea.setText("");
            updateStatus("Cleared input and output");
        });

        buttons.add(encryptBtn);
        buttons.add(decryptBtn);
        buttons.add(bruteBtn);
        buttons.add(copyBtn);
        buttons.add(clearBtn);

        bottom.add(statusLabel, BorderLayout.WEST);
        bottom.add(buttons, BorderLayout.EAST);
        return bottom;
    }

    /**
     * Custom-painted button so background colors, rounded corners, and hover
     * states aren't overridden by Windows' default button painter.
     */
    private JButton createStyledButton(String text, Color baseColor, Color foregroundColor) {
        JButton button = new JButton(text) {
            private boolean hovered = false;

            {
                setContentAreaFilled(false);
                setFocusPainted(false);
                setBorderPainted(false);
                setOpaque(false);
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                setForeground(foregroundColor);
                setFont(new Font("SansSerif", Font.BOLD, 12));
                setBorder(BorderFactory.createEmptyBorder(9, 15, 9, 15));

                addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        hovered = true;
                        repaint();
                    }

                    @Override
                    public void mouseExited(MouseEvent e) {
                        hovered = false;
                        repaint();
                    }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                Color fill = hovered ? baseColor.brighter() : baseColor;
                g2.setColor(fill);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);

                g2.dispose();
                super.paintComponent(g);
            }
        };
        return button;
    }

    private void updateStatus(String message) {
        statusLabel.setText(message + "  •  Shift: " + shiftSlider.getValue());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
            }
            new CipherStudioFrame().setVisible(true);
        });
    }
}
