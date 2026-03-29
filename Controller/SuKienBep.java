package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import View.GiaoDienBep;
import View.GiaoDienDatMon;

public class SuKienBep {
private GiaoDienBep giaodien;
private Dao.KetNoiMonAn monan = new Dao.KetNoiMonAn();
private int dongDuocChon = -1;
private Dao.KetNoiDangNhap ketnoidangnhap = new Dao.KetNoiDangNhap();
public SuKienBep(GiaoDienBep gd) {
	giaodien = gd;
	SuKienChonIDBAN();
	ChonDeThayDoiTrangThai();
	SuKienXoaGoiMon();
	SuKienGuiThongTinMon();

}

public void SuKienChonIDBAN() {
	giaodien.getDsidban().addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			giaodien.getDfTable().setRowCount(0);
			giaodien.showMonTheoIDBan(monan.LayDSMonAnDaGoi(monan.TruyCapIDDATBANMoi(String.valueOf(giaodien.getDsidban().getSelectedItem()))));
			
		}
	});
}

public void ChonDeThayDoiTrangThai() {
    giaodien.getTable().getSelectionModel().addListSelectionListener(event -> {
        if (!event.getValueIsAdjusting() && giaodien.getTable().getSelectedRow() != -1) {
            int chon = giaodien.getTable().getSelectedRow();
            
            String tinhTrangHienTai = String.valueOf(giaodien.getTable().getValueAt(chon, 5));
           
            if (tinhTrangHienTai.equals("Chưa xác nhận")) {
                String trangThaiMoi = String.valueOf(giaodien.getTinhtrangmon().getSelectedItem());
                giaodien.getDfTable().setValueAt(trangThaiMoi, chon, 5);
                String IDMA = String.valueOf(giaodien.getTable().getValueAt(chon, 0));
                int iddatban = monan.TruyCapIDDATBANMoi((String) giaodien.getDsidban().getSelectedItem());
                monan.CapNhat(iddatban, IDMA, trangThaiMoi,"TINHTRANG");
              
            }
        }
    });
}

public void SuKienXoaGoiMon() {
	giaodien.getXoamon().addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
        if ( giaodien.getTable().getSelectedRow() != -1) {
            int chon = giaodien.getTable().getSelectedRow();
            
            String tinhTrangHienTai = String.valueOf(giaodien.getTable().getValueAt(chon, 5));
            if(tinhTrangHienTai.equals("Chưa xác nhận")) {
            	giaodien.getDfTable().removeRow(chon);
            	
            	 String IDMA = String.valueOf(giaodien.getTable().getValueAt(chon, 0));
            	 System.out.println(IDMA);
                 int iddatban = monan.TruyCapIDDATBANMoi((String) giaodien.getDsidban().getSelectedItem());
                 System.out.println(iddatban);
                 monan.XoaGoiMonAn(iddatban, IDMA);
            }else {
            	JOptionPane.showMessageDialog(null,"Không thể xóa!");
            }
        }		
		}
	});
   
}

public void SuKienGuiThongTinMon() {
	
	giaodien.getTable().getSelectionModel().addListSelectionListener(event -> {
        if (!event.getValueIsAdjusting() && giaodien.getTable().getSelectedRow() != -1) {
            dongDuocChon = giaodien.getTable().getSelectedRow(); 
        }
    });
	
    giaodien.getXacnhan().addActionListener(e -> {
        if (dongDuocChon != -1) {
            String thongtinbep = giaodien.getGhichu().getText();
            String IDMA = String.valueOf(giaodien.getTable().getValueAt(dongDuocChon, 0));
            int iddatban = monan.TruyCapIDDATBANMoi((String) giaodien.getDsidban().getSelectedItem());
            monan.CapNhat(iddatban, IDMA, thongtinbep, "THONGTINBEP");
            giaodien.getGhichu().setText("");
        } else {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn món ăn cần cập nhật!");
        }
    });
}

}


