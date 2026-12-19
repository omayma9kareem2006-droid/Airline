
import java.net.URL;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 * EDIT THIS FILE to customize the look of the application.
 * - Symbols: replace any text/emoji below with your own.
 * - Images: put files in src/main/resources/images/ and write the file name
 * below.
 * If a file is missing the app simply shows the symbol / gradient instead (no
 * crash).
 */
public final class Assets {

    private Assets() {
    }

    // ===================== TEXTS =====================
    public static final String APP_TITLE = "SkyJet Reservations";
    public static final String APP_TAGLINE = "Book smarter. Fly happier.";
    public static final String CURRENCY = "$";
    public static final String STAFF_CODE = "admin123"; // staff login code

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

    // ===================== IMAGES (file names inside resources/images)
    // =====================
    public static final String IMG_BACKGROUND = "https://images.unsplash.com/photo-1659458449830-211efc4cf97f?q=80&w=1171&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=NHwxMjA3fDA%3D"; // full
                                                                                                                                                                                    // window
                                                                                                                                                                                    // background
    public static final String IMG_LOGO = "logo.png"; // replaces ICON_LOGO
    public static final String IMG_PASSENGER = "passenger.png"; // passenger card on welcome screen
    public static final String IMG_STAFF = "staff.png"; // staff card on welcome screen
    // image left if we need to add images ,if not will remove it

    // ===================== helpers =====================
    public static Image load(String fileName) {
        try {
            return new Image(fileName);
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
