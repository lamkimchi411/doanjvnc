package com.example.demo.service;

import org.springframework.stereotype.Component;

@Component
public class DisplayLabels {
    // Chỉ dịch khi hiển thị, giữ nguyên mã lưu trữ và giá trị gửi từ biểu mẫu.
    public String vi(String code) {
        if (code == null) return "—";
        return switch (code) {
            case "AVAILABLE" -> "Sẵn sàng";
            case "RESERVED" -> "Đã giữ lịch";
            case "RENTED" -> "Đang cho thuê";
            case "WASHING" -> "Đang giặt";
            case "REPAIRING" -> "Đang sửa";
            case "RETIRED" -> "Ngừng cho thuê";
            case "CASH" -> "Tiền mặt";
            case "BANK" -> "Chuyển khoản";
            case "CASH_DEPOSIT" -> "Cọc bằng tiền";
            case "CCCD" -> "Căn cước công dân";
            case "PASSPORT" -> "Hộ chiếu";
            case "PREPAY_RENT" -> "Trả trước tiền thuê";
            case "PREPAY_SECURITY" -> "Trả trước cọc bảo đảm";
            case "RENT_IN" -> "Thu tiền thuê";
            case "PENALTY_IN" -> "Thu tiền phạt";
            case "SECURITY_IN" -> "Thu cọc bảo đảm";
            case "SECURITY_REFUND" -> "Hoàn cọc";
            case "SECURITY_APPLIED" -> "Khấu trừ tiền cọc";
            case "SHIPPING_IN" -> "Thu phí giao hàng";
            case "ADMIN" -> "Quản trị viên";
            case "STAFF" -> "Nhân viên";
            case "FreeSize" -> "Cỡ tự do";
            case "Nền hero trái" -> "Ảnh nền bên trái";
            case "Nhập kho: cấp serial riêng" -> "Nhập kho: cấp số sê-ri riêng";
            default -> code.matches("Góc check-in [1-6]") ? code.replace("check-in", "chụp ảnh") : code;
        };
    }
}
