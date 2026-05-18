import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;

public class RsaGui extends JFrame {

    private final RsaService rsaService;

    private JTextArea plainTextArea;
    private JTextArea encryptedTextArea;
    private JTextArea decryptedTextArea;
    private JTextArea explanationArea;
    private JTextArea publicKeyArea;

    private JButton generateKeysButton;
    private JButton encryptButton;
    private JButton decryptButton;
    private JButton saveEncryptedButton;
    private JButton loadEncryptedButton;
    private JButton clearButton;

    public RsaGui() {
        this.rsaService = new RsaService();

        initializeFrame();
        initializeComponents();
        layoutComponents();
        registerListeners();

        publicKeyArea.setText(rsaService.getPublicKeyInfo());
        explanationArea.setText(ExplanationProvider.getExplanation());
    }

    private void initializeFrame() {
        setTitle("RSA šifravimo ir dešifravimo sistema");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 750);
        setLocationRelativeTo(null);
    }

    private void initializeComponents() {
        plainTextArea = new JTextArea(8, 30);
        plainTextArea.setLineWrap(true);
        plainTextArea.setWrapStyleWord(true);

        encryptedTextArea = new JTextArea(8, 30);
        encryptedTextArea.setLineWrap(true);
        encryptedTextArea.setWrapStyleWord(true);

        decryptedTextArea = new JTextArea(8, 30);
        decryptedTextArea.setLineWrap(true);
        decryptedTextArea.setWrapStyleWord(true);
        decryptedTextArea.setEditable(false);

        explanationArea = new JTextArea(12, 30);
        explanationArea.setLineWrap(true);
        explanationArea.setWrapStyleWord(true);
        explanationArea.setEditable(false);

        publicKeyArea = new JTextArea(6, 30);
        publicKeyArea.setLineWrap(true);
        publicKeyArea.setWrapStyleWord(true);
        publicKeyArea.setEditable(false);

        generateKeysButton = new JButton("Generuoti naujus raktus");
        encryptButton = new JButton("Šifruoti");
        decryptButton = new JButton("Dešifruoti");
        saveEncryptedButton = new JButton("Išsaugoti šifrotekstą");
        loadEncryptedButton = new JButton("Nuskaityti šifrotekstą");
        clearButton = new JButton("Išvalyti");
    }

    private void layoutComponents() {
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));

        JPanel keyPanel = new JPanel(new BorderLayout(5, 5));
        keyPanel.add(new JLabel("Viešasis raktas:"), BorderLayout.NORTH);
        keyPanel.add(new JScrollPane(publicKeyArea), BorderLayout.CENTER);
        keyPanel.add(generateKeysButton, BorderLayout.SOUTH);

        topPanel.add(keyPanel, BorderLayout.CENTER);

        JPanel centerPanel = new JPanel(new GridLayout(1, 3, 10, 10));

        JPanel plainPanel = new JPanel(new BorderLayout(5, 5));
        plainPanel.add(new JLabel("Pradinis tekstas (šifravimui):"), BorderLayout.NORTH);
        plainPanel.add(new JScrollPane(plainTextArea), BorderLayout.CENTER);
        plainPanel.add(encryptButton, BorderLayout.SOUTH);

        JPanel encryptedPanel = new JPanel(new BorderLayout(5, 5));
        encryptedPanel.add(new JLabel("Užšifruotas tekstas:"), BorderLayout.NORTH);
        encryptedPanel.add(new JScrollPane(encryptedTextArea), BorderLayout.CENTER);

        JPanel encryptedButtonsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        encryptedButtonsPanel.add(saveEncryptedButton);
        encryptedButtonsPanel.add(loadEncryptedButton);
        encryptedButtonsPanel.add(decryptButton);

        encryptedPanel.add(encryptedButtonsPanel, BorderLayout.SOUTH);

        JPanel decryptedButtons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        decryptedButtons.add(decryptButton);
        decryptedButtons.add(clearButton);

        JPanel decryptedPanel = new JPanel(new BorderLayout(5, 5));
        decryptedPanel.add(new JLabel("Dešifruotas tekstas:"), BorderLayout.NORTH);
        decryptedPanel.add(new JScrollPane(decryptedTextArea), BorderLayout.CENTER);
        decryptedPanel.add(decryptedButtons, BorderLayout.SOUTH);

        centerPanel.add(plainPanel);
        centerPanel.add(encryptedPanel);
        centerPanel.add(decryptedPanel);

        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        bottomPanel.add(new JLabel("RSA algoritmo paaiškinimas:"), BorderLayout.NORTH);
        bottomPanel.add(new JScrollPane(explanationArea), BorderLayout.CENTER);

        root.add(topPanel, BorderLayout.NORTH);
        root.add(centerPanel, BorderLayout.CENTER);
        root.add(bottomPanel, BorderLayout.SOUTH);

        setContentPane(root);
    }

    private void registerListeners() {
        generateKeysButton.addActionListener(e -> generateNewKeys());
        encryptButton.addActionListener(e -> encryptText());
        decryptButton.addActionListener(e -> decryptText());
        saveEncryptedButton.addActionListener(e -> saveEncryptedText());
        loadEncryptedButton.addActionListener(e -> loadEncryptedText());
        clearButton.addActionListener(e -> clearFields());
    }

    private void generateNewKeys() {
        try {
            rsaService.generateKeyPair();
            publicKeyArea.setText(rsaService.getPublicKeyInfo());
            JOptionPane.showMessageDialog(this,
                    "Nauji RSA raktai sugeneruoti.",
                    "Informacija",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void encryptText() {
        try {
            String plaintext = plainTextArea.getText();
            String encrypted = rsaService.encrypt(plaintext);
            encryptedTextArea.setText(encrypted);
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void decryptText() {
        try {
            String ciphertext = encryptedTextArea.getText();
            String decrypted = rsaService.decrypt(ciphertext);
            decryptedTextArea.setText(decrypted);
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void saveEncryptedText() {
        try {
            String content = encryptedTextArea.getText();
            if (content == null || content.trim().isEmpty()) {
                throw new IllegalArgumentException("Nėra šifroteksto, kurį būtų galima išsaugoti.");
            }

            JFileChooser chooser = new JFileChooser();
            int option = chooser.showSaveDialog(this);

            if (option == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();
                if (!file.getName().toLowerCase().endsWith(".txt")) {
                    file = new File(file.getAbsolutePath() + ".txt");
                }

                FileService.saveToFile(file, content);

                JOptionPane.showMessageDialog(this,
                        "Šifrotekstas išsaugotas.",
                        "Informacija",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void loadEncryptedText() {
        try {
            JFileChooser chooser = new JFileChooser();
            int option = chooser.showOpenDialog(this);

            if (option == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();
                String content = FileService.readFromFile(file);
                encryptedTextArea.setText(content);
            }
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void clearFields() {
        plainTextArea.setText("");
        encryptedTextArea.setText("");
        decryptedTextArea.setText("");
    }

    private void showError(Exception ex) {
        JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Klaida",
                JOptionPane.ERROR_MESSAGE);
    }
}