package Controller;


import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.io.File;

import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import Model.NhanVien;
import View.GiaoDienThemNV;

public class SuKienThemNV {
private GiaoDienThemNV themnv;
private Dao.KetNoiSuKienNV themnvmoi = new Dao.KetNoiSuKienNV();
private SuKienQLNV quanli;
public SuKienThemNV(GiaoDienThemNV tv,SuKienQLNV quanLi) {
	quanli = quanLi;
	themnv = tv;
	ThemNVmoi();
	LayLinkAnh();
}


public void ThemNVmoi() {
	themnv.getXacnhan().addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			NhanVien nv = TaoDoiTuongNV();
			themnvmoi.ThemNVMoi(nv);
			quanli.XoaBang();
			quanli.HienThiDSNV();	
		}
	});
}


public void LayLinkAnh() {
	themnv.getBrowse().addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			JFileChooser chonfile = new JFileChooser();
			chonfile.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter( "jpg", "png"));
			int kiemtra = chonfile.showOpenDialog(null);
			if(kiemtra == JFileChooser.APPROVE_OPTION) {
				File file = chonfile.getSelectedFile();
				themnv.getLink().setText(file.getAbsolutePath());
				themnv.getShowHinhAnh().setIcon(new ImageIcon(themnv.getLink().getText()));
			}
		}
	});
}

public static class BoGocTextField extends JTextField{
	private int BoGoc;
	
	public BoGocTextField(int tile) {
		BoGoc = tile;
		setOpaque(false); 
	}
	@Override
	protected void paintComponent(Graphics g) {
	    Graphics2D g2 = (Graphics2D) g.create();
	    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

	    // Vẽ nền bo góc
	    g2.setColor(getBackground());
	    g2.fillRoundRect(0, 0, getWidth(), getHeight(), BoGoc, BoGoc);

	    // Gọi vẽ phần text sau cùng
	    super.paintComponent(g2);

	    g2.dispose();
	}

	@Override
	protected void paintBorder(Graphics g) {
	    Graphics2D g2 = (Graphics2D) g.create();
	    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

	    // Vẽ viền bo góc
	    g2.setColor(Color.GRAY);
	    g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, BoGoc, BoGoc);

	    g2.dispose();
	}

}

public boolean KiemTraSDT(String sdt) {
	return sdt.matches("^0\\d{9}$");
}


public NhanVien TaoDoiTuongNV() {
	NhanVien nv= new NhanVien();
	String sdt = themnv.getSdt().getText();
	if(KiemTraSDT(sdt)) {
	String id = themnv.getId().getText();
	String ten = themnv.getTen().getText();
    String email = themnv.getEmail().getText();
    String pass= themnv.getMatkhau().getText();
    String diachi = themnv.getDiachi().getText();
    String link = themnv.getLink().getText();
    nv = new NhanVien(id,ten,sdt,email,diachi,link,pass);
	}else
	JOptionPane.showMessageDialog(null,"Kiểm tra số điện thoại!");
    return nv;
}


}
