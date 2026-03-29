package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import Model.HoaDon;

public class KetNoiHoaDon {

	
	public void LuuVaoBangHoaDon(HoaDon hoadon) {
		String query="INSERT INTO banghoadon(IDDATBAN,IDNV,TONGTIEN,NGAYLAP) VALUES(?,?,?,?)";
		try {
			Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setInt(1,hoadon.getIDDATBAN());
			st.setString(2, hoadon.getNHANVIEN());
			st.setDouble(3, hoadon.getTONGTIEN());
			st.setTimestamp(4, hoadon.getNGAYLAP());
			st.executeUpdate();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public String LayIDHD(int IDDATBAN) {
	    String IDHD = null;
	    String query = "SELECT IDHD FROM banghoadon WHERE IDDATBAN=?";
	    try {
	        Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        st.setInt(1, IDDATBAN);

	        ResultSet rs = st.executeQuery();
	        if (rs.next()) {
	            IDHD = rs.getString("IDHD");
	        }
	        rs.close();
	        st.close();
	        con.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return IDHD;
	}

	
	public String LayTen(int IDDATBAN) {
	    String IDHD = null;
	    String query = "SELECT IDNV FROM banghoadon WHERE IDDATBAN=?";
	    try {
	        Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        st.setInt(1, IDDATBAN);

	        ResultSet rs = st.executeQuery();
	        if (rs.next()) {
	            IDHD = rs.getString("IDNV");
	        }
	        rs.close();
	        st.close();
	        con.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return IDHD;
	}
	
	public double LayTongTien(String n) {
		String query="SELECT TONGTIEN FROM banghoadon WHERE YEAR(NGAYLAP)=?";
		double doanhthu = 0;
		try {
			 Connection con = KetNoiDatabase.LayKetNoi();
		        PreparedStatement st = con.prepareStatement(query);
		        st.setInt(1, Integer.parseInt(n));
		        ResultSet rs = st.executeQuery();
		        while(rs.next()) {
		        	doanhthu += rs.getDouble("TONGTIEN");
		        }
		} catch (Exception e) {
			e.printStackTrace();
		}
		return doanhthu;
	}
}
