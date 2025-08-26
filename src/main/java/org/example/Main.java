package org.example;

import org.example.exception.NotFoundBankAccountException;
import org.example.model.*;
import org.example.Service.BankService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static BankService service = new BankService();
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        while (true) {
            System.out.println("===== MENU =====");
            System.out.println("1. Thêm mới");
            System.out.println("2. Xóa");
            System.out.println("3. Xem danh sách các tài khoản ngân hàng");
            System.out.println("4. Tìm kiếm");
            System.out.println("5. Thoát");
            System.out.print("Chọn: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1 -> themMoi();
                case 2 -> xoa();
                case 3 -> xemDanhSach();
                case 4 -> timKiem();
                case 5 -> System.exit(0);
            }
        }
    }

    private static void themMoi() {
        System.out.println("1. Tài khoản tiết kiệm");
        System.out.println("2. Tài khoản thanh toán");
        int loai = Integer.parseInt(sc.nextLine());

        String ma;
        do {
            System.out.print("Mã tài khoản: ");
            ma = sc.nextLine().trim();
            if (ma.isEmpty()) {
                System.out.println("Mã tài khoản không được để trống!");
            } else if (service.existsByMa(ma)) {
                System.out.println("Mã tài khoản đã tồn tại, vui lòng nhập lại!");
                ma = "";
            }
        } while (ma.isEmpty());

        String ten;
        do {
            System.out.print("Tên chủ tài khoản: ");
            ten = sc.nextLine().trim();
            if (ten.isEmpty()) {
                System.out.println("Tên chủ tài khoản không được để trống!");
            }
        } while (ten.isEmpty());

        System.out.print("Ngày tạo tài khoản (dd/MM/yyyy): ");
        LocalDate ngayTao = null;
        while (ngayTao == null) {
            try {
                ngayTao = LocalDate.parse(sc.nextLine(), DATE_FORMAT);
            } catch (DateTimeParseException e) {
                System.out.print("Sai định dạng, nhập lại (dd/MM/yyyy): ");
            }
        }

        if (loai == 1) { // tiết kiệm
            double soTien = nhapSoDuong("Số tiền gửi: ");
            System.out.print("Ngày gửi (dd/MM/yyyy): ");
            LocalDate ngayGui = null;
            while (ngayGui == null) {
                try {
                    ngayGui = LocalDate.parse(sc.nextLine(), DATE_FORMAT);
                } catch (DateTimeParseException e) {
                    System.out.print("Sai định dạng, nhập lại (dd/MM/yyyy): ");
                }
            }
            double lai = nhapSoDuong("Lãi suất: ");
            int kyHan = (int) nhapSoDuong("Kỳ hạn (tháng): ");

            service.add(new TaiKhoanTietKiem(ma, ten, ngayTao, soTien, ngayGui, lai, kyHan));
        } else { // thanh toán
            String soThe;
            do {
                System.out.print("Số thẻ: ");
                soThe = sc.nextLine().trim();
                if (soThe.isEmpty()) {
                    System.out.println("Số thẻ không được để trống!");
                }
            } while (soThe.isEmpty());

            double soTien = nhapSoDuong("Số tiền trong tài khoản: ");
            service.add(new TaiKhoanThanhToan(ma, ten, ngayTao, soThe, soTien));
        }

        System.out.println("Đã thêm thành công!");
    }

    private static void xoa() {
        System.out.print("Nhập mã tài khoản cần xóa: ");
        String ma = sc.nextLine();
        try {
            var list = service.getAll();
            boolean found = list.stream().anyMatch(t -> t.getMaTaiKhoan().equals(ma));
            if (!found) {
                throw new NotFoundBankAccountException("Tài khoản không tồn tại.");
            }
            System.out.print("Bạn có chắc muốn xóa tài khoản này? (Yes/No): ");
            String confirm = sc.nextLine().trim().toLowerCase();
            if (confirm.equals("yes") || confirm.equals("y")) {
                service.delete(ma);
                System.out.println("Đã xóa thành công!");
                xemDanhSach();
            } else {
                System.out.println("Hủy thao tác, quay về menu chính.");
            }
        } catch (NotFoundBankAccountException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void xemDanhSach() {
        for (TaiKhoanNganHang t : service.getAll()) {
            System.out.println(t);
        }
    }

    private static void timKiem() {
        System.out.print("Nhập từ khóa: ");
        String kw = sc.nextLine();
        for (TaiKhoanNganHang t : service.search(kw)) {
            System.out.println(t);
        }
    }

    private static double nhapSoDuong(String message) {
        while (true) {
            try {
                System.out.print(message);
                double value = Double.parseDouble(sc.nextLine());
                if (value > 0) {
                    return value;
                } else {
                    System.out.println("Giá trị phải lớn hơn 0!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số hợp lệ!");
            }
        }
    }

}
