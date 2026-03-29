package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import Model.ChamCongNV;
import View.GiaoDienQLTinhLuong;

public class SuKienTinhLuong {
private GiaoDienQLTinhLuong Tinhluong;
private Dao.KetNoiSuKienNV KetNoiTinhLuong = new Dao.KetNoiSuKienNV();
private double giatien =0;
public SuKienTinhLuong(GiaoDienQLTinhLuong tl) {
	Tinhluong=tl;
    CapNhatBangLuong();
	
	
}	
public void CapNhatBangLuong() {
    
    Tinhluong.comboBox.addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			Tinhluong.model1.setRowCount(0); // Xóa dữ liệu cũ
			String luachon = Tinhluong.comboBox.getSelectedItem().toString();
			List<String> id = KetNoiTinhLuong.LayDsIDNV(luachon);
			double tongAllLuong = 0;
			for (String idnv : id) {
			    int tongsoluonggio = KetNoiTinhLuong.TinhTongGioLam(idnv);
			    double tongtien = tongsoluonggio * 18.0;
			    tongAllLuong += tongtien;

			    String ten = KetNoiTinhLuong.TruyVanTen(idnv);
			    Tinhluong.model1.addRow(new Object[] {
			        idnv, ten, tongsoluonggio, tongtien
			    });
			}

			// Hiển thị tổng tiền
			if (tongAllLuong == 0) {
			    Tinhluong.tongtienluong.setText("0");
			} else {
			    Tinhluong.tongtienluong.setText(String.format("%.2f", tongAllLuong));
			}
			
            Tinhluong.model.setRowCount(0);
            KetNoiTinhLuong.LaydsChamCong(luachon).stream()
            .forEach(nv -> Tinhluong.model.addRow(new Object[] {
                nv.getIDNV(),
                nv.getTGVAO(),
                nv.getTGRA(),
                nv.getSOGIO()
            }));
		}
	});
    
}
}
