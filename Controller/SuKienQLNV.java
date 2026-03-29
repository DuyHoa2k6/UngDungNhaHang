package Controller;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ListSelectionModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import Model.NhanVien;
import View.GiaoDienCapNhatNV;
import View.GiaoDienPhanCong;
import View.GiaoDienQLNV;
import View.GiaoDienQLTinhLuong;
import View.GiaoDienThemNV;

public class SuKienQLNV {
private GiaoDienQLNV quanli;
private List<String> dsidnv = new ArrayList<>();
private Dao.KetNoiSuKienNV KetNoiNhanVien = new Dao.KetNoiSuKienNV();
private String ten,idnv;
public SuKienQLNV(GiaoDienQLNV ql) {
	quanli = ql;
	ThemNhanVien();
	CapNhatNV();
	HienThiDSNV();
	LayIDNV();
	SukienXoa();
	SuKienPhanCongCV();
	SuKienTimKiem();
	SuKienTinhLuong();
}
public void ThemNhanVien() {
	quanli.getThemnv().addMouseListener(new MouseAdapter() {
		public void mouseClicked(MouseEvent e) {
			GiaoDienThemNV themnv = new GiaoDienThemNV();
			themnv.setVisible(true);
			new SuKienThemNV(themnv,SuKienQLNV.this);
		}
	});
}

public void CapNhatNV() {
	quanli.getCapnhat().addMouseListener(new MouseAdapter() {
		public void mouseClicked(MouseEvent e) {
			GiaoDienCapNhatNV capnhat = new GiaoDienCapNhatNV();
			capnhat.setVisible(true);
			new SuKienCapNhatNV(capnhat,SuKienQLNV.this);
		}
	});
}
public void TimKiem() {
	quanli.getTimkiem().setDocument(null);
}
public void HienThiDSNV() {
	for(NhanVien nv : KetNoiNhanVien.HienThiDSNV()) {
		quanli.getModel().addRow(new Object[] {
				nv.getIDNV(),
				nv.getTENNV(),
				nv.getSDT(),
				nv.getEMAIL(),
				nv.getDIACHI(),
				nv.getMATKHAU()
		});
	}
}
public void XoaBang() {
	quanli.getModel().setRowCount(0);
}

public void LayIDNV() {
	quanli.getTable().getSelectionModel().addListSelectionListener(new ListSelectionListener() {
		
		@Override
		public void valueChanged(ListSelectionEvent e) {

					if(!e.getValueIsAdjusting()) {
					int hang = quanli.getTable().getSelectedRow();
					if(hang!=-1) {
						idnv = quanli.getTable().getValueAt(hang, 0).toString();
						ten = quanli.getTable().getValueAt(hang, 1).toString();
						dsidnv.add(idnv);
					}
					}	
		}
	});
	}  

public void SukienXoa() {
	quanli.getXoanv().addMouseListener(new MouseAdapter() {
		public void mouseClicked(MouseEvent e) {
			KetNoiNhanVien.XoaNhanVien(dsidnv);
			XoaBang();
			HienThiDSNV();
		}
	});
}

public void SuKienPhanCongCV() {
    quanli.getPhancong().addMouseListener(new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {	
            GiaoDienPhanCong phancong = new GiaoDienPhanCong(ten, idnv, KetNoiNhanVien.TruyVanLinkAnh(idnv));
            new SuKienPhanCong(phancong);
            phancong.setVisible(true);
        }
    });
}


public void SuKienTimKiem() {
	quanli.getTimkiem().getDocument().addDocumentListener(new DocumentListener() {
		
		@Override
		public void removeUpdate(DocumentEvent e) {
			// TODO Auto-generated method stub
			TimKiemNV();
			
		}
		
		@Override
		public void insertUpdate(DocumentEvent e) {
			// TODO Auto-generated method stub
			TimKiemNV();
		}
		
		@Override
		public void changedUpdate(DocumentEvent e) {
			// TODO Auto-generated method stub
			TimKiemNV();
		}
	});
}

public void TimKiemNV() {
	String text = quanli.getTimkiem().getText().trim(); // loại bỏ khoảng trắng đầu/cuối
	NhanVien nv = KetNoiNhanVien.TimKiemNVTheoKT(text, "TENNV");

	if (!text.isEmpty() && nv != null) {
		quanli.getModel().setRowCount(0);
		quanli.getModel().addRow(new Object[] {
				nv.getIDNV(),
				nv.getTENNV(),
				nv.getSDT(),
				nv.getEMAIL(),
				nv.getDIACHI(),
				nv.getMATKHAU()
		});
	} else if (text.isEmpty()) {
		quanli.getModel().setRowCount(0);
		for (NhanVien dsnv : KetNoiNhanVien.HienThiDSNV()) {
			quanli.getModel().addRow(new Object[] {
					dsnv.getIDNV(),
					dsnv.getTENNV(),
					dsnv.getSDT(),
					dsnv.getEMAIL(),
					dsnv.getDIACHI(),
					dsnv.getMATKHAU()
			});
		}
	}
}

public void SuKienTinhLuong() {
	quanli.getChamcong().addMouseListener(new MouseAdapter() {
		public void mouseClicked (MouseEvent e) {
			GiaoDienQLTinhLuong tiluong = new GiaoDienQLTinhLuong();
			new SuKienTinhLuong(tiluong);
			tiluong.setVisible(true);
		}
	});
}
}
