package Model;

import java.io.Serializable;

public class TinNhan implements Serializable {
    private static final long serialVersionUID = 1L;

    private String tenNguoiGui;
    private String noiDung;
    private String duongDanHinhAnh;

    public TinNhan(String tenNguoiGui, String noiDung, String duongDanHinhAnh) {
        this.tenNguoiGui = tenNguoiGui;
        this.noiDung = noiDung;
        this.duongDanHinhAnh = duongDanHinhAnh;
    }

    public String getTenNguoiGui() {
        return tenNguoiGui;
    }

    public void setTenNguoiGui(String tenNguoiGui) {
        this.tenNguoiGui = tenNguoiGui;
    }

    public String getNoiDung() {
        return noiDung;
    }

    public void setNoiDung(String noiDung) {
        this.noiDung = noiDung;
    }

    public String getDuongDanHinhAnh() {
        return duongDanHinhAnh;
    }

    public void setDuongDanHinhAnh(String duongDanHinhAnh) {
        this.duongDanHinhAnh = duongDanHinhAnh;
    }

    @Override
    public String toString() {
        return tenNguoiGui + ": " + noiDung;
    }
}
