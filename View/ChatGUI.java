package View;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.net.Socket;
import Controller.ClientNV;
import Controller.SeverChatRoom;

public class ChatGUI extends JFrame {
    private ClientNV client;
    private String tenNguoiDung;
    private JPanel khungtn;
    private JTextField laytn;

    public ChatGUI(String ten) {
        this.tenNguoiDung = ten;
        setTitle("Chat - " + tenNguoiDung);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 602);
        setLocationRelativeTo(null);

        // Panel đầu
        JPanel panelTop = new JPanel();
        panelTop.setBackground(new Color(192, 192, 192));
        panelTop.setPreferredSize(new Dimension(450, 60));
        panelTop.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 5));

        ImageIcon hinh = new ImageIcon("C:\\java\\hinhanh\\nhomnguoi.png");
        Image iconhinh = hinh.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        JLabel icon = new JLabel(new ImageIcon(iconhinh));
        panelTop.add(icon);

        JLabel lblNewLabel = new JLabel("Nhóm nhân viên");
        lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 25));
        panelTop.add(lblNewLabel);

        // Panel khung tin nhắn
        khungtn = new JPanel();
        khungtn.setLayout(new BoxLayout(khungtn, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(khungtn);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        // Panel đáy
        JPanel panelBottom = new JPanel();
        panelBottom.setBackground(new Color(192, 192, 192));
        panelBottom.setPreferredSize(new Dimension(450, 60));
        panelBottom.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));

        laytn = new JTextField(25);
        laytn.setPreferredSize(new Dimension(275, 40));
        panelBottom.add(laytn);

        ImageIcon hinh1 = new ImageIcon("C:\\java\\hinhanh\\chatting.png");
        Image iconhinh1 = hinh1.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        JLabel iconSend = new JLabel(new ImageIcon(iconhinh1));
        iconSend.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        iconSend.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                sendMessage();
                
            }
        });
        panelBottom.add(iconSend);

        laytn.addActionListener(e -> sendMessage());

        // Bố cục
        setLayout(new BorderLayout());
        add(panelTop, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelBottom, BorderLayout.SOUTH);

        // Kết nối server
        try {
            Socket socket = new Socket("localhost", 27);
            client = new ClientNV(socket, null);
            client.setGUI(this);
            new Thread(client).start();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Không thể kết nối đến server!");
            System.exit(1);
        }

        setVisible(true);
    }

    private void sendMessage() {
        String tn = laytn.getText().trim();
        if (!tn.isEmpty() && client != null) {
        
            client.guiTinNhan(tn);
            hienThiTinNhan(tn);
            laytn.setText("");
        } 
    }

    public void hienThiTinNhan(String tinNhan) {
        SwingUtilities.invokeLater(() -> {
            RoundedTextArea chuatn = new RoundedTextArea(1, 50);
            chuatn.setText(tenNguoiDung+": "+tinNhan);
            chuatn.setEditable(false);
            chuatn.setBackground(new Color(230, 230, 230));
            chuatn.setAlignmentX(Component.LEFT_ALIGNMENT);
            chuatn.setMargin(new Insets(5, 10, 5, 10));
            chuatn.setLineWrap(true);
            chuatn.setWrapStyleWord(true);

            khungtn.add(chuatn);
            khungtn.add(Box.createVerticalStrut(5));
            khungtn.revalidate();
            khungtn.repaint();

            JScrollBar vertical = ((JScrollPane) khungtn.getParent().getParent()).getVerticalScrollBar();
            vertical.setValue(vertical.getMaximum());
        });
    }

    public class RoundedTextArea extends JTextArea {
        private int cornerRadius = 30;

        public RoundedTextArea(int rows, int cols) {
            super(rows, cols);
            setOpaque(false);
            setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChatGUI("Tran thanh son"));
    }
}