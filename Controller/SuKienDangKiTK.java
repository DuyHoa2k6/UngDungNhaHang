package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

import Model.NhanVien;
import View.DangKiTaiKhoan;
import View.DangNhap;

import org.mindrot.jbcrypt.BCrypt;

public class SuKienDangKiTK {
	private boolean isPasswordVisible = false;
	private DangKiTaiKhoan taikhoan;
	private Dao.KetNoiDangNhap dangnhap= new Dao.KetNoiDangNhap();
	public SuKienDangKiTK(DangKiTaiKhoan tk) {
		this.taikhoan = tk;
		SuKienXacNhan() ;
		SuKienXemMK();
		SuKienQuayLai();
	}
	
	

	public void dangki() {
	    String id = taikhoan.getId().getText();
	    String ten = taikhoan.getTen().getText();
	    String sdt = taikhoan.getSodienthoai().getText();
	    String email = taikhoan.getEmail().getText();

	    if (!(email.endsWith("@gmail.com") || email.endsWith("@vku.udn.vn"))) {
	        JOptionPane.showMessageDialog(null, "Kiểm tra lại Email!");
	        return;
	    }
	    char[] passwordChars = taikhoan.getMatkhau().getPassword();
	    String plainPassword = new String(passwordChars);
	    String hashedPassword = BCrypt.hashpw(plainPassword, BCrypt.gensalt());
	    String diachi = taikhoan.getDiachi().getText();
	    NhanVien nhanvien = new NhanVien(id, ten, sdt, email, diachi, hashedPassword);
	    dangnhap.DangKiTaiKhoan(nhanvien);
	}

	
	public void SuKienXacNhan() {
		taikhoan.nut.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				dangki();
			}
		});
	}
	
	public void SuKienXemMK() {
		taikhoan.mat.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				char[] password = taikhoan.getMatkhau().getPassword();
                if (password.length == 0) {
                    JOptionPane.showMessageDialog(null, "Yêu cầu nhập mật khẩu!");
                    return;
                }

                if (!isPasswordVisible) {
                    taikhoan.mat.setIcon(new ImageIcon("C:\\java\\hinhanh\\eye.png"));
                    taikhoan.getMatkhau().setEchoChar((char) 0);
                } else {
                	taikhoan.mat.setIcon(new ImageIcon("C:\\java\\hinhanh\\eyebrow.png"));
                	taikhoan.getMatkhau().setEchoChar('•');
                }

                isPasswordVisible = !isPasswordVisible;
			}
		});
	}
	
	public void SuKienQuayLai() {
		taikhoan.getQuaylai().addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				DangNhap dang = new DangNhap();
				dang.setVisible(true);
				new SuKienDangNhap(dang);
				taikhoan.dispose();
			}
		});
	}
}
