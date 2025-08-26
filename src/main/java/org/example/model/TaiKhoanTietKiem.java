package org.example.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TaiKhoanTietKiem extends TaiKhoanNganHang {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private double soTienGui;
    private LocalDate ngayGui;
    private double laiSuat;
    private int kyHan;

    public TaiKhoanTietKiem(int id, String ma, String ten, LocalDate ngayTao,
                            double soTienGui, LocalDate ngayGui, double laiSuat, int kyHan) {
        super(id, ma, ten, ngayTao);
        this.soTienGui = soTienGui;
        this.ngayGui = ngayGui;
        this.laiSuat = laiSuat;
        this.kyHan = kyHan;
    }

    public TaiKhoanTietKiem(String ma, String ten, LocalDate ngayTao,
                            double soTienGui, LocalDate ngayGui, double laiSuat, int kyHan) {
        super(ma, ten, ngayTao);
        this.soTienGui = soTienGui;
        this.ngayGui = ngayGui;
        this.laiSuat = laiSuat;
        this.kyHan = kyHan;
    }

    @Override
    public String toCsv() {
        return id + "," + maTaiKhoan + "," + tenChuTaiKhoan + "," + ngayTao.format(DATE_FORMAT) + ","
                + String.format("%.0f", soTienGui) + "," + ngayGui.format(DATE_FORMAT) + "," + laiSuat + "," + kyHan;
    }

    @Override
    public String toString() {
        return String.format(
                "[TietKiem] Id=%d, Ma=%s, Ten=%s, NgayTao=%s, SoTienGui=%.0f, NgayGui=%s, LaiSuat=%.2f%%, KyHan=%d tháng",
                id, maTaiKhoan, tenChuTaiKhoan, ngayTao.format(DATE_FORMAT),
                soTienGui, ngayGui.format(DATE_FORMAT), laiSuat, kyHan
        );
    }

}

