import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class calculatorsscientificc extends JFrame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}
            

            calculatorsscientificc aplikasi = new calculatorsscientificc();
            aplikasi.setVisible(true);
        });
    }

    public JTextField inputField;
    public JLabel historyLabel;

    public calculatorsscientificc() {
        /* === PENJELASAN UTAMA KOMPONEN GUI ===
         * - JFrame (this)      : Kontainer utama/jendela aplikasi kalkulator.
         * - BorderLayout       : Mengatur tata letak layar di ATAS (North) dan tombol di TENGAH (Center).
         * - JPanel             : Wadah pengelompokkan (displayPanel untuk layar, buttonPanel untuk tombol).
         * - JLabel             : Menampilkan teks statis/riwayat hitungan (historyLabel).
         * - JTextField         : Kotak input interaktif tempat mengetik angka dan melihat hasil akhir.
         * - GridLayout(6,6)    : Menyusun tombol otomatis menjadi kotak-kotak tabel (6 baris, 6 kolom).
         * - JButton            : Komponen tombol fisik yang bisa diklik.
         * - MouseListener      : Menangani efek visual (hover) saat kursor mouse menyorot tombol.
         * - ActionListener     : Menangkap aksi klik mouse/tombol Enter untuk memicu fungsi hitung.
         */

        setTitle("Scientific Calculator");
        setSize(460, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(28, 28, 30));

        JPanel displayPanel = new JPanel();
        displayPanel.setLayout(new BorderLayout(5, 5));
        displayPanel.setBackground(new Color(26, 26, 26));
        displayPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));

        historyLabel = new JLabel(" ");
        historyLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        historyLabel.setForeground(new Color(150, 150, 150));
        historyLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        displayPanel.add(historyLabel, BorderLayout.NORTH);

        inputField = new JTextField();
        inputField.setFont(new Font("Segoe UI", Font.BOLD, 28));
        inputField.setBackground(new Color(38, 38, 38));
        inputField.setForeground(Color.WHITE);
        inputField.setCaretColor(Color.WHITE);
        inputField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(60, 60, 60), 1, true),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
        inputField.setHorizontalAlignment(JTextField.RIGHT);
        
        inputField.addActionListener(e -> handleInput("="));
        displayPanel.add(inputField, BorderLayout.CENTER);

        add(displayPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(6, 6, 8, 8));
        buttonPanel.setBackground(new Color(26, 26, 26));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 15, 15));

        String[] buttonLabels = {
            "sin",  "cos",  "tan", "log",  "DEL", "C",
            "asin", "acos", "atan","sqrt", "(",   ")",
            "7",    "8",    "9",    "/",    "ln",  "%",
            "4",    "5",    "6",    "*",    "e",   "fact",
            "1",    "2",    "3",    "-",    "1/x", "root",
            "0",    ".",    "=",    "+",    "^",   "π"
        };

        for (String label : buttonLabels) {
            JButton button = createButton(label);
            buttonPanel.add(button);
        }

        add(buttonPanel, BorderLayout.CENTER);
    }

    public JButton createButton(String label) {
        JButton btn = new JButton(label);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        btn.setBorderPainted(false); 
        btn.setContentAreaFilled(true);
        btn.setOpaque(true);

        if (label.matches("[0-9]") || label.equals(".")) {
            btn.setBackground(new Color(45, 45, 48));   
            btn.setForeground(Color.WHITE);             
            btn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        } else if (label.equals("C") || label.equals("DEL")) {
            btn.setBackground(new Color(192, 57, 43));  
            btn.setForeground(Color.WHITE);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        } else if (label.equals("=")) {
            btn.setBackground(new Color(39, 174, 96));   
            btn.setForeground(Color.WHITE);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 22));
        } else if (label.matches("[+\\-*/]")) {
            btn.setBackground(new Color(211, 84, 0));   
            btn.setForeground(Color.WHITE);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        } else {
            btn.setBackground(new Color(30, 30, 30));    
            btn.setForeground(new Color(52, 152, 219));  
            btn.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        }

        btn.addMouseListener(new MouseAdapter() {
            final Color originalBg = btn.getBackground();
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(originalBg.brighter());
            }
            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(originalBg);
            }
        });

        btn.addActionListener(e -> handleInput(label));

        return btn;
    }

    public void handleInput(String command) {
        switch (command) {
            case "C":
                inputField.setText("");
                historyLabel.setText(" ");
                break;
            case "DEL":
                String currentText = inputField.getText();
                if (!currentText.isEmpty()) {
                    if (currentText.endsWith("asin(") || currentText.endsWith("acos(") || currentText.endsWith("atan(")) {
                        inputField.setText(currentText.substring(0, currentText.length() - 5));
                    } else if (currentText.endsWith("sqrt(") || currentText.endsWith("fact(")) {
                        inputField.setText(currentText.substring(0, currentText.length() - 5));
                    } else if (currentText.endsWith("sin(") || currentText.endsWith("cos(") || currentText.endsWith("tan(") || currentText.endsWith("log(")) {
                        inputField.setText(currentText.substring(0, currentText.length() - 4));
                    } else if (currentText.endsWith("ln(")) {
                        inputField.setText(currentText.substring(0, currentText.length() - 3));
                    } else {
                        inputField.setText(currentText.substring(0, currentText.length() - 1));
                    }
                }
                break;
            case "=":
                String ekspresi = inputField.getText().trim();
                if (!ekspresi.isEmpty()) {
                    try {
                        int kurungBuka = 0;
                        int kurungTutup = 0;
                        for (char ch : ekspresi.toCharArray()) {
                            if (ch == '(') kurungBuka++;
                            if (ch == ')') kurungTutup++;
                        }
                        while (kurungBuka > kurungTutup) {
                            ekspresi += ")";
                            kurungTutup++;
                        }

                        double hasil = evaluasiRumus(ekspresi);
                        historyLabel.setText(inputField.getText() + " =");
                        
                        if (Double.isNaN(hasil) || Double.isInfinite(hasil)) {
                            throw new ArithmeticException();
                        }

                        if (hasil == (long) hasil) {
                            inputField.setText(String.valueOf((long) hasil));
                        } else {
                            inputField.setText(String.valueOf(hasil));
                        }
                    } catch (Exception ex) {
                        historyLabel.setText("Error");
                        inputField.setText("Error");
                    }
                }
                break;
            case "sin":
            case "cos":
            case "tan":
            case "asin":
            case "acos":
            case "atan":
            case "log":
            case "ln":
            case "sqrt":
            case "fact":
                inputField.setText(inputField.getText() + command + "(");
                break;
            case "root":
                inputField.setText(inputField.getText() + "root"); 
                break;
            case "1/x":
                inputField.setText(inputField.getText() + "1/");
                break;
            default:
                inputField.setText(inputField.getText() + command);
                break;
        }
        inputField.requestFocusInWindow();
    }

    public static double evaluasiRumus(final String teks) {
        String rumusProses = teks.replaceAll("([0-9.]+)log", "$1_customlog_");
        final String rumus = rumusProses.replace("×", "*").replace("÷", "/");

        return new Object() {
            int idx = -1;
            int karakter;

            void maju() {
                idx++;
                karakter = (idx < rumus.length()) ? rumus.charAt(idx) : -1;
            }

            boolean cocok(int cari) {
                while (karakter == ' ') maju();
                if (karakter == cari) {
                    maju();
                    return true;
                }
                return false;
            }

            double mulai() {
                maju();
                double hasil = jumlahKurang();
                if (idx < rumus.length()) throw new RuntimeException();
                return hasil;
            }

            double jumlahKurang() {
                double angkaKiri = kaliBagiMod();
                for (;;) {
                    if      (cocok('+')) angkaKiri += kaliBagiMod();
                    else if (cocok('-')) angkaKiri -= kaliBagiMod();
                    else return angkaKiri;
                }
            }

            double kaliBagiMod() {
                double angkaKiri = kastaUtama();
                for (;;) {
                    if      (cocok('*')) angkaKiri *= kastaUtama();
                    else if (cocok('/')) {
                        double pembagi = kastaUtama();
                        if (pembagi == 0) throw new ArithmeticException();
                        angkaKiri /= pembagi;
                    }
                    else if (cocok('%')) {
                        double pembagi = kastaUtama();
                        if (pembagi == 0) throw new ArithmeticException();
                        angkaKiri %= pembagi;
                    }
                    else return angkaKiri;
                }
            }

            double kastaUtama() {
                if (cocok('+')) return +kastaUtama();
                if (cocok('-')) return -kastaUtama();

                double hasil;
                int posAwal = this.idx;

                if (cocok('(')) {
                    hasil = jumlahKurang();
                    if (!cocok(')')) throw new RuntimeException();
                } 
                else if ((karakter >= '0' && karakter <= '9') || karakter == '.') {
                    while ((karakter >= '0' && karakter <= '9') || karakter == '.') maju();
                    hasil = Double.parseDouble(rumus.substring(posAwal, this.idx));
                } 
                else if ((karakter >= 'a' && karakter <= 'z') || karakter == '_' || karakter == 'π') {
                    while ((karakter >= 'a' && karakter <= 'z') || karakter == '_' || karakter == 'π') maju();
                    String fungsi = rumus.substring(posAwal, this.idx);

                    if (fungsi.equals("π") || fungsi.equals("pi")) {
                        hasil = Math.PI;
                    } else if (fungsi.equals("e")) {
                        hasil = Math.E;
                    } else {
                        if (cocok('(')) {
                            hasil = jumlahKurang();
                            if (!cocok(')')) throw new RuntimeException();
                        } else {
                            hasil = kastaUtama();
                        }

                        switch (fungsi) {
                            case "sqrt": hasil = Math.sqrt(hasil); break;
                            case "sin":  hasil = Math.sin(Math.toRadians(hasil)); break;
                            case "cos":  
                                double cosVal = Math.cos(Math.toRadians(hasil));
                                hasil = (Math.abs(cosVal) < 1e-15) ? 0 : cosVal;
                                break;
                            case "tan":  
                                if (Math.abs(Math.cos(Math.toRadians(hasil))) < 1e-15) throw new ArithmeticException();
                                hasil = Math.tan(Math.toRadians(hasil)); 
                                break;
                            case "asin":
                                if (hasil < -1 || hasil > 1) throw new ArithmeticException();
                                hasil = Math.toDegrees(Math.asin(hasil));
                                break;
                            case "acos":
                                if (hasil < -1 || hasil > 1) throw new ArithmeticException();
                                hasil = Math.toDegrees(Math.acos(hasil));
                                break;
                            case "atan": hasil = Math.toDegrees(Math.atan(hasil)); break;
                            case "log":  
                                if (hasil <= 0) throw new ArithmeticException();
                                hasil = Math.log10(hasil); 
                                break;
                            case "ln":   
                                if (hasil <= 0) throw new ArithmeticException();
                                hasil = Math.log(hasil); 
                                break;
                            case "fact": hasil = hitungFact(hasil); break;
                            default:     throw new RuntimeException();
                        }
                    }
                } else {
                    throw new RuntimeException();
                }

                if (cocok('^')) hasil = Math.pow(hasil, kastaUtama());
                
                if (karakter == '_') {
                    int savedIdx = idx;
                    if (cocok('_') && cocok('c') && cocok('u') && cocok('s') && cocok('t') && cocok('o') && cocok('m') && cocok('l') && cocok('o') && cocok('g') && cocok('_')) {
                        double basis = hasil; 
                        double numerus = kastaUtama(); 
                        
                        if (basis <= 0 || basis == 1 || numerus <= 0) throw new ArithmeticException();
                        hasil = Math.log10(numerus) / Math.log10(basis);
                    } else {
                        idx = savedIdx;
                        karakter = rumus.charAt(idx);
                    }
                }

                if (karakter == 'r') {
                    int savedIdx = idx;
                    if (cocok('r') && cocok('o') && cocok('o') && cocok('t')) {
                        double pangkatAkar = kastaUtama();
                        if (pangkatAkar == 0) throw new ArithmeticException();
                        hasil = Math.pow(hasil, 1.0 / pangkatAkar);
                    } else {
                        idx = savedIdx;
                        karakter = rumus.charAt(idx);
                    }
                }

                return hasil;
            }

            double hitungFact(double n) {
                if (n < 0) throw new ArithmeticException();
                int batas = (int) n;
                double total = 1;
                for (int i = 2; i <= batas; i++) total *= i;
                return total;
            }
        }.mulai();
    }
}