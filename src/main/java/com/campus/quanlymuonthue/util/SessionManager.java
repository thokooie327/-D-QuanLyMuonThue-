package com.campus.quanlymuonthue.util;

import com.campus.quanlymuonthue.model.NguoiDung;

public class SessionManager {
    public static NguoiDung currentUser = null;

    public static boolean isAdmin() {
        return currentUser != null && currentUser.getMaVaiTro() == 1;
    }

    public static void logout() {
        currentUser = null;
    }
}
