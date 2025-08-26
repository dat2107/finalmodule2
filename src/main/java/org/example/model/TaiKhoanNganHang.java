package org.example.model;

import java.time.LocalDate;

public abstract class TaiKhoanNganHang {
    protected int id;
    protected String maTaiKhoan;
    protected String tenChuTaiKhoan;
    protected LocalDate ngayTao;
    private static int count = 1;

    public TaiKhoanNganHang(String maTaiKhoan, String tenChuTaiKhoan, LocalDate ngayTao) {
        this.id = count;
        this.maTaiKhoan = maTaiKhoan;
        this.tenChuTaiKhoan = tenChuTaiKhoan;
        this.ngayTao = ngayTao;
        count++;
    }

    public TaiKhoanNganHang(int id, String maTaiKhoan, String tenChuTaiKhoan, LocalDate ngayTao) {
        this.id = id;
        this.maTaiKhoan = maTaiKhoan;
        this.tenChuTaiKhoan = tenChuTaiKhoan;
        this.ngayTao = ngayTao;
        if (id >= count) count = id + 1;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMaTaiKhoan() {
        return maTaiKhoan;
    }

    public void setMaTaiKhoan(String maTaiKhoan) {
        this.maTaiKhoan = maTaiKhoan;
    }

    public String getTenChuTaiKhoan() {
        return tenChuTaiKhoan;
    }

    public void setTenChuTaiKhoan(String tenChuTaiKhoan) {
        this.tenChuTaiKhoan = tenChuTaiKhoan;
    }

    public LocalDate getNgayTao() {
        return ngayTao;
    }

    public void setNgayTao(LocalDate ngayTao) {
        this.ngayTao = ngayTao;
    }

    public abstract String toCsv();

    @Override
    public String toString() {
        return id + "," + maTaiKhoan + "," + tenChuTaiKhoan + "," + ngayTao;
    }
}
