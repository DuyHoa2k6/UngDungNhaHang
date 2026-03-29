package View;

import javax.swing.JFrame;
import javax.swing.JPanel;



import Controller.SuKienDatBan;
import Controller.SuKienDatBan.RoundedPanel;

import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JComboBox;
import java.awt.Color;

public class ChuyenMonAn extends JFrame{
private String IDBANCU;
private RoundedPanel thongtin;
private SuKienDatBan Sukien;
private JComboBox<String> IDBANTRONG;
private List<String> phangiao = new ArrayList<>();
private List<String> phanthua = new ArrayList<>();
private JButton xacnhan;
private Dao.KetNoiBan1 KetNoiBan = new Dao.KetNoiBan1();
	public ChuyenMonAn(String IDBAN,SuKienDatBan sukien) {
		IDBANCU =IDBAN;
		Sukien=sukien;
		
		getContentPane().setBackground(new Color(255, 255, 255));
		setSize(540,430);
		setLocationRelativeTo(null);;
		getContentPane().setLayout(null);
				
		thongtin = new RoundedPanel("#eae2b7");
		thongtin.setBorderColor(Color.black);
		thongtin.setBorderThickness(3);
		thongtin.setBackground(new Color(255, 128, 0));
		thongtin.setBounds(168, 106, 208, 177);
		getContentPane().add(thongtin);
		
		
		xacnhan = new JButton("Xác nhận ");
		xacnhan.setFont(new Font("Tahoma", Font.BOLD, 13));
		xacnhan.setBounds(27, 325, 100, 31);
		getContentPane().add(xacnhan);
		
		KiemTraDsDatBan(KetNoiBan.Layidban(),KetNoiBan.Layiddatban());
		String[] IDBAN1= {};
		IDBANTRONG = new JComboBox<>(IDBAN1);
		char id = IDBANCU.charAt(0);
		String result = String.valueOf(id); // "A"
		for(int i=0;i<phanthua.size();i++) {
			if(phanthua.get(i).startsWith(result))
			IDBANTRONG.addItem(phanthua.get(i));
		}
		
		JLabel lblNewLabel = new JLabel("Danh sách bàn trống:");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNewLabel.setBounds(25, 10, 144, 22);
		getContentPane().add(lblNewLabel);
		
		JLabel lblBncChn = new JLabel("Bàn được chọn:");
		lblBncChn.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblBncChn.setBounds(27, 55, 111, 22);
		getContentPane().add(lblBncChn);
		
		JLabel idbancu = new JLabel(IDBANCU);
		idbancu.setFont(new Font("Tahoma", Font.BOLD, 13));
		idbancu.setBounds(177, 55, 71, 22);
		getContentPane().add(idbancu);
		
	}
	
	public void KiemTraDsDatBan(List<String>dsban, List<String> dsdatban) {
		List<String> giao = new ArrayList<>(dsban);
		giao.retainAll(dsdatban);
		for(String datban : dsban) {
			if(giao.contains(datban)) {
				phangiao.add(datban);
			}else {
				phanthua.add(datban);
			}
		}
	}

	public RoundedPanel getThongtin() {
		return thongtin;
	}

	public SuKienDatBan getSukien() {
		return Sukien;
	}

	public JComboBox<String> getIDBANTRONG() {
		return IDBANTRONG;
	}

	public void setThongtin(RoundedPanel thongtin) {
		this.thongtin = thongtin;
	}

	public JButton getXacnhan() {
		return xacnhan;
	}

	public String getIDBANCU() {
		return IDBANCU;
	}
	
}
