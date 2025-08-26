package org.example.Service;

import org.example.exception.NotFoundBankAccountException;
import org.example.model.*;
import org.example.util.CsvUtils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class BankService {
    private static final String PATH = "data/bank_accounts.csv";
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static int currentMaxId = 0;

    public BankService() {
        List<TaiKhoanNganHang> list = getAll();
        if (!list.isEmpty()) {
            currentMaxId = list.get(list.size() - 1).getId();
        }
    }

    public List<TaiKhoanNganHang> getAll() {
        List<String> lines = CsvUtils.read(PATH);
        List<TaiKhoanNganHang> list = new ArrayList<>();
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length == 8) { // Tài khoản tiết kiệm
                list.add(new TaiKhoanTietKiem(
                        Integer.parseInt(parts[0]), parts[1], parts[2],
                        LocalDate.parse(parts[3], DATE_FORMAT),
                        Double.parseDouble(parts[4]),
                        LocalDate.parse(parts[5], DATE_FORMAT),
                        Double.parseDouble(parts[6]),
                        Integer.parseInt(parts[7])
                ));
            } else if (parts.length == 6) { // Tài khoản thanh toán
                list.add(new TaiKhoanThanhToan(
                        Integer.parseInt(parts[0]), parts[1], parts[2],
                        LocalDate.parse(parts[3],DATE_FORMAT),
                        parts[4], Double.parseDouble(parts[5])
                ));
            }
        }
        return list;
    }

    public void add(TaiKhoanNganHang tk) {
        List<TaiKhoanNganHang> list = getAll();
        list.add(tk);
        List<String> lines = new ArrayList<>();
        for (TaiKhoanNganHang t : list) {
            lines.add(t.toCsv());
        }
        CsvUtils.write(PATH, lines);
    }

    public void delete(String maTK) throws NotFoundBankAccountException {
        List<TaiKhoanNganHang> list = getAll();
        boolean found = list.removeIf(t -> t.getMaTaiKhoan().equals(maTK));
        if (!found) throw new NotFoundBankAccountException("Tài khoản không tồn tại.");
        List<String> lines = new ArrayList<>();
        for (TaiKhoanNganHang t : list) {
            lines.add(t.toCsv());
        }
        CsvUtils.write(PATH, lines);
    }

    public List<TaiKhoanNganHang> search(String keyword) {
        List<TaiKhoanNganHang> result = new ArrayList<>();
        for (TaiKhoanNganHang t : getAll()) {
            if (t.getMaTaiKhoan().contains(keyword) || t.getTenChuTaiKhoan().contains(keyword)) {
                result.add(t);
            }
        }
        return result;
    }

    public int getNextId() {
        return ++currentMaxId;
    }

    public boolean existsByMa(String ma) {
        for (TaiKhoanNganHang tk : getAll()) {
            if (tk.getMaTaiKhoan().equalsIgnoreCase(ma)) {
                return true;
            }
        }
        return false;
    }

}

