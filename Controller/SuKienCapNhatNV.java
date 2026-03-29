package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

import Model.NhanVien;
import View.GiaoDienCapNhatNV;

public class SuKienCapNhatNV {
private GiaoDienCapNhatNV capnhat;
private Dao.KetNoiSuKienNV capnhatnv = new Dao.KetNoiSuKienNV();
private SuKienQLNV quanli;
public SuKienCapNhatNV(GiaoDienCapNhatNV cn,SuKienQLNV quanLi) {
	quanli = quanLi;
	capnhat = cn;
	SuKienKTIDNV();
	LayLinkAnh();
	CapNhatNV();
}

public void CapNhatNV() {
	capnhat.getXacnhan().addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			NhanVien nhanvien = TaoDoiTuongNV();
			String idnv = capnhat.getId().getText();
			capnhatnv.CapNhatNV(nhanvien, idnv);
			quanli.XoaBang();
			quanli.HienThiDSNV();	
		}
	});
}
public void SuKienKTIDNV() {
	capnhat.getId().addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			String idnv = capnhat.getId().getText();
			NhanVien nv = capnhatnv.KiemTraNV(idnv,"IDNV");
			if(nv!=null) {
				capnhat.getId().setText(nv.getIDNV());
				capnhat.getId().setEditable(false);
				capnhat.getTen().setText(nv.getTENNV());
				capnhat.getEmail().setText(nv.getEMAIL());
				capnhat.getSdt().setText(nv.getSDT());
				capnhat.getMatkhau().setText(nv.getMATKHAU());
				capnhat.getDiachi().setText(nv.getDIACHI());
				capnhat.getLink().setText(nv.getHINHANH());
				capnhat.getShowHinhAnh().setIcon(new ImageIcon(capnhat.getLink().getText()));
			}else {
				JOptionPane.showMessageDialog(null,"Không có nhân viên nào.");
			}
		}
	});
}

public void LayLinkAnh() {
	capnhat.getBrowse().addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			JFileChooser chonfile = new JFileChooser();
			chonfile.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter( "jpg", "png"));
			int kiemtra = chonfile.showOpenDialog(null);
			if(kiemtra == JFileChooser.APPROVE_OPTION) {
				File file = chonfile.getSelectedFile();
				capnhat.getLink().setText(file.getAbsolutePath());
				capnhat.getShowHinhAnh().setIcon(new ImageIcon(capnhat.getLink().getText()));
			}
		}
	});
}


public boolean KiemTraSDT(String sdt) {
	return sdt.matches("^0\\d{9}$");
}


public NhanVien TaoDoiTuongNV() {
	NhanVien nv= new NhanVien();
	String sdt = capnhat.getSdt().getText();
	if(KiemTraSDT(sdt)) {
	String id = capnhat.getId().getText();
	String ten = capnhat.getTen().getText();
    String email = capnhat.getEmail().getText();
    String pass= capnhat.getMatkhau().getText();
    String diachi = capnhat.getDiachi().getText();
    String link = capnhat.getLink().getText();
    nv = new NhanVien(id,ten,sdt,email,diachi,link,pass);
	}else
	JOptionPane.showMessageDialog(null,"Kiểm tra số điện thoại!");
    return nv;
}
}
