package Controller;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import Model.KhuyenMai;
import View.GiaoDienKhuyenMai;

public class SuKienThemKhuyenMai {
private GiaoDienKhuyenMai khuyenmai;
private String id;
private java.sql.Date NgayHienTai = java.sql.Date.valueOf(LocalDate.now());
private Dao.KetNoiKhuyenMai KetNoiKM = new Dao.KetNoiKhuyenMai();
	public SuKienThemKhuyenMai(GiaoDienKhuyenMai km) {
		khuyenmai = km;
		SuKienThemKM();
		SuKienCapNhat();
		HienThiDsKhuyenMai();
		KiemtraNgay();
		SuKienChon();
		SuKienCapNhat();
		XoaKM();
		SuKienTimKiem();
	}
	
	public void SuKienThemKM() {
		khuyenmai.getThemkm().addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				KhuyenMai km = HamTaoDoiTuongKM();
				KetNoiKM.TaoKMMoi(km);
				KiemtraNgay();
				hienthilai();
			}
		});
	}
	
	public void SuKienCapNhat() {
		khuyenmai.getCapnhatkm().addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				KhuyenMai km = HamTaoDoiTuongKM();
				KetNoiKM.CapNhatKM(km, khuyenmai.getMakm().getText());
				KiemtraNgay();
				hienthilai();
			}
		});
	}

	
	public void HienThiDsKhuyenMai() {
		khuyenmai.getModel().setRowCount(0);
		KetNoiKM.LaydsKm().stream()
	    .forEach(km -> khuyenmai.getModel().addRow(new Object[] {
	        km.getIDKM(),
	        km.getTENKM(),
	        km.getPHANTRAM(),
	        km.getNGAYBATDAU(),
	        km.getNGAYKETTHUC(),
	        km.getTRANGTHAI()
	    }));
	}
	
	public void KiemtraNgay() {
	    for (KhuyenMai id : KetNoiKM.LaydsKm()) {
	        java.sql.Date ngaybd = KetNoiKM.LayNgay("NGAYBATDAU", id.getIDKM());
	        java.sql.Date ngaykt = KetNoiKM.LayNgay("NGAYKETTHUC", id.getIDKM());
	 
	        if (NgayHienTai.after(ngaykt)) {
	            KetNoiKM.CapNhatTrangThai("Đã hết hạn",id.getIDKM());
	            HienThiDsKhuyenMai();
	        } else {
	            KetNoiKM.CapNhatTrangThai("Còn sử dụng", id.getIDKM());
	            HienThiDsKhuyenMai();
	           
	        }
	    }
	}

	public void SuKienChon() {
		khuyenmai.getTable().getSelectionModel().addListSelectionListener(new ListSelectionListener() {
			
			@Override
			public void valueChanged(ListSelectionEvent e) {
			    if(!e.getValueIsAdjusting()) {
			    	int hang = khuyenmai.getTable().getSelectedRow();
			    	if(hang!=-1) {
			    		String idkm = khuyenmai.getTable().getValueAt(hang, 0).toString();
			    		id = idkm;
			    		String tenkm = khuyenmai.getTable().getValueAt(hang, 1).toString();
			    		String giam = khuyenmai.getTable().getValueAt(hang, 2).toString();
			    		String ngaybd = khuyenmai.getTable().getValueAt(hang, 3).toString();
			    		String ngaykt = khuyenmai.getTable().getValueAt(hang, 4).toString();

			    		khuyenmai.getMakm().setText(idkm);
			    		khuyenmai.getTenkm().setText(tenkm);
			    		khuyenmai.getPhantram().setText(giam);

			    		try {
			    		    // Định dạng ngày theo đúng định dạng trong bảng (ví dụ: yyyy-MM-dd)
			    		    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			    		    Date dateBD = sdf.parse(ngaybd);
			    		    Date dateKT = sdf.parse(ngaykt);

			    		    khuyenmai.getNgaybatdau().setDate(dateBD);
			    		    khuyenmai.getNgayketthuc().setDate(dateKT);
			    		} catch (Exception ez) {
			    		    ez.printStackTrace();
			    		} 
			    	}
			    }
				
			}
		});
	}
	
	public void XoaKM() {
		khuyenmai.getXoakm().addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				KetNoiKM.XoaKM(id);
		       HienThiDsKhuyenMai();
		       hienthilai();
			}
		});
	}
	
	public void hienthilai() {
		khuyenmai.getMakm().setText("");
		khuyenmai.getTenkm().setText("");
		khuyenmai.getPhantram().setText("");
		khuyenmai.getNgaybatdau().setDate(null);
		khuyenmai.getNgayketthuc().setDate(null);
	}
	
	
	public void SuKienTimKiem() {
		khuyenmai.getTimkiem().getDocument().addDocumentListener(new DocumentListener() {
			
			@Override
			public void removeUpdate(DocumentEvent e) {
				// TODO Auto-generated method stub
				TimKiem();
			}
			
			@Override
			public void insertUpdate(DocumentEvent e) {
				// TODO Auto-generated method stub
				TimKiem();
			}
			
			@Override
			public void changedUpdate(DocumentEvent e) {
				// TODO Auto-generated method stub
				TimKiem();
			}
		});
	}
	
	public void TimKiem() {
		if(khuyenmai.getTimkiem().getText().isEmpty()) {
			HienThiDsKhuyenMai();
		}else {
			List<KhuyenMai> km = new ArrayList<>();
			km = KetNoiKM.TimKiemTheoTen(khuyenmai.getTimkiem().getText().trim());
			khuyenmai.getModel().setRowCount(0);
			for(KhuyenMai km1 : km) {
				khuyenmai.getModel().addRow(new Object[] {
						km1.getIDKM(),
						km1.getTENKM(),
						km1.getPHANTRAM(),
						km1.getNGAYBATDAU(),
						km1.getNGAYKETTHUC(),
						km1.getTRANGTHAI()
				});
			}
		}
	}
	
	public KhuyenMai HamTaoDoiTuongKM() {
		KhuyenMai km = new KhuyenMai();
		km.setIDKM(khuyenmai.getMakm().getText());
		km.setTENKM(khuyenmai.getTenkm().getText().trim());
		km.setPHANTRAM(Double.parseDouble(khuyenmai.getPhantram().getText()));
		java.util.Date ngaybd = khuyenmai.getNgaybatdau().getDate();
		java.util.Date ngaykt = khuyenmai.getNgayketthuc().getDate();
		java.sql.Date sqlDate1 = new java.sql.Date(ngaybd.getTime());
		java.sql.Date sqlDate2 = new java.sql.Date(ngaykt.getTime());
		km.setNGAYBATDAU(sqlDate1);
		km.setNGAYKETTHUC(sqlDate2);
		return km;
	}
}
