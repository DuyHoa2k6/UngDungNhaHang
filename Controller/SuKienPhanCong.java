package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;

import Model.PhanCong;
import View.GiaoDienPhanCong;

public class SuKienPhanCong {
private GiaoDienPhanCong phancong;
private Dao.KetNoiSuKienNV pc = new Dao.KetNoiSuKienNV();
	public SuKienPhanCong(GiaoDienPhanCong pc) {
		phancong = pc;
		LuuVaoBangPhanCong();
		HienThiDSPhanCong();
	}
	
	
	public void LuuVaoBangPhanCong() {
		phancong.getPhancong().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				PhanCong PhanCong = new PhanCong();
				PhanCong.setIDNV(phancong.getIdnv());
			    PhanCong.setNGAYLAM(phancong.getNgaylam().getText());
				PhanCong.setCALAMVIEC(phancong.getKhu().getSelectedItem().toString());
				PhanCong.setKHULAMVIEC(phancong.getCalam().getSelectedItem().toString());
				pc.LuuPhanCongLV(PhanCong);
				HienThiDSPhanCong();
			}
		});
	}
	
	
	public void HienThiDSPhanCong() {
		phancong.getModel().setRowCount(0);
		for(PhanCong Phancong : pc.LayDsPhanCong()) {
			phancong.getModel().addRow(new Object[] {
					Phancong.getIDNV(),
					Phancong.getNGAYLAM(),
					Phancong.getCALAMVIEC(),
					Phancong.getKHULAMVIEC()
			});
		}
	}

}
