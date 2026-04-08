package com.desktop_app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;

public class PrimaryController {

    // Navigation buttons
    @FXML private Button navHome;
    @FXML private Button navFiles;
    @FXML private Button navInvoices;
    @FXML private Button navOtherServices;
    @FXML private Button navRealEstateFees;

    // Milafat
    @FXML private Button idhafatmilaf;
    @FXML private Button clearmilaf;
    @FXML private AnchorPane crudmilaf;
    @FXML private TextField raqem_milaf;
    @FXML private TextField sana_milaf;
    @FXML private TextField talebkhedma;
    @FXML private TextField mentaraf;
    @FXML private TextField maloumet;
    @FXML private TextField mawqaa;
    @FXML private TextField rasmaqari;
    @FXML private TextField molahada;
    @FXML private AnchorPane affichermilaf;
    @FXML private TableView<Milafat> milaftable;
    private List<TextField> milafaFields;

    // Fawatir
    @FXML private Button idhafatfawatir;
    @FXML private Button backtofawatir;
    @FXML private Button clearfawatir1;
    @FXML private Button nextcrudfawatirbutt;
    @FXML private AnchorPane afficherfawatir;
    @FXML private AnchorPane crudfawatir;
    @FXML private TextField nomclientfawatir;
    @FXML private TextField matriculeclientfawatir;
    @FXML private TextField factureclientfawatir;
    @FXML private TextField datefawatir;
    @FXML private AnchorPane nextcrudfawatir;
    @FXML private AnchorPane crudfawatir1;
    @FXML private AnchorPane crudfawatir2;
    @FXML private TableView<Fawatir> tablefawatir;
    private List<TextField> fawatirFields;

    // Khadamat ukhra
    @FXML private Button idhafatkhadamat;
    @FXML private Button backtokhadamat;
    @FXML private Button clearkhadamat;
    @FXML private AnchorPane crudkhadamat;
    @FXML private TextField khedmatype;
    @FXML private TextField esmkhedma;
    @FXML private TextField khedmamawqaa;
    @FXML private TextField khedmaraqmtalifun;
    @FXML private TextField khedmaprix;
    @FXML private AnchorPane affichekhadamat;
    @FXML private TableView<khadamatukhra> tablekhadamat;
    private List<TextField> khadamatFields;

    // Rousoum aqaria
    @FXML private Button clearrousoum;
    @FXML private Button idhafatrousoum;
    @FXML private Button backtorousoum;
    @FXML private AnchorPane crudrousoum;
    @FXML private TextField rasmraqm;
    @FXML private TextField rasmaqariprimary;
    @FXML private TextField rasmwileya;
    @FXML private TextField rasmmentaqa;
    @FXML private AnchorPane afficherrousoum;
    @FXML private TableView<Rousoum> tablerousoum;
    private List<TextField> rousoumFields;

    // Pages
    @FXML private AnchorPane milafat;
    @FXML private GridPane raisia;
    @FXML private AnchorPane fawatir;
    @FXML private AnchorPane khadamet_ukhra;
    @FXML private AnchorPane rousoum;

    private List<Button> navButtons;
    private List<AnchorPane> pages;
    private static final String ACTIVE_CLASS = "nav-button-active";

    private Connection connection;

    @FXML
    public void initialize() {
        connection = Sqliteconnection.Connector();
        if (connection == null) {
            showError("خطأ في قاعدة البيانات", "تعذّر الاتصال بقاعدة البيانات.\nالمسار: " + Sqliteconnection.getDbPath());
            return;
        }
        initDatabase();

        navButtons = new ArrayList<>();
        navButtons.add(navHome);
        navButtons.add(navFiles);
        navButtons.add(navInvoices);
        navButtons.add(navOtherServices);
        navButtons.add(navRealEstateFees);

        pages = new ArrayList<>();
        pages.add(milafat);
        pages.add(fawatir);
        pages.add(khadamet_ukhra);
        pages.add(rousoum);
        for (AnchorPane page : pages) page.setVisible(false);
        raisia.setVisible(true);

        milafaFields = new ArrayList<>();
        milafaFields.add(raqem_milaf);
        milafaFields.add(sana_milaf);
        milafaFields.add(talebkhedma);
        milafaFields.add(mentaraf);
        milafaFields.add(maloumet);
        milafaFields.add(mawqaa);
        milafaFields.add(rasmaqari);
        milafaFields.add(molahada);

        fawatirFields = new ArrayList<>();
        fawatirFields.add(nomclientfawatir);
        fawatirFields.add(matriculeclientfawatir);
        fawatirFields.add(factureclientfawatir);
        fawatirFields.add(datefawatir);

        khadamatFields = new ArrayList<>();
        khadamatFields.add(khedmatype);
        khadamatFields.add(khedmamawqaa);
        khadamatFields.add(khedmaraqmtalifun);
        khadamatFields.add(khedmaprix);
        khadamatFields.add(esmkhedma);

        rousoumFields = new ArrayList<>();
        rousoumFields.add(rasmraqm);
        rousoumFields.add(rasmaqariprimary);
        rousoumFields.add(rasmwileya);
        rousoumFields.add(rasmmentaqa);

        configureMilafatTable();
        configureFawatirTable();
        configureKhadamatTable();
        configureRousoumTable();

        setActiveNavButton(navHome);
    }

    // ============================================
    // DATABASE INITIALIZATION
    // ============================================

    private void initDatabase() {
        String[] createStatements = {
            "CREATE TABLE IF NOT EXISTS milafat (" +
            "  id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "  raqm INTEGER," +
            "  year INTEGER," +
            "  talebkhedma TEXT," +
            "  mentaraf TEXT," +
            "  maaloumet TEXT," +
            "  mawqaa TEXT," +
            "  rasmaqari TEXT," +
            "  mulahadhat TEXT" +
            ")",
            "CREATE TABLE IF NOT EXISTS fawatir (" +
            "  id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "  nomduclient TEXT," +
            "  fatricule TEXT," +
            "  facture INTEGER," +
            "  date TEXT" +
            ")",
            "CREATE TABLE IF NOT EXISTS khadamat_ukhra (" +
            "  id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "  nawakhedma TEXT," +
            "  name TEXT," +
            "  mawqaa TEXT," +
            "  raqemhatef TEXT," +
            "  se3r REAL" +
            ")",
            "CREATE TABLE IF NOT EXISTS rousoum_aqaria (" +
            "  id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "  raqm INTEGER," +
            "  rasmaqari TEXT," +
            "  wilaya TEXT," +
            "  mentaqa TEXT" +
            ")"
        };
        try (Statement stmt = connection.createStatement()) {
            for (String sql : createStatements) stmt.execute(sql);
        } catch (SQLException e) {
            showError("خطأ", "فشل إنشاء جداول قاعدة البيانات: " + e.getMessage());
        }
    }

    // ============================================
    // TABLE COLUMN CONFIGURATION
    // ============================================

    @SuppressWarnings("unchecked")
    private void configureMilafatTable() {
        List<TableColumn<Milafat, ?>> cols = milaftable.getColumns();
        if (cols.size() < 4) return;
        ((TableColumn<Milafat, Integer>) cols.get(0)).setCellValueFactory(
            d -> new javafx.beans.property.SimpleIntegerProperty(d.getValue().getRaqm()).asObject());
        ((TableColumn<Milafat, String>) cols.get(1)).setCellValueFactory(
            d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getTalebkhedma()));
        ((TableColumn<Milafat, String>) cols.get(2)).setCellValueFactory(
            d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getMawqaa()));
        ((TableColumn<Milafat, String>) cols.get(3)).setCellValueFactory(
            d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getRasmaqari()));
    }

    @SuppressWarnings("unchecked")
    private void configureFawatirTable() {
        List<TableColumn<Fawatir, ?>> cols = tablefawatir.getColumns();
        if (cols.size() < 4) return;
        ((TableColumn<Fawatir, Integer>) cols.get(0)).setCellValueFactory(
            d -> new javafx.beans.property.SimpleIntegerProperty(d.getValue().getFacture()).asObject());
        ((TableColumn<Fawatir, String>) cols.get(1)).setCellValueFactory(
            d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getFatricule()));
        ((TableColumn<Fawatir, String>) cols.get(2)).setCellValueFactory(
            d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getNomduclient()));
        ((TableColumn<Fawatir, String>) cols.get(3)).setCellValueFactory(
            d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getDate()));
    }

    @SuppressWarnings("unchecked")
    private void configureKhadamatTable() {
        if (tablekhadamat == null) return;
        List<TableColumn<khadamatukhra, ?>> cols = tablekhadamat.getColumns();
        if (cols.size() < 5) return;
        ((TableColumn<khadamatukhra, String>) cols.get(0)).setCellValueFactory(
            d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getNawakhedma()));
        ((TableColumn<khadamatukhra, String>) cols.get(1)).setCellValueFactory(
            d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getName()));
        ((TableColumn<khadamatukhra, String>) cols.get(2)).setCellValueFactory(
            d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getMawqaa()));
        ((TableColumn<khadamatukhra, String>) cols.get(3)).setCellValueFactory(
            d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getRaqemhatef()));
        ((TableColumn<khadamatukhra, Double>) cols.get(4)).setCellValueFactory(
            d -> new javafx.beans.property.SimpleDoubleProperty(d.getValue().getSe3r()).asObject());
    }

    @SuppressWarnings("unchecked")
    private void configureRousoumTable() {
        if (tablerousoum == null) return;
        List<TableColumn<Rousoum, ?>> cols = tablerousoum.getColumns();
        if (cols.size() < 4) return;
        ((TableColumn<Rousoum, Integer>) cols.get(0)).setCellValueFactory(
            d -> new javafx.beans.property.SimpleIntegerProperty(d.getValue().getRaqm()).asObject());
        ((TableColumn<Rousoum, String>) cols.get(1)).setCellValueFactory(
            d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getRasmaqari()));
        ((TableColumn<Rousoum, String>) cols.get(2)).setCellValueFactory(
            d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getWilaya()));
        ((TableColumn<Rousoum, String>) cols.get(3)).setCellValueFactory(
            d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getMentaqa()));
    }

    // ============================================
    // SAVE OPERATIONS
    // ============================================

    @FXML
    private void savemilaf() {
        String raqmStr = raqem_milaf.getText().trim();
        String sanaStr = sana_milaf.getText().trim();
        if (raqmStr.isEmpty() || sanaStr.isEmpty()) {
            showError("حقول مطلوبة", "الرقم والسنة مطلوبان.");
            return;
        }
        int raqm, year;
        try {
            raqm = Integer.parseInt(raqmStr);
            year = Integer.parseInt(sanaStr);
        } catch (NumberFormatException e) {
            showError("خطأ في الإدخال", "الرقم والسنة يجب أن يكونا أرقاماً صحيحة.");
            return;
        }
        String sql = "INSERT INTO milafat (raqm, year, talebkhedma, mentaraf, maaloumet, mawqaa, rasmaqari, mulahadhat) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, raqm);
            ps.setInt(2, year);
            ps.setString(3, talebkhedma.getText().trim());
            ps.setString(4, mentaraf.getText().trim());
            ps.setString(5, maloumet.getText().trim());
            ps.setString(6, mawqaa.getText().trim());
            ps.setString(7, rasmaqari.getText().trim());
            ps.setString(8, molahada.getText().trim());
            ps.executeUpdate();
            clearmilaf();
            backtomilaf();
            loadMilafat();
        } catch (SQLException e) {
            showError("خطأ في الحفظ", "فشل حفظ الملف: " + e.getMessage());
        }
    }

    @FXML
    private void savefawatir() {
        String nomStr = nomclientfawatir.getText().trim();
        String factureStr = factureclientfawatir.getText().trim();
        if (nomStr.isEmpty() || factureStr.isEmpty()) {
            showError("حقول مطلوبة", "اسم العميل ورقم الفاتورة مطلوبان.");
            return;
        }
        int facture;
        try {
            facture = Integer.parseInt(factureStr);
        } catch (NumberFormatException e) {
            showError("خطأ في الإدخال", "رقم الفاتورة يجب أن يكون رقماً صحيحاً.");
            return;
        }
        String sql = "INSERT INTO fawatir (nomduclient, fatricule, facture, date) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, nomStr);
            ps.setString(2, matriculeclientfawatir.getText().trim());
            ps.setInt(3, facture);
            ps.setString(4, datefawatir.getText().trim());
            ps.executeUpdate();
            backtofawatir();
            loadFawatir();
        } catch (SQLException e) {
            showError("خطأ في الحفظ", "فشل حفظ الفاتورة: " + e.getMessage());
        }
    }

    @FXML
    private void savekhadamat() {
        String nawStr = khedmatype.getText().trim();
        if (nawStr.isEmpty()) {
            showError("حقل مطلوب", "نوع الخدمة مطلوب.");
            return;
        }
        double prix = 0;
        try {
            String prixStr = khedmaprix.getText().trim();
            if (!prixStr.isEmpty()) prix = Double.parseDouble(prixStr);
        } catch (NumberFormatException e) {
            showError("خطأ في الإدخال", "السعر يجب أن يكون رقماً.");
            return;
        }
        String sql = "INSERT INTO khadamat_ukhra (nawakhedma, name, mawqaa, raqemhatef, se3r) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, nawStr);
            ps.setString(2, esmkhedma.getText().trim());
            ps.setString(3, khedmamawqaa.getText().trim());
            ps.setString(4, khedmaraqmtalifun.getText().trim());
            ps.setDouble(5, prix);
            ps.executeUpdate();
            clearkhadamat();
            backtokhadamat();
            loadKhadamat();
        } catch (SQLException e) {
            showError("خطأ في الحفظ", "فشل حفظ الخدمة: " + e.getMessage());
        }
    }

    @FXML
    private void saverousoum() {
        String raqmStr = rasmraqm.getText().trim();
        if (raqmStr.isEmpty()) {
            showError("حقل مطلوب", "الرقم مطلوب.");
            return;
        }
        int raqm;
        try {
            raqm = Integer.parseInt(raqmStr);
        } catch (NumberFormatException e) {
            showError("خطأ في الإدخال", "الرقم يجب أن يكون رقماً صحيحاً.");
            return;
        }
        String sql = "INSERT INTO rousoum_aqaria (raqm, rasmaqari, wilaya, mentaqa) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, raqm);
            ps.setString(2, rasmaqariprimary.getText().trim());
            ps.setString(3, rasmwileya.getText().trim());
            ps.setString(4, rasmmentaqa.getText().trim());
            ps.executeUpdate();
            clearrousoum();
            backtorousoum();
            loadRousoum();
        } catch (SQLException e) {
            showError("خطأ في الحفظ", "فشل حفظ الرسم العقاري: " + e.getMessage());
        }
    }

    // ============================================
    // LOAD / DISPLAY OPERATIONS
    // ============================================

    private void loadMilafat() {
        ObservableList<Milafat> data = FXCollections.observableArrayList();
        String sql = "SELECT raqm, year, talebkhedma, mentaraf, maaloumet, mawqaa, rasmaqari, mulahadhat FROM milafat";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                data.add(new Milafat(
                    rs.getInt("raqm"), rs.getInt("year"),
                    rs.getString("talebkhedma"), rs.getString("mentaraf"),
                    rs.getString("maaloumet"), rs.getString("mawqaa"),
                    rs.getString("rasmaqari"), rs.getString("mulahadhat")
                ));
            }
        } catch (SQLException e) {
            showError("خطأ في التحميل", "فشل تحميل الملفات: " + e.getMessage());
        }
        milaftable.setItems(data);
    }

    private void loadFawatir() {
        ObservableList<Fawatir> data = FXCollections.observableArrayList();
        String sql = "SELECT nomduclient, fatricule, facture, date FROM fawatir";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                data.add(new Fawatir(
                    rs.getString("nomduclient"), rs.getString("fatricule"),
                    rs.getInt("facture"), rs.getString("date")
                ));
            }
        } catch (SQLException e) {
            showError("خطأ في التحميل", "فشل تحميل الفواتير: " + e.getMessage());
        }
        tablefawatir.setItems(data);
    }

    private void loadKhadamat() {
        if (tablekhadamat == null) return;
        ObservableList<khadamatukhra> data = FXCollections.observableArrayList();
        String sql = "SELECT nawakhedma, name, mawqaa, raqemhatef, se3r FROM khadamat_ukhra";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                data.add(new khadamatukhra(
                    rs.getString("nawakhedma"), rs.getString("name"),
                    rs.getString("mawqaa"), rs.getString("raqemhatef"),
                    rs.getDouble("se3r")
                ));
            }
        } catch (SQLException e) {
            showError("خطأ في التحميل", "فشل تحميل الخدمات: " + e.getMessage());
        }
        tablekhadamat.setItems(data);
    }

    private void loadRousoum() {
        if (tablerousoum == null) return;
        ObservableList<Rousoum> data = FXCollections.observableArrayList();
        String sql = "SELECT raqm, rasmaqari, wilaya, mentaqa FROM rousoum_aqaria";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                data.add(new Rousoum(
                    rs.getInt("raqm"), rs.getString("rasmaqari"),
                    rs.getString("wilaya"), rs.getString("mentaqa")
                ));
            }
        } catch (SQLException e) {
            showError("خطأ في التحميل", "فشل تحميل الرسوم العقارية: " + e.getMessage());
        }
        tablerousoum.setItems(data);
    }

    // ============================================
    // NAVIGATION
    // ============================================

    private void setActiveNavButton(Button activeButton) {
        for (Button button : navButtons) button.getStyleClass().remove(ACTIVE_CLASS);
        if (activeButton != null && !activeButton.getStyleClass().contains(ACTIVE_CLASS))
            activeButton.getStyleClass().add(ACTIVE_CLASS);
    }

    @FXML private void handleRealEstateDrawings() { navigateToRealEstateFees(); }
    @FXML private void handleOtherServices() { navigateToOtherServices(); }
    @FXML private void handleFiles() { navigateToFiles(); }
    @FXML private void handleInvoices() { navigateToInvoices(); }

    @FXML
    private void navigateToHome() {
        setActiveNavButton(navHome);
        for (AnchorPane page : pages) page.setVisible(false);
        raisia.setVisible(true);
    }

    @FXML
    private void navigateToFiles() {
        setActiveNavButton(navFiles);
        raisia.setVisible(false);
        for (AnchorPane page : pages) page.setVisible(false);
        crudmilaf.setVisible(false);
        affichermilaf.setVisible(true);
        milafat.setVisible(true);
        loadMilafat();
    }

    @FXML
    private void navigateToInvoices() {
        setActiveNavButton(navInvoices);
        raisia.setVisible(false);
        for (AnchorPane page : pages) page.setVisible(false);
        fawatir.setVisible(true);
        afficherfawatir.setVisible(true);
        crudfawatir.setVisible(false);
        crudfawatir1.setVisible(true);
        crudfawatir2.setVisible(false);
        loadFawatir();
    }

    @FXML
    private void navigateToOtherServices() {
        setActiveNavButton(navOtherServices);
        raisia.setVisible(false);
        for (AnchorPane page : pages) page.setVisible(false);
        khadamet_ukhra.setVisible(true);
        crudkhadamat.setVisible(false);
        affichekhadamat.setVisible(true);
        loadKhadamat();
    }

    @FXML
    private void navigateToRealEstateFees() {
        setActiveNavButton(navRealEstateFees);
        raisia.setVisible(false);
        for (AnchorPane page : pages) page.setVisible(false);
        rousoum.setVisible(true);
        crudrousoum.setVisible(false);
        afficherrousoum.setVisible(true);
        loadRousoum();
    }

    // ============================================
    // CRUD PANEL SHOW / HIDE
    // ============================================

    @FXML void idhafatmilaf() {
        crudmilaf.setVisible(true);
        affichermilaf.setVisible(false);
    }

    @FXML private void backtomilaf() {
        crudmilaf.setVisible(false);
        affichermilaf.setVisible(true);
    }

    @FXML void clearmilaf() {
        for (TextField f : milafaFields) if (f != null) f.clear();
    }

    @FXML void idhafatfawatir() {
        crudfawatir.setVisible(true);
        afficherfawatir.setVisible(false);
    }

    @FXML private void backtofawatir() {
        crudfawatir.setVisible(false);
        afficherfawatir.setVisible(true);
        for (TextField f : fawatirFields) if (f != null) f.clear();
    }

    @FXML void clearfawatir1() {
        for (TextField f : fawatirFields) if (f != null) f.clear();
    }

    @FXML void nextcrudfawatirbutt() {
        savefawatir();
    }

    @FXML void idhafatkhadamat() {
        crudkhadamat.setVisible(true);
        affichekhadamat.setVisible(false);
    }

    @FXML void backtokhadamat() {
        crudkhadamat.setVisible(false);
        affichekhadamat.setVisible(true);
    }

    @FXML void clearkhadamat() {
        for (TextField f : khadamatFields) if (f != null) f.clear();
    }

    @FXML void idhafatrousoum() {
        crudrousoum.setVisible(true);
        afficherrousoum.setVisible(false);
    }

    @FXML void backtorousoum() {
        crudrousoum.setVisible(false);
        afficherrousoum.setVisible(true);
    }

    @FXML void clearrousoum() {
        for (TextField f : rousoumFields) if (f != null) f.clear();
    }

    // ============================================
    // UTILITIES
    // ============================================

    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
