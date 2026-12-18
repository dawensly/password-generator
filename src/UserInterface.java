import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.FlatLightLaf;
import com.nulabinc.zxcvbn.Strength;
import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;

public class UserInterface {
    private boolean isDarkMode = true;

    private final PasswordGenerator generator;
    private final JFrame frame;

    private final Icon sunIcon = loadIcon("/icons/sun.png", 18);
    private final Icon moonIcon = loadIcon("/icons/moon.png", 18);

    // Generate tab components
    private JTextField lengthField;
    private JCheckBox upperCheckBox;
    private JCheckBox numberCheckBox;
    private JCheckBox specialCheckBox;
    private JTextField passwordDisplay;
    private JButton copyButton;
    private JLabel generateStrengthLabel;
    private JProgressBar generateStrengthBar;
    private String currentPassword = "";

    // Check tab components
    private JTextField userPasswordField;
    private JLabel checkStrengthLabel;
    private JProgressBar checkStrengthBar;

    public UserInterface() {
        generator = new PasswordGenerator();

        frame = new JFrame("Password Generator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

        JTabbedPane tabbedPane = new JTabbedPane(SwingConstants.TOP);
        tabbedPane.addTab("Generate", createGeneratePanel());
        tabbedPane.addTab("Check", createCheckPanel());

        JButton themeToggle = new JButton(sunIcon);
        themeToggle.putClientProperty("JButton.buttonType", "borderless");
        themeToggle.setFocusable(false);
        themeToggle.setToolTipText("Switch to Light Mode");
        themeToggle.addActionListener(e -> toggleTheme(themeToggle));

        JPanel trailingPanel = new JPanel(new BorderLayout());
        trailingPanel.setOpaque(false);
        trailingPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 8));
        trailingPanel.add(themeToggle, BorderLayout.EAST);

        tabbedPane.putClientProperty("JTabbedPane.trailingComponent", trailingPanel);

        frame.add(tabbedPane);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private JPanel createGeneratePanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
        panel.setPreferredSize(new Dimension(360, 340));

        lengthField = new JTextField();
        lengthField.putClientProperty("JTextField.placeholderText", "Password length (e.g., 16)");
        lengthField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        lengthField.setAlignmentX(Component.LEFT_ALIGNMENT);

        upperCheckBox = new JCheckBox("Include uppercase letters", true);
        numberCheckBox = new JCheckBox("Include numbers", true);
        specialCheckBox = new JCheckBox("Include special characters", true);
        upperCheckBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        numberCheckBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        specialCheckBox.setAlignmentX(Component.LEFT_ALIGNMENT);

        passwordDisplay = new JTextField();
        passwordDisplay.setEditable(false);
        passwordDisplay.setFont(new Font(Font.MONOSPACED, Font.BOLD, 14));
        passwordDisplay.putClientProperty("JTextField.placeholderText", "Generated password will appear here");
        passwordDisplay.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        passwordDisplay.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel buttonRow = new JPanel(new GridLayout(1, 2, 10, 0));
        buttonRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        buttonRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton generateButton = new JButton("Generate");
        generateButton.putClientProperty("JButton.buttonType", "roundRect");
        generateButton.addActionListener(e -> handleGenerate());

        copyButton = new JButton("Copy");
        copyButton.putClientProperty("JButton.buttonType", "roundRect");
        copyButton.setEnabled(false);
        copyButton.addActionListener(e -> handleCopy());

        buttonRow.add(generateButton);
        buttonRow.add(copyButton);

        generateStrengthLabel = new JLabel("Strength: —");
        generateStrengthLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        generateStrengthBar = new JProgressBar(0, 100);
        generateStrengthBar.setValue(0);
        generateStrengthBar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 10));
        generateStrengthBar.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(lengthField);
        panel.add(Box.createRigidArea(new Dimension(0, 12)));
        panel.add(upperCheckBox);
        panel.add(Box.createRigidArea(new Dimension(0, 6)));
        panel.add(numberCheckBox);
        panel.add(Box.createRigidArea(new Dimension(0, 6)));
        panel.add(specialCheckBox);
        panel.add(Box.createRigidArea(new Dimension(0, 16)));
        panel.add(passwordDisplay);
        panel.add(Box.createRigidArea(new Dimension(0, 12)));
        panel.add(buttonRow);
        panel.add(Box.createRigidArea(new Dimension(0, 18)));
        panel.add(generateStrengthLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 6)));
        panel.add(generateStrengthBar);

        return panel;
    }

    private JPanel createCheckPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
        panel.setPreferredSize(new Dimension(360, 340));

        userPasswordField = new JTextField();
        userPasswordField.putClientProperty("JTextField.placeholderText", "Enter a password to check");
        userPasswordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        userPasswordField.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton checkButton = new JButton("Check Password");
        checkButton.putClientProperty("JButton.buttonType", "roundRect");
        checkButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        checkButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        checkButton.addActionListener(e -> handleCheckStrength());

        checkStrengthLabel = new JLabel("Strength: —");
        checkStrengthLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        checkStrengthBar = new JProgressBar(0, 100);
        checkStrengthBar.setValue(0);
        checkStrengthBar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 10));
        checkStrengthBar.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(userPasswordField);
        panel.add(Box.createRigidArea(new Dimension(0, 12)));
        panel.add(checkButton);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(checkStrengthLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 6)));
        panel.add(checkStrengthBar);

        return panel;
    }

    private void handleGenerate() {
        int length;
        try {
            length = Integer.parseInt(lengthField.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid number.", "Invalid Input", JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean includeUpper = upperCheckBox.isSelected();
        boolean includeNumbers = numberCheckBox.isSelected();
        boolean includeSpecial = specialCheckBox.isSelected();

        try {
            currentPassword = generator.generatePassword(length, includeUpper, includeNumbers, includeSpecial);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Length Too Short", JOptionPane.WARNING_MESSAGE);
            return;
        }

        passwordDisplay.setText(currentPassword);
        copyButton.setEnabled(true);

        Strength strength = generator.evaluateStrength(currentPassword);
        updateStrengthUI(generateStrengthLabel, generateStrengthBar, strength);
    }

    private void handleCopy() {
        if (currentPassword.isEmpty()) return;

        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        clipboard.setContents(new StringSelection(currentPassword), null);
        JOptionPane.showMessageDialog(frame, "Password copied to clipboard.");
    }

    private void handleCheckStrength() {
        String userPassword = userPasswordField.getText();
        if (userPassword.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please enter a password first.", "Empty Input", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Strength strength = generator.evaluateStrength(userPassword);
        updateStrengthUI(checkStrengthLabel, checkStrengthBar, strength);
    }

    private void updateStrengthUI(JLabel label, JProgressBar bar, Strength strength) {
        int score = strength.getScore(); // 0 to 4
        String crackTime = strength.getCrackTimesDisplay().getOfflineSlowHashing1e4perSecond();

        String ratingText;
        Color barColor;
        int progress;

        switch (score) {
            case 0 -> {
                ratingText = "Very Weak";
                barColor = new Color(0xE74C3C); // Red
                progress = 15;
            }
            case 1 -> {
                ratingText = "Weak";
                barColor = new Color(0xE67E22); // Orange
                progress = 30;
            }
            case 2 -> {
                ratingText = "Fair";
                barColor = new Color(0xF1C40F); // Yellow
                progress = 55;
            }
            case 3 -> {
                ratingText = "Strong";
                barColor = new Color(0x2ECC71); // Green
                progress = 80;
            }
            default -> {
                ratingText = "Very Strong";
                barColor = new Color(0x70E7A3); // Mint
                progress = 100;
            }
        }

        label.setText("Strength: " + ratingText + " (" + crackTime + ")");
        bar.setValue(progress);
        bar.setForeground(barColor);
    }

    private void toggleTheme(JButton themeToggle) {
        isDarkMode = !isDarkMode;
        if (isDarkMode) {
            FlatDarkLaf.setup();
            themeToggle.setIcon(sunIcon);
            themeToggle.setToolTipText("Switch to Light Mode");
        } else {
            FlatLightLaf.setup();
            themeToggle.setIcon(moonIcon);
            themeToggle.setToolTipText("Switch to Dark Mode");
        }
        FlatLaf.updateUI();
    }

    private Icon loadIcon(String path, int size) {
        ImageIcon icon = new ImageIcon(getClass().getResource(path));
        Image scaled = icon.getImage().getScaledInstance(size, size, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }
}