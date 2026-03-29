package Dao;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.swing.JOptionPane;

import Model.ChamCongNV;
import Model.NhanVien;
import Model.PhanCong;

public class KetNoiSuKienNV {

	public void ThemNVMoi(NhanVien nv) {
		String them = "INSERT INTO nhanvien(IDNV,TENNV,SDT,EMAIL,DIACHI,HINHANH,MATKHAU) VALUES(?,?,?,?,?,?,?)";		
		try {
			Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(them);
			st.setString(1,nv.getIDNV());
			st.setString(2,nv.getTENNV());
			st.setString(3,nv.getSDT());
			st.setString(4,nv.getEMAIL());
			st.setString(5,nv.getDIACHI());
			st.setString(6,nv.getHINHANH());
			st.setString(7,nv.getMATKHAU());
			st.executeUpdate();
			con.close();
			KetNoiDatabase.NgatKetNoi(con);
			JOptionPane.showMessageDialog(null,"Thêm thành công nhân viên mới vào quán!");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void CapNhatNV(NhanVien nv, String IDNV) {
		String query ="UPDATE nhanvien SET IDNV=?,TENNV=?,SDT=?,EMAIL=?,DIACHI=?,HINHANH=?,MATKHAU=? WHERE IDNV=?";
		try {
			Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1,nv.getIDNV());
			st.setString(2,nv.getTENNV());
			st.setString(3,nv.getSDT());
			st.setString(4,nv.getEMAIL());
			st.setString(5,nv.getDIACHI());
			st.setString(6,nv.getHINHANH());
			st.setString(7,nv.getMATKHAU());
			st.setString(8, IDNV);
			st.executeUpdate();
			con.close();
			KetNoiDatabase.NgatKetNoi(con);
			JOptionPane.showMessageDialog(null,"Cập nhật thông tin thành công.");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public NhanVien KiemTraNV(String IDNV,String ten) {
	    NhanVien nv= null;
		String query="SELECT * FROM nhanvien WHERE "+ten+"=?";
		try {
			Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1, IDNV);
			ResultSet rs = st.executeQuery();
			if(rs.next()) {
				nv = new NhanVien(rs.getString("IDNV"),rs.getString("TENNV"),rs.getString("SDT")
						,rs.getString("EMAIL"),rs.getString("DIACHI"),rs.getString("HINHANH"),rs.getString("MATKHAU"));
			}
			con.close();
			KetNoiDatabase.NgatKetNoi(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return nv;	
	}
	
    public List<NhanVien> HienThiDSNV() {
    	List<NhanVien> dsnv = new ArrayList<>();
    	String query="SELECT * FROM nhanvien";
    	try {
    		Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			ResultSet rs = st.executeQuery();
			while(rs.next()) {
				NhanVien nv = new NhanVien(rs.getString("IDNV"),rs.getString("TENNV"),rs.getString("SDT")
						,rs.getString("EMAIL"),rs.getString("DIACHI"),rs.getString("HINHANH"),rs.getString("MATKHAU"));
				dsnv.add(nv);
			}
			con.close();
			KetNoiDatabase.NgatKetNoi(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
    	return dsnv;
    }
    
    public void XoaNhanVien(List<String>IDNV) {
    	String query="DELETE FROM nhanvien WHERE IDNV=?";
    	try {
    		Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			for(String id : IDNV) {
				st.setString(1, id);
				st.executeUpdate();
			}
			con.close();
			KetNoiDatabase.NgatKetNoi(con);
			JOptionPane.showMessageDialog(null,"Xóa nhân viên thành công!");
		} catch (Exception e) {
			e.printStackTrace();
		}
    }
    
    public String TruyVanLinkAnh(String IDNV) {
    	String query = "SELECT HINHANH FROM nhanvien WHERE IDNV=?";
    	String link = null;
    	try {
    		Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1,IDNV);
			ResultSet rs = st.executeQuery();
			if(rs.next()) {
				link = rs.getString("HINHANH");
			}
		st.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
    	return link;			
    }
    
    public NhanVien TimKiemNVTheoKT(String ID,String Ten) {
    	NhanVien nv= null;
		String query="SELECT * FROM nhanvien WHERE "+Ten+" LIKE? LIMIT 1";
		try {
			Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1, "%"+ID+"%");
			ResultSet rs = st.executeQuery();
			if(rs.next()) {
				nv = new NhanVien(rs.getString("IDNV"),rs.getString("TENNV"),rs.getString("SDT")
						,rs.getString("EMAIL"),rs.getString("DIACHI"),rs.getString("HINHANH"),rs.getString("MATKHAU"));
			}
			con.close();
			KetNoiDatabase.NgatKetNoi(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return nv;	
    }
    public void LuuPhanCongLV(PhanCong pc) {
    	String query="INSERT INTO phancong(IDNV,NGAYLAM,CALAMVIEC,KHULAMVIEC) VALUES(?,?,?,?)";
    	try {
    		Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1,pc.getIDNV());
			st.setString(2, pc.getNGAYLAM());
			st.setString(4,pc.getCALAMVIEC());
			st.setString(3, pc.getKHULAMVIEC());
			st.executeUpdate();
			JOptionPane.showMessageDialog(null,"Phân công thành công");
			st.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
    }
    
    public List<PhanCong> LayDsPhanCong(){
    	List<PhanCong> phancong = new ArrayList<PhanCong>();
    	String query="SELECT * FROM phancong";
    	try {
    		Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			ResultSet rs= st.executeQuery();
			while(rs.next()) {
				PhanCong pc= new PhanCong(rs.getString("IDNV"),rs.getString("NGAYLAM"),rs.getString("CALAMVIEC"),rs.getString("KHULAMVIEC"));
				phancong.add(pc);
			}
			con.close();
			KetNoiDatabase.NgatKetNoi(con);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
    	return phancong;
    }

    public void ChamCongNhanVien(String IDNV,Timestamp tgvao,Timestamp tgra,int sogio) {
    	String query = "INSERT INTO chamcong(IDNV,NGAYVAGIOVAO,NGAYVAGIORA,SOGIO) VALUES(?,?,?,?)";
    	try {
    		Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1, IDNV);
			st.setTimestamp(2, tgvao);
			st.setTimestamp(3, tgra);
			st.setInt(4, sogio);
			st.executeUpdate();
			st.close();
			KetNoiDatabase.NgatKetNoi(con);
			JOptionPane.showMessageDialog(null,"Chấm công ra thành công.");
		} catch (Exception e) {
			e.printStackTrace();
		}
    }
    public List<String> LayDsIDNV(String thang){
    	List<String> id = new ArrayList<String>();
    	String query = "SELECT DISTINCT IDNV FROM chamcong WHERE MONTH(NGAYRAVA)=?";
    	try {
    		Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setInt(1,Integer.parseInt(thang));
			ResultSet rs = st.executeQuery();
			
			while(rs.next()) {
				id.add(rs.getString("IDNV"));
			}
			st.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
    	return id;
    }
    
    public int TinhTongGioLam(String id) {
    	String query = "SELECT SOGIO FROM chamcong WHERE IDNV =?";
    	int tonggio = 0;
    	try {
    		Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1,id);
			ResultSet rs = st.executeQuery();
			while(rs.next()) {
				tonggio += rs.getInt("SOGIO");
			}
			st.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
    	return tonggio;
    }
    
    public List<ChamCongNV> LaydsChamCong(String thang){
    	List<ChamCongNV> chamcong = new ArrayList<ChamCongNV>();
    	String query="SELECT * FROM chamcong WHERE MONTH(NGAYRAVA) = ?";
    	try {
    		Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setInt(1, Integer.parseInt(thang));
			ResultSet rs= st.executeQuery();
			while(rs.next()) {
				ChamCongNV cc = new ChamCongNV(rs.getInt("IDCHAMCONG"), rs.getString("IDNV"),
	                    rs.getTimestamp("NGAYVAO"), rs.getTimestamp("NGAYRAVA"), rs.getInt("SOGIO"));
	            chamcong.add(cc);
			}
			st.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
    	return chamcong;
    } 
    
    public String TruyVanTen(String IDNV) {
    	String query = "SELECT TENNV FROM nhanvien WHERE IDNV=?";
    	String link = null;
    	try {
    		Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1,IDNV);
			ResultSet rs = st.executeQuery();
			if(rs.next()) {
				link = rs.getString("TENNV");
			}
		st.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
    	return link;			
    }
     
}
