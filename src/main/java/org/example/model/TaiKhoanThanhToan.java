package org.example.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TaiKhoanThanhToan extends TaiKhoanNganHang {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private String soThe;
    private double soTienTrongTK;

    public TaiKhoanThanhToan(int id, String ma, String ten, LocalDate ngayTao,
                             String soThe, double soTienTrongTK) {
        super(id, ma, ten, ngayTao);
        this.soThe = soThe;
        this.soTienTrongTK = soTienTrongTK;
    }

    public TaiKhoanThanhToan(String ma, String ten, LocalDate ngayTao,
                             String soThe, double soTienTrongTK) {
        super(ma, ten, ngayTao);
        this.soThe = soThe;
        this.soTienTrongTK = soTienTrongTK;
    }

    @Override
    public String toCsv() {
        return id + "," + maTaiKhoan + "," + tenChuTaiKhoan + "," + ngayTao.format(DATE_FORMAT) + ","
                + soThe + "," + String.format("%.0f", soTienTrongTK);
    }

    @Override
    public String toString() {
        return String.format(
                "[ThanhToan] Id=%d, Ma=%s, Ten=%s, NgayTao=%s, SoThe=%s, SoTien=%.0f",
                id, maTaiKhoan, tenChuTaiKhoan, ngayTao.format(DATE_FORMAT),
                soThe, soTienTrongTK
        );
    }

}

