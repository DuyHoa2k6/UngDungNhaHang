package Controller;

import java.awt.event.*;
import javax.swing.*;

import View.DangKiTaiKhoan;
import View.DangNhap;
import View.GiaoDienChinh;
import View.GiaoDienChinhQL;
import org.mindrot.jbcrypt.BCrypt;

public class SuKienDangNhap {

    private DangNhap view;
    private boolean isPasswordVisible = false;
    public SuKienDangNhap(DangNhap view) {
        this.view = view;

        addLoginButtonListener();
        addShowPasswordListener();
        addCheckboxListeners();
        SuKienDangKi();
    }

    private void addLoginButtonListener() {
        view.SuKienXacNhan(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (view.getNhanvien().isSelected() && view.Kiemtradangnhapnv()) {
                	new Thread(()->{
                		 SwingUtilities.invokeLater(() -> {
                	JOptionPane.showMessageDialog(null, "Đăng nhập thành công (Nhân viên)");
                    GiaoDienChinh GDChinhQL = new GiaoDienChinh(view.getEmail().getText());                
                    new SuKienChuyenTab(GDChinhQL);
                    GDChinhQL.setVisible(true);
                    view.setVisible(false);
                		 });
                	}).start();  
                } else if (view.getQuanli().isSelected()) {
                	new Thread(()->{
                		SwingUtilities.invokeLater(()->{
                			GiaoDienChinhQL GDChinhQL = new GiaoDienChinhQL(view.getEmail().getText());
                	new SuKienQuanLi(GDChinhQL);
                	GDChinhQL.setVisible(true);
                    JOptionPane.showMessageDialog(null, "Đăng nhập thành công (Quản lý)");
                    view.setVisible(false);
                		});
                	}).start();
                	
                } else {
                    JOptionPane.showMessageDialog(null, "Đăng nhập thất bại");
                }
            }
        });
    }

    private void addShowPasswordListener() {
        view.SuKienShowPass(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                char[] password = view.getMatkhau().getPassword();
                if (password.length == 0) {
                    JOptionPane.showMessageDialog(null, "Yêu cầu nhập mật khẩu!");
                    return;
                }

                if (!isPasswordVisible) {
                    view.getDongmat().setIcon(new ImageIcon("C:\\java\\hinhanh\\eye.png"));
                    view.getMatkhau().setEchoChar((char) 0);
                } else {
                    view.getDongmat().setIcon(new ImageIcon("C:\\java\\hinhanh\\eyebrow.png"));
                    view.getMatkhau().setEchoChar('•');
                }

                isPasswordVisible = !isPasswordVisible;
            }
        });
    }

    private void addCheckboxListeners() {
        JCheckBox cbNhanVien = view.getNhanvien();
        JCheckBox cbQuanLi = view.getQuanli();

        view.SukienktCheckbox(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cbQuanLi.setSelected(false);
            }
        }, cbNhanVien);

        view.SukienktCheckbox(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cbNhanVien.setSelected(false);
            }
        }, cbQuanLi);
    }
    
    public void SuKienDangKi() {
    	view.getQuenmk().addMouseListener(new MouseAdapter() {
    		public void mouseClicked(MouseEvent e) {
    			DangKiTaiKhoan dk = new DangKiTaiKhoan();
    			new SuKienDangKiTK(dk);
    			dk.setVisible(true);
    			view.setVisible(false);
    		}
		});
    }
}
