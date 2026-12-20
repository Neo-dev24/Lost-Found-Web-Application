/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lostfound.util;
import java.time.LocalDate;

/**
 *
 * @author siyan
 */

public class Validator {
    public static String t(String s) { return s == null ? "" : s.trim(); }

    public static boolean validEmail(String e) {
        return e.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");
    }

    public static boolean validPhone(String p) {
        return p.matches("^\\+?[0-9]{7,15}$");
    }

    public static boolean validDate(String d) {
        try { LocalDate.parse(d); return true; } catch (Exception e) { return false; }
    }
}
