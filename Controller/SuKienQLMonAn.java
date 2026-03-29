package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import Model.MonAn;
import View.GiaoDienQLMonAn;

public class SuKienQLMonAn {
	private GiaoDienQLMonAn quanli;
	private Dao.KetNoiMonAn KetNoiMonAn = new Dao.KetNoiMonAn();
	public SuKienQLMonAn(GiaoDienQLMonAn ql) {
		quanli = ql;
		TimKiem();
		HienThiDsMonAn();
		SuKienThemMA();
		SuKienCapNhatMA();
		SuKienXoaMA();
		SuKienChonLink();
		
	}
	
	public void TimKiem() {
		quanli.timkiem.getDocument().addDocumentListener(new DocumentListener() {
			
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
		String text = quanli.timkiem.getText().trim(); // loại bỏ khoảng trắng đầu/cuối
		List<MonAn> monan = KetNoiMonAn.timKiem(text);
        
		if(!text.isEmpty()) {
			quanli.model.setRowCount(0);
		for(MonAn ma : monan) {
			quanli.model.addRow(new Object[] {
					ma.getIDMA(),
					ma.getTenMonAn(),
					ma.getDonGia(),
					ma.getHinhAnh()
			});
		}
		}else{
			quanli.model.setRowCount(0);
			List<MonAn> dsma = KetNoiMonAn.layTatCaDsMonAn();
			for(MonAn tatca : dsma) {
				quanli.model.addRow(new Object[] {
						tatca.getIDMA(),
						tatca.getTenMonAn(),
						tatca.getDonGia(),
						tatca.getHinhAnh()
				});
			}
		}

	}
	
	public void SuKienThemMA() {
		quanli.themma.addMouseListener(new MouseAdapter() {
			public void mouseClicked (MouseEvent e) {
				MonAn ma = TaoMonAn();
				
					KetNoiMonAn.LuuMonAn(ma);
					HienThiDsMonAn();
				
			}
		});
	}
	
	public void SuKienCapNhatMA() {
		quanli.xoama.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				MonAn ma = TaoMonAn();
		KetNoiMonAn.CapNhatMonAN(ma);
		HienThiDsMonAn();
			}
		});
	}
	
    public void SuKienXoaMA() {
    	quanli.table.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
			
			@Override
			public void valueChanged(ListSelectionEvent e) {
				
				int giatri = quanli.table.getSelectedRow();
				if(giatri!=-1) {
					String idma = quanli.table.getValueAt(giatri,0).toString();
					KetNoiMonAn.XoaMATheoID(idma);
				}
				
			}
		});
    }
    
    public void SuKienXoaMonAn() {
    	
    }
	
    public void SuKienChonLink() {
    	quanli.brow.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				JFileChooser chonfile = new JFileChooser();
				chonfile.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter( "jpg", "png"));
				int kiemtra = chonfile.showOpenDialog(null);
				if(kiemtra == JFileChooser.APPROVE_OPTION) {
					File file = chonfile.getSelectedFile();
					quanli.khunghinhanh.setText(file.getAbsolutePath());
				}
				
			}
		});
    }
    
    public void HienThiDsMonAn() {
    	quanli.model.setRowCount(0);
		List<MonAn> dsma = KetNoiMonAn.layTatCaDsMonAn();
		for(MonAn tatca : dsma) {
			quanli.model.addRow(new Object[] {
					tatca.getIDMA(),
					tatca.getTenMonAn(),
					tatca.getDonGia(),
					tatca.getHinhAnh()
			});
		}
    }
    
	public MonAn TaoMonAn() {
		MonAn monan = new MonAn();
		monan.setIDMA(quanli.khungid.getText());
		monan.setTenMonAn(quanli.khungten.getText());
		double gia = Double.parseDouble(quanli.khunggiatien.getText());
		monan.setDonGia(gia);
		monan.setHinhAnh(quanli.khunghinhanh.getText());
		return monan;
	}
}
