package com.mycompany.airlinereservationsystem;

import java.net.URL;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 * EDIT THIS FILE to customize the look of the application.
 *  - Symbols: replace any text/emoji below with your own.
 *  - Images: put files in  src/main/resources/images/  and write the file name below.
 *    If a file is missing the app simply shows the symbol / gradient instead (no crash).
 */
public final class Assets {

    private Assets() { }

    // ===================== TEXTS =====================
    public static final String APP_TITLE = "SkyJet Reservations";
    public static final String APP_TAGLINE = "Book smarter. Fly happier.";
    public static final String CURRENCY = "$";
    public static final String STAFF_CODE = "admin123";   // staff login code

    // ===================== SYMBOLS (change freely) =====================
    public static final String ICON_LOGO = "✈";
    public static final String ICON_PASSENGER = "🧳";
    public static final String ICON_STAFF = "🛠";
    public static final String ICON_SEARCH = "🔍";
    public static final String ICON_BOOKINGS = "🎫";
    public static final String ICON_STAR = "★";
    public static final String ICON_ARROW = "→";
    public static final String ICON_DOMESTIC = "🛫";
    public static final String ICON_INTERNATIONAL = "🌍";
    public static final String ICON_ADD = "＋";
    public static final String ICON_CHECK = "✔";
    public static final String ICON_WARN = "⚠";
    public static final String ICON_CANCEL = "✖";
    public static final String ICON_LOGIN = "➜";
    public static final String ICON_LOGOUT = "⏻";
    public static final String ICON_BACK = "←";
    public static final String ICON_DEMO = "✨";
    public static final String ICON_SEAT = "💺";
    public static final String ICON_FLIGHTS = "🛩";
    public static final String ICON_AIRLINE = "🏢";
    public static final String ICON_MONEY = "💰";
    public static final String ICON_PEOPLE = "👥";

    // ===================== IMAGES (file names inside resources/images) =====================
    public static final String IMG_BACKGROUND = "background.jpg";  // full window background
    public static final String IMG_LOGO = "logo.png";              // replaces ICON_LOGO
    public static final String IMG_PASSENGER = "passenger.png";    // passenger card on welcome screen
    public static final String IMG_STAFF = "staff.png";            // staff card on welcome screen

    // ===================== helpers =====================
    public static Image load(String fileName) {
        if (fileName == null || fileName.isBlank()) {
            return null;
        }
        try {
            URL url = Assets.class.getResource("/images/" + fileName);
            return url == null ? null : new Image(url.toExternalForm());
        } catch (Exception e) {
            return null;
        }
    }

    /** Returns an ImageView, or null when the file does not exist. */
    public static ImageView view(String fileName, double height) {
        Image img = load(fileName);
        if (img == null) {
            return null;
        }
        ImageView iv = new ImageView(img);
        iv.setFitHeight(height);
        iv.setPreserveRatio(true);
        iv.setSmooth(true);
        return iv;
    }
}