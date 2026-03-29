package View;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import Model.GoiMonAn;
import Model.KhuyenMai;
import java.io.FileOutputStream;
import java.util.List;

public class XuatHoaDonPDF {
    private GiaoDienDatMon giaoDienDatMon;
    private Dao.KetNoiBan ketNoiBan = new Dao.KetNoiBan();
    private Dao.KetNoiMonAn ketNoiMonAn = new Dao.KetNoiMonAn();
    private Dao.KetNoiHoaDon ketNoiHoaDon = new Dao.KetNoiHoaDon();
    private Dao.KetNoiKhuyenMai ketNoiKhuyenMai = new Dao.KetNoiKhuyenMai();
    private Model.HoaDon hoaDon;

    public XuatHoaDonPDF(GiaoDienDatMon giaoDien, Model.HoaDon hoaDon) {
        this.giaoDienDatMon = giaoDien;
        this.hoaDon = hoaDon;
        hamXuatHoaDon();
    }

    public void hamXuatHoaDon() {
        String tenBan = (String) giaoDienDatMon.getLuaChon().getSelectedItem();
        int idDatBan = ketNoiMonAn.TruyCapIDDATBANMoi(tenBan);

        try {
            Document document = new Document(PageSize.A5);
            PdfWriter.getInstance(document, new FileOutputStream("C:\\java\\HoaDon1.pdf"));
            document.open();

            // Font Unicode
            BaseFont bf = BaseFont.createFont("C:\\java\\Noto_Sans\\static\\NotoSans-Regular.ttf",
                    BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
            Font fontText = new Font(bf, 12);

            // Header
            Paragraph header = new Paragraph("NHÀ HÀNG OngHoa\n123 05 Lưu Đình Chất, Q1\nHotline: 0864.058.073", fontText);
            header.setAlignment(Element.ALIGN_CENTER);
            document.add(header);

            document.add(Chunk.NEWLINE);
            Paragraph title = new Paragraph("HÓA ĐƠN THANH TOÁN", fontText);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            document.add(new Paragraph("Số hóa đơn: " + ketNoiHoaDon.LayIDHD(hoaDon.getIDDATBAN()), fontText));
            document.add(new Paragraph("Bàn: " + tenBan + "       Nhân viên phục vụ: " + ketNoiHoaDon.LayTen(hoaDon.getIDDATBAN()), fontText));
            document.add(new Paragraph("Giờ vào: " + ketNoiBan.TruyVanGio(tenBan) + ":" + ketNoiBan.TruyVanPhut(tenBan), fontText));
            document.add(Chunk.NEWLINE);

            // Bảng món ăn
            PdfPTable table = new PdfPTable(3);
            table.setWidths(new int[]{5, 1, 2});
            table.setWidthPercentage(100);

            addCellHeader(table, "Món ăn", fontText);
            addCellHeader(table, "SL", fontText);
            addCellHeader(table, "Thành tiền", fontText);

            List<GoiMonAn> dsMon = ketNoiMonAn.LayDSMonAnDaGoi(idDatBan);
            for (GoiMonAn item : dsMon) {
                addCellContent(table, item.getTenMonAn(), fontText);
                addCellContent(table, String.valueOf(item.getSoLuong()), fontText);
                addCellContent(table, item.getDonGia() + " VNĐ", fontText);
            }
            document.add(table);
            document.add(Chunk.NEWLINE);

            // Tính tiền
            double tongTien = Double.parseDouble(giaoDienDatMon.getTongTien().getText());
            double tienKhachDua = Double.parseDouble(giaoDienDatMon.getTienKhachTra().getText());
            double tienThua = Double.parseDouble(giaoDienDatMon.getTienThua().getText());

            boolean coKhuyenMai = false;
            for (KhuyenMai km : ketNoiKhuyenMai.LaydsKm()) {
                if ("Còn sử dụng".equals(km.getTRANGTHAI())) {
                    coKhuyenMai = true;
                    double giamGia = tongTien * km.getPHANTRAM() / 100;
                    double tongSauGiam = tongTien - giamGia;

                    document.add(new Paragraph("Khuyến mãi: Giảm " + km.getPHANTRAM() + "%", fontText));
                    document.add(new Paragraph("Tạm tính:        " + tongTien, fontText));
                    document.add(new Paragraph("Khuyến mãi:      " + giamGia, fontText));
                    document.add(new Paragraph("Tổng cộng:       " + tongSauGiam, fontText));
                    break; // áp dụng 1 khuyến mãi đầu tiên
                }
            }

            if (!coKhuyenMai) {
                document.add(new Paragraph("Tạm tính:        " + tongTien, fontText));
                document.add(new Paragraph("Tổng cộng:       " + tongTien, fontText));
            }

            document.add(new Paragraph("Tiền khách đưa:  " + tienKhachDua, fontText));
            document.add(new Paragraph("Tiền thối lại:   " + tienThua, fontText));

            document.add(Chunk.NEWLINE);
            document.add(new Paragraph("Cảm ơn quý khách!\nHẹn gặp lại lần sau ❤", fontText));

            document.close();
            System.out.println("✅ Xuất hóa đơn PDF thành công.");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("❌ Xuất hóa đơn PDF thất bại.");
        }
    }

    private void addCellHeader(PdfPTable table, String text, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setBorder(Rectangle.NO_BORDER);
        cell.setPadding(8);
        table.addCell(cell);
    }

    private void addCellContent(PdfPTable table, String text, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setBorder(Rectangle.NO_BORDER);
        cell.setPadding(8);
        table.addCell(cell);
    }
}
