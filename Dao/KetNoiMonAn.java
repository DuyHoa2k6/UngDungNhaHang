package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import Model.GoiMonAn;
import Model.LichSuMonAn;
import Model.MonAn;


public class KetNoiMonAn {

	public List<MonAn> layDsMonAn(String ds) {
	    List<MonAn> dsMonAn = new ArrayList<>();
	    String query = "SELECT * FROM monan WHERE IDMA LIKE ?";
	    try (Connection con = KetNoiDatabase.LayKetNoi();
	         PreparedStatement st = con.prepareStatement(query)) {
	        
	        st.setString(1, "%" + ds + "%");
	        try (ResultSet rs = st.executeQuery()) {
	            while (rs.next()) {
	                MonAn ma = new MonAn(
	                    rs.getString("IDMA"),
	                    rs.getString("TENMONAN"),
	                    rs.getDouble("DONGIA"),
	                    rs.getString("HINHANH")
	                );
	                dsMonAn.add(ma);
	            }
	        }
	        KetNoiDatabase.NgatKetNoi(con);
	        con.close();
	    } catch (SQLException e) {
	    	e.getMessage();
	    }
	    return dsMonAn;
	}
	
	public List<MonAn> layTatCaDsMonAn() {
	    List<MonAn> dsMonAn = new ArrayList<>();
	    String query = "SELECT * FROM monan";
	    try (Connection con = KetNoiDatabase.LayKetNoi();
	         PreparedStatement st = con.prepareStatement(query)) {
	        try (ResultSet rs = st.executeQuery()) {
	            while (rs.next()) {
	                MonAn ma = new MonAn(
	                    rs.getString("IDMA"),
	                    rs.getString("TENMONAN"),
	                    rs.getDouble("DONGIA"),
	                    rs.getString("HINHANH")
	                );
	                dsMonAn.add(ma);
	            }
	        }
	        KetNoiDatabase.NgatKetNoi(con);
	        con.close();
	    } catch (SQLException e) {
	    	e.getMessage();
	    }
	    return dsMonAn;
	}
    
	public boolean KiemTraID(String idma) {
	    boolean kt = false;
	    String query = "SELECT 1 FROM monan WHERE IDMA = ?";
	    try (
	        Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	    ) {
	        st.setString(1, idma);
	        ResultSet rs = st.executeQuery();
	        if (rs.next()) {
	            kt = true;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return kt;
	}

	
	public void LuuMonAn(MonAn ma) {
		String query="INSERT INTO monan(IDMA,TENMONAN,DONGIA,HINHANH) VALUE(?,?,?,?)";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1,ma.getIDMA());
			st.setString(2,ma.getTenMonAn());
			st.setDouble(3,ma.getDonGia());
			st.setString(4, ma.getHinhAnh());
			st.executeUpdate();
			st.close();
			JOptionPane.showMessageDialog(null,"Lưu thành công");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void CapNhatMonAN(MonAn ma) {
		String query="UPDATE monan SET IDMA =?, TENMONAN=?, DONGIA=?, HINHANH=?";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1,ma.getIDMA());
			st.setString(2,ma.getTenMonAn());
			st.setDouble(3,ma.getDonGia());
			st.setString(4, ma.getHinhAnh());
			st.executeUpdate();
			st.close();
			JOptionPane.showMessageDialog(null,"Cập nhật thành công.");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void XoaMATheoID(String id) {
		String query="DELETE FROM monan WHER IDMA=?";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
		PreparedStatement st=con.prepareStatement(query);
		st.setString(1, id);
		st.executeUpdate();
		JOptionPane.showMessageDialog(null,"Xóa món ăn thành công.");
		st.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
    public List<MonAn> timKiem(String ten) {
        List<MonAn>ma=new ArrayList<>();
        String query = "SELECT * FROM monan WHERE TENMONAN LIKE ? LIMIT 1";
        try (Connection con = KetNoiDatabase.LayKetNoi();
             PreparedStatement st = con.prepareStatement(query)) {

            st.setString(1,"%"+ ten + "%");
            ResultSet rs = st.executeQuery();
            while(rs.next()) {
               MonAn monan = new MonAn(rs.getString("IDMA"), rs.getString("TENMONAN"),
                        rs.getDouble("DONGIA"), rs.getString("HINHANH"));
               ma.add(monan);
            }
            KetNoiDatabase.NgatKetNoi(con);
            con.close();
        } catch (SQLException e) {
        	e.getMessage();
        }
        return ma;
    }
    
    
    public MonAn LayThongTinMonAn(String ID) {
    	MonAn monan=null;
    	String query="SELECT * FROM monan WHERE IDMA=?";
    	try {
			Connection con = KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1, ID);
			ResultSet rs=st.executeQuery();
			if(rs.next()) {
				monan=new MonAn(rs.getString("IDMA"), rs.getString("TENMONAN"),
						rs.getDouble("DONGIA"), rs.getString("HINHANH"));
			}
			KetNoiDatabase.NgatKetNoi(con);
			 con.close();
		} catch (SQLException e) {
			e.getMessage();
		}
    	return monan;
    	
    }
    
    public void DatMonAn(GoiMonAn MonAn) {
    	String query="INSERT INTO goimonan(IDDATBAN,IDMA,SOLUONG,GHICHU,THANHTIEN) VALUES (?,?,?,?,?)";
    	try {
    		Connection con = KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setInt(1,MonAn.getIDDATBAN());
			st.setString(2,MonAn.getIDMA());
			st.setInt(3, MonAn.getSoLuong());
			st.setString(4,MonAn.getGhiChu());
			st.setDouble(5, MonAn.getThanhTien());
			st.executeUpdate();
			KetNoiDatabase.NgatKetNoi(con);
			 con.close();
			 st.close();
		} catch (SQLException e) {
			e.getMessage();
		}
    }
    
    public int TruyCapIDDATBANMoi(String IDBanMoi) {
    	String query="SELECT IDDATBAN FROM datban WHERE IDBAN = ? ORDER BY IDDATBAN DESC LIMIT 1";  	
    	int iddatban=0;
    	try {
    		Connection con = KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1,IDBanMoi);
			ResultSet rs=st.executeQuery();
			if(rs.next()) {
				return iddatban=rs.getInt("IDDATBAN");
			}
			KetNoiDatabase.NgatKetNoi(con);
			 con.close();
		} catch (SQLException e) {
			e.getMessage();
		}
    	return iddatban;
    }
    
    public void XoaMonTheoID(int iddatban,String IDMA) {
    	String query="DELETE FROM goimonan WHERE IDDATBAN=? AND IDMA=?";
    	try {
    		Connection con = KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setInt(1,iddatban);
			st.setString(2, IDMA);
			st.executeUpdate();
			KetNoiDatabase.NgatKetNoi(con);
			 con.close();
		} catch (Exception e) {
			e.getMessage();
		}
    }
    
    public void ChuyenDoiMonAnTheoID(int idCu, int idMoi) {
        String query = "UPDATE goimonan SET IDDATBAN = ? WHERE IDDATBAN = ?";
        try {
            Connection con = KetNoiDatabase.LayKetNoi();
            PreparedStatement st = con.prepareStatement(query);
            st.setInt(1, idMoi);
            st.setInt(2, idCu);
            st.executeUpdate();
            KetNoiDatabase.NgatKetNoi(con);
            con.close();
        } catch (SQLException e) {
        	e.getMessage();
        }
    }
      
    public List<GoiMonAn> LayDSMonAnDaGoi(int IDDATBAN) {
        List<GoiMonAn> GoiMon = new ArrayList<>();
        String query = "SELECT gm.IDDATBAN, gm.IDMA, ma.TENMONAN, ma.DONGIA, gm.SOLUONG, gm.GHICHU, gm.THANHTIEN,gm.TINHTRANG,gm.THONGTINBEP " +
                       "FROM goimonan gm INNER JOIN monan ma ON gm.IDMA = ma.IDMA " +
                       "WHERE gm.IDDATBAN = ? ";
        
        try (Connection con = KetNoiDatabase.LayKetNoi();
             PreparedStatement st = con.prepareStatement(query)) {
            
            st.setInt(1, IDDATBAN);
            
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {  
                	GoiMonAn gm = new GoiMonAn(
                    		rs.getInt("IDDATBAN"),
                            rs.getString("IDMA"),
                            rs.getInt("SOLUONG"),
                            rs.getString("GHICHU"),
                            rs.getDouble("THANHTIEN"),
                            rs.getString("TENMONAN"),
                            rs.getDouble("DONGIA"),
                            rs.getString("TINHTRANG"),
                            rs.getString("THONGTINBEP")
                    );
                    GoiMon.add(gm);
                }
            }
            KetNoiDatabase.NgatKetNoi(con);
            con.close();
        } catch (SQLException e) {
            System.err.println("Error retrieving ordered food list: " + e.getMessage());
            e.getMessage();
        }
        
        return GoiMon;
    }
    
    public List<String> TruyVanIDMA(int IDDATBAN){
    	List<String> IDMA = new ArrayList<>();
    	String query="SELECT IDMA FROM goimonan WHERE IDDATBAN=?";
    	try {
    		Connection con = KetNoiDatabase.LayKetNoi();
            PreparedStatement st = con.prepareStatement(query);
            st.setInt(1, IDDATBAN);
            ResultSet rs= st.executeQuery();
            while(rs.next()) {
            	IDMA.add(rs.getString("IDMA"));
            }
            KetNoiDatabase.NgatKetNoi(con);
            con.close();
		} catch (SQLException e) {
			e.getMessage();
		}
    	return IDMA;
    }
    
    public double LayTienMonAn(int IDDATBAN) {
    	double gia=0;
    	String query="SELECT ma.DONGIA AS TONGTIEN FROM goimonan gm INNER JOIN monan ma "
    			+ "ON gm.IDMA = ma.IDMA WHERE gm.IDDATBAN=?";
    	try {
    		Connection con = KetNoiDatabase.LayKetNoi();
            PreparedStatement st = con.prepareStatement(query);
            st.setInt(1, IDDATBAN);
            ResultSet rs= st.executeQuery();
            while(rs.next()) {
            	gia = rs.getDouble("TONGTIEN");
            }
            KetNoiDatabase.NgatKetNoi(con);
            con.close();
		} catch (SQLException e) {
			e.getMessage();
		}
    	return gia;
    	
    }
    
    public double TongTien(int IDDATBAN) {
    	double tien =0;
    	String query="SELECT SUM(THANHTIEN) FROM goimonan WHERE IDDATBAN=?";
    	try {
    		Connection con = KetNoiDatabase.LayKetNoi();
            PreparedStatement st = con.prepareStatement(query);
            st.setInt(1, IDDATBAN);
            ResultSet rs= st.executeQuery();
            if(rs.next()) {
            	tien = rs.getDouble("SUM(THANHTIEN)");
            }
            KetNoiDatabase.NgatKetNoi(con);
            con.close();
		} catch (SQLException e) {
			e.getMessage();
		}
    	return tien;
    }
    
    
    public boolean KiemTraID(int IDDATBAN) {
    	boolean kt= false;
    	String query="SELECT IDDATBAN FROM gopban WHERE IDDATBAN=?";
    	try {
    		Connection con = KetNoiDatabase.LayKetNoi();
            PreparedStatement st = con.prepareStatement(query);
            st.setInt(1, IDDATBAN);
            ResultSet rs = st.executeQuery();
            if(rs.next()) {
            	kt = true;
            }
            KetNoiDatabase.NgatKetNoi(con);
            con.close();
		} catch (SQLException e) {
			e.getMessage();;
		}
    	return kt;
    }
    
    
    public int LayIDNHOMGOP(int IDDATBAN) {
    	int ID =0;
    	String query="SELECT IDNHOMGOP FROM gopban WHERE IDDATBAN=?";
    	try {
    		Connection con = KetNoiDatabase.LayKetNoi();
            PreparedStatement st = con.prepareStatement(query);
            st.setInt(1, IDDATBAN);
            ResultSet rs = st.executeQuery();
            if(rs.next()) {
            	ID = rs.getInt("IDNHOMGOP");
            }
            KetNoiDatabase.NgatKetNoi(con);
            con.close();
		} catch (SQLException e) {
			e.getMessage();
		}
    	return ID;
    }
    
    public void CapNhatTienVaSoLuong(int IDDATBAN, String IDMA,double ThanhTien,int soluong) {  	
    	String query="UPDATE goimonan SET THANHTIEN=?, SOLUONG=? WHERE IDDATBAN=? AND IDMA=?";
    	try {
    		Connection con = KetNoiDatabase.LayKetNoi();
            PreparedStatement st = con.prepareStatement(query);
            st.setDouble(1, ThanhTien);
            st.setInt(2, soluong);
            st.setInt(3, IDDATBAN);
            st.setString(4, IDMA);
            st.executeUpdate();
            KetNoiDatabase.NgatKetNoi(con);
            con.close();
		} catch (SQLException e) {
			e.getMessage();
		}
    }
    
    public double LayDonGiaTuMonAn(String IDMA) {
        double gia = 0;
        String query = "SELECT DONGIA FROM monan WHERE IDMA = ?";
        try {
            Connection con = KetNoiDatabase.LayKetNoi();
            PreparedStatement st = con.prepareStatement(query);
            st.setString(1, IDMA);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                gia = rs.getDouble("DONGIA");
            }
            rs.close();
            st.close();
            KetNoiDatabase.NgatKetNoi(con);
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return gia;
    }

    
    public void XoaDsMonAn(int iddatban) {
    	String query="DELETE FROM goimonan WHERE IDDATBAN=?";
    	try {
    		Connection con = KetNoiDatabase.LayKetNoi();
            PreparedStatement st = con.prepareStatement(query);
            st.setInt(1, iddatban);
            st.executeUpdate();
            KetNoiDatabase.NgatKetNoi(con);
            con.close();
		} catch (SQLException e) {
			e.getMessage();
		}
    }
  
    public void CapNhat(int IDDATBAN, String IDMA,String Tinhtrang,String ten) {
    	 String query = "UPDATE goimonan SET "+ten+" = ? WHERE IDDATBAN = ? AND IDMA = ?";
    	try {
    		Connection con = KetNoiDatabase.LayKetNoi();
            PreparedStatement st = con.prepareStatement(query);
            st.setString(1,Tinhtrang);
            st.setInt(2, IDDATBAN);
            st.setString(3, IDMA);
            st.executeUpdate();
            KetNoiDatabase.NgatKetNoi(con);
            con.close();
		} catch (SQLException e) {
			e.getMessage();
		}
    }
    
    public void XoaGoiMonAn(int iddatban,String IDMA) {
    	String query="DELETE FROM goimonan WHERE IDDATBAN=? AND IDMA=?";
    	try {
    		Connection con = KetNoiDatabase.LayKetNoi();
            PreparedStatement st = con.prepareStatement(query);
            st.setInt(1, iddatban);
            st.setString(2,IDMA);
            st.executeUpdate();
            KetNoiDatabase.NgatKetNoi(con);
            con.close();
		} catch (SQLException e) {
			e.getMessage();
		}
    }
    
    public void LuuLichSuMonAn(LichSuMonAn ls) {
    	String query="INSERT INTO thongkemonandaban(IDDATBAN,IDMA,NGAYTHONGKE,SOLUONG) VALUES(?,?,?,?)";
    	try {
    		Connection con = KetNoiDatabase.LayKetNoi();
            PreparedStatement st = con.prepareStatement(query);
            st.setInt(1,ls.getIDDATBAN());
            st.setString(2, ls.getIDMA());
            st.setTimestamp(3, ls.getNGAYLUULICHSU());
            st.setDouble(4, ls.getSOLUONG());
            st.executeUpdate();
            st.close();
            KetNoiDatabase.NgatKetNoi(con);
            System.out.println("Lưu thành công");
		} catch (Exception e) {
			e.printStackTrace();
		}
    }
    
    public void XoaBangLsMonAn(int IDDATBAN) {
    	String query="DELETE FROM thongkemonandaban WHERE IDDATBAN=?";
    	try {
    		Connection con = KetNoiDatabase.LayKetNoi();
            PreparedStatement st = con.prepareStatement(query);
            st.setInt(1, IDDATBAN);
            st.executeUpdate();
            st.close();
            KetNoiDatabase.NgatKetNoi(con);
            System.out.println("Xóa thành công");
		} catch (Exception e) {
			e.printStackTrace();
		}
    }
    
    public double LaySoluong(int IDDATBAN,String IDMA) {
    	double soluong =0; 
    	String query="SELECT SOLUONG FROM goimonan WHERE IDDATBAN=? AND IDMA=?";
    	try {
    		Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setInt(1, IDDATBAN);
			st.setString(2, IDMA);
			ResultSet rs= st.executeQuery();
			if(rs.next()) {
				soluong = rs.getDouble("SOLUONG");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
    	return soluong;
    }
    
    public void CapNhatLichSu(int IDDATBAN,String IDMA,double SOluong) {
    	String query="UPDATE thongkemonandaban SET SOLUONG=? WHERE IDDATBAN=? AND IDMA=?";
    	try {
    		Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setDouble(1, SOluong);
			st.setInt(2, IDDATBAN);
			st.setString(3, IDMA);
			st.executeUpdate();
			st.close();
			KetNoiDatabase.NgatKetNoi(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
    }
	
    public List<LichSuMonAn> LayMonAnBanChay(){
    	List<LichSuMonAn> ls = new ArrayList<>();
    	String query="SELECT * FROM thongkemonandaban ORDER BY SOLUONG DESC LIMIT 5";
    	try {
    		Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			ResultSet rs= st.executeQuery();
			while(rs.next()) {
				LichSuMonAn lichsu = new LichSuMonAn(rs.getInt("IDDATBAN"),rs.getString("IDMA"),rs.getTimestamp("NGAYTHONGKE"),rs.getInt("SOLUONG"));
				ls.add(lichsu);
			}
			st.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
    	return ls;
     }
    
    public List<LichSuMonAn> LayThang(String thang,String nam) {
        List<LichSuMonAn> lsma = new ArrayList<>();
        String query = "SELECT * FROM thongkemonandaban WHERE MONTH(NGAYTHONGKE) = ? AND YEAR(NGAYTHONGKE) =?";
        try {
            Connection con = KetNoiDatabase.LayKetNoi();
            PreparedStatement st = con.prepareStatement(query);
            st.setInt(1, Integer.parseInt(thang));  // Ép String thành số nguyên
            st.setInt(2, Integer.parseInt(nam));
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                LichSuMonAn lichsu = new LichSuMonAn(
                    rs.getInt("IDDATBAN"),
                    rs.getString("IDMA"),
                    rs.getTimestamp("NGAYTHONGKE"),
                    rs.getInt("SOLUONG")
                );
                lsma.add(lichsu);
            }
            st.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lsma;
    }
 
    public double TongMonBanRa(String thang,String nam) {
    	double soluong =0;
    	String query= "SELECT SOLUONG FROM thongkemonandaban WHERE MONTH(NGAYTHONGKE) =? AND YEAR(NGAYTHONGKE)=?";
    	try {
    		Connection con = KetNoiDatabase.LayKetNoi();
            PreparedStatement st = con.prepareStatement(query);
            st.setInt(1, Integer.parseInt(thang));
            st.setInt(2, Integer.parseInt(nam));
            ResultSet rs = st.executeQuery();
            while(rs.next()) {
            	soluong += rs.getDouble("SOLUONG");
            }
		} catch (Exception e) {
			e.printStackTrace();
		}
    	return soluong;
    }
    
	public String LayTenMA(String id){
		String tenMA = null;
		String query="SELECT TENMONAN FROM monan WHERE IDMA=?";
		try {
			Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1,id);
			ResultSet rs = st.executeQuery();
			if(rs.next()) {
				tenMA = rs.getString("TENMONAN");
			}
			st.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return tenMA;
	}
	
	public String ThongTinBep(int iddatban, String idma) {
		String thongtinbep =null;
		String sql = "SELECT THONGTINBEP FROM goimonan WHERE IDDATBAN = ? AND IDMA = ?";
		
		try {
			Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, iddatban);      
			ps.setString(2, idma);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
		    thongtinbep = rs.getString("THONGTINBEP");
		}  
		} catch (Exception e) {
			e.printStackTrace();
		}
		return thongtinbep;
	}
}
