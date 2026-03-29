package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import Model.DatBan;
import View.ChuyenMonAn;
import View.GiaoDienDatBan;
import View.GiaoDienDatMon;

public class SuKienChuyenBan {
private ChuyenMonAn chuyenmon;
private Dao.KetNoiBan1 KetNoiBan = new Dao.KetNoiBan1();
private String luachon;
private GiaoDienDatBan Datban;
private SuKienDatBan Sukien;
public SuKienChuyenBan(ChuyenMonAn monan,GiaoDienDatBan datban,SuKienDatBan sukien) {
	chuyenmon = monan;
	Datban = datban;
	Sukien = sukien;
	SuKienHienDS();
	SuKienXacNhan();
}


public void SuKienHienDS() {
	chuyenmon.getIDBANTRONG().setBounds(178, 7, 100, 31);
	
	chuyenmon.getIDBANTRONG().addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			chuyenmon.getContentPane().remove(chuyenmon.getThongtin());
			luachon =String.valueOf(chuyenmon.getIDBANTRONG().getSelectedItem());
			chuyenmon.setThongtin(chuyenmon.getSukien().taoPanelBan(luachon,"C:\\java\\DACS1\\src\\hinhanh\\table.png","#eae2b7"));
			chuyenmon.getThongtin().setBounds(168, 106, 208, 177);
			chuyenmon.add(chuyenmon.getThongtin());
			chuyenmon.getContentPane().revalidate();
			chuyenmon.getContentPane().repaint();
		}
		
	});
	chuyenmon.getContentPane().add(chuyenmon.getIDBANTRONG());
}

public void SuKienXacNhan() {
	chuyenmon.getXacnhan().addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			KetNoiBan.CapNhatThongTinBan(luachon,chuyenmon.getIDBANCU());
			Datban.getModel().setRowCount(0);
			
			for(DatBan db : KetNoiBan.LayDsBanDaDuocDat()) {
				Datban.getModel().addRow(new Object[] {
						db.getIDDATBAN(),
						db.getIDBAN(),
						db.getThoiGian()
				});
			}
			Sukien.KiemTraDsDatBan(KetNoiBan.Layidban(),KetNoiBan.Layiddatban());
			System.out.println("Phan giao sau cập nhật: " + Sukien.getPhangiao());
            System.out.println("Phan thua sau cập nhật: " + Sukien.getPhanthua());
			Sukien.SuKienLayDsBan(Datban.getkhuA(),KetNoiBan.LayDsBan("A"));
			Sukien.SuKienLayDsBan(Datban.getkhuB(),KetNoiBan.LayDsBan("B"));
			Sukien.SuKienLayDsBan(Datban.getkhuC(),KetNoiBan.LayDsBan("C"));
			JOptionPane.showMessageDialog(null,"Chuyển bàn thành công!");
			
		}
	});
}
}
