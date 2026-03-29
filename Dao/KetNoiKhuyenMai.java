package Dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import Model.KhuyenMai;

public class KetNoiKhuyenMai {

	public void TaoKMMoi(KhuyenMai km) {
		String query="INSERT INTO khuyenmai_hoadon(IDKM,PHANTRAM,NGAYBATDAU,NGAYKETTHUC,TENKM) VALUES(?,?,?,?,?)";
		try {
			 Connection con = KetNoiDatabase.LayKetNoi();
		     PreparedStatement st = con.prepareStatement(query);
		     st.setString(1,km.getIDKM());
		     st.setString(5,km.getTENKM());
		     st.setDouble(2,km.getPHANTRAM());
		     st.setDate(3, km.getNGAYBATDAU());
		     st.setDate(4, km.getNGAYKETTHUC());
		     st.executeUpdate();
		     st.close();
		     KetNoiDatabase.NgatKetNoi(con);
		     JOptionPane.showMessageDialog(null,"Tạo khuyến mãi thành công");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public List<KhuyenMai> LaydsKm() {
		List<KhuyenMai> km = new ArrayList<>();
		String query="SELECT * FROM khuyenmai_hoadon";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
		     PreparedStatement st = con.prepareStatement(query);
		     ResultSet rs= st.executeQuery();
		     while(rs.next()) {
		    	 KhuyenMai khuyenmai = new KhuyenMai(rs.getString("IDKM"),rs.getString("TENKM"),rs.getDouble("PHANTRAM"),
		    			 rs.getDate("NGAYBATDAU"),rs.getDate("NGAYKETTHUC"),rs.getString("TRANGTHAI"));
		    	 km.add(khuyenmai);
		     }
		     con.close();
		     KetNoiDatabase.NgatKetNoi(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return km;
	}
	
	public void CapNhatTrangThai(String trangthai,String idkm) {
		String query="UPDATE khuyenmai_hoadon SET TRANGTHAI=? WHERE IDKM=?";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
		     PreparedStatement st = con.prepareStatement(query);
		     st.setString(1, trangthai);
		     st.setString(2,idkm);
		     st.executeUpdate();
		     st.close();
		     KetNoiDatabase.NgatKetNoi(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public Date LayNgay(String tenngay,String id) {
		String query ="SELECT "+tenngay+" FROM khuyenmai_hoadon WHERE IDKM=?";
		Date Ngay = null;
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
		     PreparedStatement st = con.prepareStatement(query);
		     st.setString(1, id);
		     ResultSet rs= st.executeQuery();
		     if(rs.next()) {
		    	 Ngay = rs.getDate(tenngay);
		     }
		     st.close();
		     KetNoiDatabase.NgatKetNoi(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return Ngay;
	}
	
	public void CapNhatKM(KhuyenMai km,String idkm) {
		String query="UPDATE khuyenmai_hoadon SET IDKM=?,PHANTRAM=?,NGAYBATDAU=?,NGAYKETTHUC=?,TENKM=?,TRANGTHAI=? WHERE IDKM=?";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
		     PreparedStatement st = con.prepareStatement(query);
		     st.setString(1,km.getIDKM());
		     st.setString(5,km.getTENKM());
		     st.setDouble(2,km.getPHANTRAM());
		     st.setDate(3, km.getNGAYBATDAU());
		     st.setDate(4, km.getNGAYKETTHUC());
		     st.setString(6,km.getTRANGTHAI());
		     st.setString(7,km.getIDKM());
		     st.executeUpdate();
		     st.close();
		     KetNoiDatabase.NgatKetNoi(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void XoaKM(String id) {
		String query="DELETE FROM khuyenmai_hoadon WHERE IDKM=?";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
		     PreparedStatement st = con.prepareStatement(query);
		     st.setString(1, id);
		     st.executeUpdate();
		     con.close();
		     JOptionPane.showMessageDialog(null,"Xoá khuyến mãi thành công");
		     KetNoiDatabase.NgatKetNoi(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public List<KhuyenMai> TimKiemTheoTen(String tenkm) {
		List<KhuyenMai> km = new ArrayList<KhuyenMai>();
		String query="SELECT * FROM khuyenmai_hoadon WHERE TENKM LIKE ?";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
		     PreparedStatement st = con.prepareStatement(query);
		     st.setString(1, "%" + tenkm + "%");
		     ResultSet rs= st.executeQuery();
		     while(rs.next()) {
		    	 KhuyenMai khuyenmai = new KhuyenMai(rs.getString("IDKM"),rs.getString("TENKM"),rs.getDouble("PHANTRAM"),
		    			 rs.getDate("NGAYBATDAU"),rs.getDate("NGAYKETTHUC"),rs.getString("TRANGTHAI"));
		    	 km.add(khuyenmai);
		     }
		} catch (Exception e) {
			e.printStackTrace();
		}
	    return km;
	}
}
