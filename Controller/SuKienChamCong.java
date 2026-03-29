package Controller;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;

import javax.swing.JOptionPane;

import Model.PhanCong;
import View.GiaoDienChamCongVaNhanNV;

public class SuKienChamCong {
private GiaoDienChamCongVaNhanNV chamcong;
private Timestamp giovao;
private Dao.KetNoiSuKienNV KetNoiNV = new Dao.KetNoiSuKienNV();
public SuKienChamCong(GiaoDienChamCongVaNhanNV cc) {
	this.chamcong = cc;
	HienThiDSPhanCong();
	setTime();
	chamcong.getChamcongvao().addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			LocalDateTime hientai = LocalDateTime.now();
			Timestamp tgvao = Timestamp.valueOf(hientai);
			giovao = tgvao;
			JOptionPane.showMessageDialog(null,"Chấm công vào thành công.");
		}
	});
	
	chamcong.getChamcongra().addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			  Timestamp tgra = Timestamp.valueOf(LocalDateTime.now());
			    long millis = tgra.getTime() - giovao.getTime();
			    int sogio = (int)(millis / (1000 * 60 * 60)); // giờ

			    String IDNV = KetNoiNV.KiemTraNV(chamcong.getTenNV(), "TENNV").getIDNV();
			    KetNoiNV.ChamCongNhanVien(IDNV, giovao, tgra, sogio);
			    }
	});
}


public void setTime() {
	new Thread(new Runnable() {
		
		@Override
		public void run() {
			while (true) {
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				Date date = new Date();
				SimpleDateFormat tf = new SimpleDateFormat("h:mm:ss aa");
				SimpleDateFormat df = new SimpleDateFormat("dd-MM-yyyy");
				String time = tf.format(date);
				
				chamcong.getGio().setText(time.split(" ")[0]+" "+time.split(" ")[1]);
				chamcong.getNgay().setText(df.format(date));
			}
		}
	}).start();
}

public void HienThiDSPhanCong() {
    KetNoiNV.LayDsPhanCong().stream()
        .forEach(pc -> chamcong.getModel().addRow(new Object[] {
            pc.getIDNV(),
            pc.getNGAYLAM(),
            pc.getCALAMVIEC(),
            pc.getKHULAMVIEC()
        }));
}

}
