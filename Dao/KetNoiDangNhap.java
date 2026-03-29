package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.chrono.JapaneseChronology;

import javax.swing.JOptionPane;

import org.mindrot.jbcrypt.BCrypt;

import Model.NhanVien;
import Model.QuanLi;

public class KetNoiDangNhap {

	
	public boolean KiemTraEmailVaMatKhau(String email, String matkhau, String ten) {
	    boolean kt = false;
	    String query = "SELECT EMAIL, MATKHAU FROM " + ten;
	    try {
	        Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        ResultSet rs = st.executeQuery();
	        while (rs.next()) {
	            if (rs.getString("EMAIL").equals(email)
	                && BCrypt.checkpw(matkhau, rs.getString("MATKHAU"))) {
	                kt = true;
	            }
	        }
	        KetNoiDatabase.NgatKetNoi(con);
	        con.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return kt;
	}

	
	public NhanVien TruyVanTenNV(String email) {
		NhanVien ten =null;
		String query = "SELECT * FROM nhanvien WHERE EMAIL=?";
		try {
			Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1,email);
			ResultSet rs=st.executeQuery();
			if(rs.next()) {
				ten = new NhanVien(
					    rs.getString("IDNV"),
					    rs.getString("TENNV"),
					    rs.getString("SDT"),
					    rs.getString("EMAIL"),
					    rs.getString("DIACHI"),
					    rs.getString("HINHANH"),
					    rs.getString("MATKHAU")
					);
			}
			KetNoiDatabase.NgatKetNoi(con);
			 con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ten;
	}
	
	public QuanLi TruyVanTenQL(String email) {
		QuanLi ql = null;
		String query="SELECT * FROM quanly WHERE EMAIL=?";
		try {
			Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1, email);
			ResultSet rs= st.executeQuery();
			if(rs.next()) {
				ql = new QuanLi(rs.getString("IDQL"),rs.getString("TENQL"),rs.getString("SDT"),
						rs.getString("EMAIL"),rs.getString("MATKHAU"));
			}
			con.close();
			KetNoiDatabase.NgatKetNoi(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ql;
	}	

	public void DangKiTaiKhoan(NhanVien nhanvien) {
		String q= "INSERT INTO nhanvien(IDNV,TENNV,SDT,EMAIL,DIACHI,MATKHAU) VALUES(?,?,?,?,?,?)";
		try {
			Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(q);
			st.setString(1, nhanvien.getIDNV());
			st.setString(2, nhanvien.getTENNV());
			st.setString(3, nhanvien.getSDT());
			st.setString(4, nhanvien.getEMAIL());
			st.setString(5, nhanvien.getDIACHI());
			st.setString(6, nhanvien.getMATKHAU());
			st.executeUpdate();
			JOptionPane.showMessageDialog(null,"Đăng kí tài khoản thành công");
			st.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
