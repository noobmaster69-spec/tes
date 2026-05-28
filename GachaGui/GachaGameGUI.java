import javax.swing.*;                                        
import java.awt.*;                                           
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GachaGameGUI extends JFrame {
  
    private Player player;                                    
    private GachaSystem gacha;                                

    private JButton btnPull1;                                
    private JButton btnPull10;                                
    private JLabel lblHasil;                                 
    private JLabel lblPity;          
    private JLabel lblFotoKarakter;  
    private JTextArea textInventory;                         

    public GachaGameGUI() {
        player = new Player();                               
        gacha = new GachaSystem();                           

        setTitle("GENSHIN UNIMPACT");           
        setSize(520, 680);                                      
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);      
        setLocationRelativeTo(null);                         
        setLayout(new BorderLayout(15, 15));                 
        
        Color darkBackground = new Color(33, 33, 33);
        Color accentGold = new Color(212, 175, 55);
        Color textLight = new Color(240, 240, 240);

        getContentPane().setBackground(darkBackground);

        JPanel panelInfo = new JPanel(new GridLayout(2, 1, 5, 5));                      
        panelInfo.setBackground(new Color(42, 42, 42));
        panelInfo.setBorder(BorderFactory.createMatteBorder(0, 0, 3, 0, accentGold)); 
        
        lblHasil = new JLabel("Hasil gacha terakhir: -", SwingConstants.CENTER);    
        lblHasil.setForeground(accentGold);
        lblHasil.setFont(new Font("SansSerif", Font.BOLD, 14));
        
        lblPity = new JLabel("Pity Count: " + gacha.getPityCount() + " / 80", SwingConstants.CENTER);
        lblPity.setForeground(Color.CYAN);
        lblPity.setFont(new Font("SansSerif", Font.PLAIN, 12));
        
        panelInfo.add(lblHasil);                                                                             
        panelInfo.add(lblPity);
        add(panelInfo, BorderLayout.NORTH);                  

        JPanel panelTengah = new JPanel(new BorderLayout(10, 10));
        panelTengah.setBackground(darkBackground);

        lblFotoKarakter = new JLabel("Foto Karakter Belum Tersedia", SwingConstants.CENTER);
        lblFotoKarakter.setPreferredSize(new Dimension(180, 180));
        lblFotoKarakter.setForeground(Color.LIGHT_GRAY);
        lblFotoKarakter.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 1));
        panelTengah.add(lblFotoKarakter, BorderLayout.NORTH); 

        textInventory = new JTextArea();                      
        textInventory.setEditable(false);                     
        textInventory.setBackground(new Color(50, 50, 50));
        textInventory.setForeground(textLight);
        textInventory.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        JScrollPane scroll = new JScrollPane(textInventory);  
        scroll.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(accentGold), " Inventory Player ", 
            0, 0, new Font("SansSerif", Font.BOLD, 12), accentGold
        ));
        panelTengah.add(scroll, BorderLayout.CENTER);
        add(panelTengah, BorderLayout.CENTER);                     

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));                    
        panelTombol.setBackground(darkBackground);
        
        btnPull1 = new JButton("Pull 1x");                    
        btnPull10 = new JButton("Pull 10x");                    
       
        designButton(btnPull1, accentGold, darkBackground);
        designButton(btnPull10, accentGold, darkBackground);
        
        panelTombol.add(btnPull1);                            
        panelTombol.add(btnPull10);                            
        add(panelTombol, BorderLayout.SOUTH);                

        btnPull1.addActionListener(e -> {
            Item itemDapat = gacha.pull(player); 
            lblHasil.setText("ANDA MENDAPATKAN: " + itemDapat.getNama() + " (" + itemDapat.getRarity() + "★)");
            updateTampilanGambar(itemDapat.getNama());
            lblPity.setText("Pity Count: " + gacha.getPityCount() + " / 80");

            if (itemDapat.getRarity() == 5) {            
                JOptionPane.showMessageDialog(null, "wuihh Karakter bintang 5: " + itemDapat.getNama(), "LUCKY!", JOptionPane.INFORMATION_MESSAGE);
            }
            refreshInventoryTampilan(); 
        });

        btnPull10.addActionListener(e -> {
            Item itemTerbaik = null;
            boolean dapatBintang5 = false;
            String namaBintang5 = "";

            for (int i = 0; i < 10; i++) {
                Item itemDapat = gacha.pull(player);
                if (itemTerbaik == null || itemDapat.getRarity() > itemTerbaik.getRarity()) {
                    itemTerbaik = itemDapat;
                }
                if (itemDapat.getRarity() == 5) {
                    dapatBintang5 = true;
                    namaBintang5 = itemDapat.getNama();
                }
            }
            
            lblHasil.setText("Hasil Terbaik: " + itemTerbaik.getNama() + " (" + itemTerbaik.getRarity() + "★)");
            updateTampilanGambar(itemTerbaik.getNama());
            lblPity.setText("Pity Count: " + gacha.getPityCount() + " / 80");

            if (dapatBintang5) {
                JOptionPane.showMessageDialog(null, "egilut selamat lu Dapat bintang 5: " + namaBintang5, "SUPER LUCKY!", JOptionPane.INFORMATION_MESSAGE);
            }
            refreshInventoryTampilan(); 
        });
    }

    private void updateTampilanGambar(String namaKarakter) {
        String pathFile = namaKarakter + ".png"; 
        try {
            ImageIcon iconMentah = new ImageIcon(pathFile);
            if (iconMentah.getIconWidth() == -1) {
                throw new Exception(); 
            }
            Image imgAsli = iconMentah.getImage();
            Image imgSkala = imgAsli.getScaledInstance(180, 180, Image.SCALE_SMOOTH);
            lblFotoKarakter.setIcon(new ImageIcon(imgSkala));
            lblFotoKarakter.setText(""); 
        } catch (Exception ex) {
            lblFotoKarakter.setIcon(null);
            lblFotoKarakter.setText("Gambar tidak ditemukan (" + pathFile + ")");
        }
    }

    private void designButton(JButton button, Color fg, Color bg) {
        button.setPreferredSize(new Dimension(120, 35));
        button.setBackground(fg);
        button.setForeground(bg);
        button.setFocusPainted(false);
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setBorder(BorderFactory.createLineBorder(fg, 2));
    }

    private void refreshInventoryTampilan() {
        textInventory.setText(""); 
        int nomor = 1;                                        
        Item[] itemTerbaca = player.getInventory(); 
        int batasIsi = player.getJumlahItem();       
        
        for (int i = 0; i < batasIsi; i++) {        
            textInventory.append(nomor + ". " + itemTerbaca[i].toString() + "\n"); 
            nomor++;                                         
        }
    }

    public static void main(String[] args) {                 
        SwingUtilities.invokeLater(() -> new GachaGameGUI().setVisible(true));                                
    }

    // ====================================================================
    // INNER CLASSES (Ditaruh di dalam tubuh GachaGameGUI agar anti-bentrok)
    // ====================================================================
    
    static class Item {
        private String nama;                                     
        private int rarity;                                      

        public Item(String nama, int rarity) {
            this.nama = nama;                                    
            this.rarity = rarity;                                
        }

        public String getNama() { return nama; }
        public int getRarity() { return rarity; }

        @Override
        public String toString() {
            return nama + " (" + rarity + "★)";                  
        }
    }

    static class Player {
        private Item[] inventory;                                 
        private int jumlahItem;                                     

        public Player() {
            this.inventory = new Item[1000];                      
            this.jumlahItem = 0;                                 
        }

        public void addItem(Item itemBaru) {
            if (jumlahItem < inventory.length) {                 
                inventory[jumlahItem] = itemBaru; 
                jumlahItem++;                                     
            }
        }

        public Item[] getInventory() { return inventory; }
        public int getJumlahItem() { return jumlahItem; }
    }

    static class GachaSystem {
        private String[] listBintang3 = {"Fanny", "Alucard", "Nathan","Ayam geprek","Baterai Alkaline","Buku Kalkulus II"}; 
        private String[] listBintang4 = {"Bahleal C2H5OH", "Volume Benda Putar", "Fungsi Transenden","Integral parsial","Fungsi mutlak"};                  
        private String[] listBintang5 = {"Garfield", "Admin MBG","Vario 125","Air Jordan"};                                      

        private int pityCount = 0; 

        public int getPityCount() { return pityCount; }
        public void resetPity() { this.pityCount = 0; }

        public Item pull(Player player) {                        
            pityCount++; 
            
            int rarityTerpilih = 3;                                
            int roll = (int) (Math.random() * 100);              
            
            if (pityCount >= 80 || roll < 5) { 
                rarityTerpilih = 5;  
                pityCount = 0; 
            } else if (roll < 35) {
                rarityTerpilih = 4;                                
            } else {
                rarityTerpilih = 3;                                
            }

            String namaItem = "";                                
            int indeksAcak = 0;                                  

            if (rarityTerpilih == 5) {
                indeksAcak = (int) (Math.random() * listBintang5.length); 
                namaItem = listBintang5[indeksAcak];             
            } else if (rarityTerpilih == 4) {
                indeksAcak = (int) (Math.random() * listBintang4.length);
                namaItem = listBintang4[indeksAcak];
            } else {
                indeksAcak = (int) (Math.random() * listBintang3.length);
                namaItem = listBintang3[indeksAcak];
            }

            Item itemDapat = new Item(namaItem, rarityTerpilih); 
            player.addItem(itemDapat);                           

            return itemDapat;                                    
        }
    }
}