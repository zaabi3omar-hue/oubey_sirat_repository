package com.desktop_app;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.Year;
import java.time.format.DateTimeFormatter;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputControl;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

/**
 * Controller for the Primary (Home) view
 * Handles navigation and button state management
 */
public class PrimaryController {
    // navigate stuff
        @FXML private Button navHome;
        @FXML private Button navFiles;
        @FXML private Button navInvoices;
        @FXML private Button navOtherServices;
        @FXML private Button navRealEstateFees;
    //crud stuff
        //milaf crud
            //crud buttons
                @FXML private Button idhafatmilaf;
                @FXML private Button clearmilaf;
        
            //crud Achropanes
                @FXML private AnchorPane crudmilaf;
                    //form crud milaf
                        @FXML private TextField milaf_code;
                        @FXML private TextField milaf_annee;
                        @FXML private TextField milaf_nomprenom;
                        @FXML private TextField milaf_telephone;
                        @FXML private TextField milaf_mentaraf;
                        @FXML private TextField milaf_gouvernat;
                        @FXML private TextField milaf_localisation;
                        @FXML private TextField milaf_rasmaqari;
                        private List<TextField> milafaFields;
                @FXML private AnchorPane affichermilaf;
                @FXML private AnchorPane milafatDetailPane;
                    @FXML private Label milafDetailCode;
                    @FXML private Label milafDetailAnnee;
                    @FXML private Label milafDetailNom;
                    @FXML private Label milafDetailTel;
                    @FXML private Label milafDetailMentaraf;
                    @FXML private Label milafDetailGouvernat;
                    @FXML private Label milafDetailLocalisation;
                    @FXML private Label milafDetailRasm;
                //crud tables milaf
                    @FXML private TableView<Milafat> tableMilafat;
                    @FXML private TableColumn<Milafat, Number> colMilafCode;
                    @FXML private TableColumn<Milafat, Number> colMilafAnnee;
                    @FXML private TableColumn<Milafat, String> colMilafNom;
                    @FXML private TableColumn<Milafat, String> colMilafGouvernat;
                    @FXML private TableColumn<Milafat, String> colMilafMentaraf;
                    @FXML private TableColumn<Milafat, String> colMilafRasm;
                    @FXML private TableColumn<Milafat, Void> colMilafRasmLink;
                    @FXML private TextField searchMilafat;
                    private ObservableList<Milafat> milafatList;
                    private FilteredList<Milafat> milafatFiltered;
                    private Milafat selectedMilaf;







            //crud fawatir
                //crud buttons
                    @FXML private Button idhafatfawatir;
                    @FXML private Button ouvrirpdffawatir;
                    @FXML private Button modifierfawatir;
                    @FXML private Button supprimerfawatir;
                    @FXML private Button backtofawatir;
                    @FXML private Button clearfawatir1;
                    @FXML private Button nextcrudfawatirbutt;
                    @FXML private Button savefawatirbtn;
                    @FXML private Button exportselectedfawatirpdfbtn;
                //crud Anchropane
                    @FXML private AnchorPane afficherfawatir;
                    @FXML private AnchorPane crudfawatir;
                    //crud form fawatir
                        @FXML private TextField nomclientfawatir;
                        @FXML private TextField matriculeclientfawatir;
                        @FXML private TextField factureclientfawatir;
                        @FXML private TextField datefawatir;
                        @FXML private TextField nomclientfawatirInput;
                        @FXML private TextField matriculeclientfawatirInput;
                        @FXML private TextField factureclientfawatirInput;
                        @FXML private TextField datefawatirInput;
                        @FXML private TextArea designationfawatirInput;
                        @FXML private TextArea qtefawatirInput;
                        @FXML private TextArea puhtfawatirInput;
                        @FXML private TextField tvafawatirInput;
                        @FXML private TextField timbrefawatirInput;
                        private List<TextInputControl> fawatirFields;
                    @FXML private AnchorPane nextcrudfawatir;
                    @FXML private AnchorPane crudfawatir1;
                    @FXML private AnchorPane crudfawatir2;
                //table fawatirq
                    @FXML private TableView<Fawatir> tablefawatir;
                    private ObservableList<Fawatir> fawatirList;
                    private Fawatir selectedFawatir;
                    @FXML private AnchorPane invoicePreviewPane;
                    @FXML private Label previewDate;
                    @FXML private Label previewFactureNumber;
                    @FXML private Label previewClientLabel;
                    @FXML private Label previewClientName;
                    @FXML private Label previewMatriculeLabel;
                    @FXML private Label previewMatricule;
                    @FXML private AnchorPane previewClientBubble;
                    @FXML private VBox previewQuantityBox;
                    @FXML private VBox previewDesignationBox;
                    @FXML private VBox previewTvaRateBox;
                    @FXML private VBox previewPuhtBox;
                    @FXML private VBox previewPthtBox;
                    @FXML private Label previewAssietteLabel;
                    @FXML private Label previewAssiette;
                    @FXML private Label previewMontantTva;
                    @FXML private Label previewTotalHt;
                    @FXML private Label previewTotalTva;
                    @FXML private Label previewTotalTtc;
                    @FXML private Label previewTimbre;
                    @FXML private Label previewNetAPayer;
                    @FXML private Label previewAmountSummary;


                // crud khadamat ukhra
                    //crud buttons
                        @FXML private Button idhafatkhadamat;
                        @FXML private Button backtokhadamat;
                        @FXML private Button clearkhadamat;
                    //crud anchropanes khadamat
                        @FXML private AnchorPane crudkhadamat;
                        //crud khadamat form
                            @FXML private TextField khedmatype;
                            @FXML private TextField esmkhedma;
                            @FXML private TextField khedmamawqaa;
                            @FXML private TextField khedmaraqmtalifun;
                            @FXML private TextField khedmaprix;
                            private List<TextField> khadamatFields;

                        @FXML private AnchorPane affichekhadamat;
                        @FXML private AnchorPane khadamatDetailPane;
                            @FXML private Label khadDetailType;
                            @FXML private Label khadDetailName;
                            @FXML private Label khadDetailMawqaa;
                            @FXML private Label khadDetailPhone;
                            @FXML private Label khadDetailPrice;
                        @FXML private TextField searchKhadamat;
                        @FXML private TableView<Khadamatukhra> tableKhadamat;
                        @FXML private TableColumn<Khadamatukhra, String> colKhadType;
                        @FXML private TableColumn<Khadamatukhra, String> colKhadName;
                        @FXML private TableColumn<Khadamatukhra, String> colKhadMawqaa;
                        @FXML private TableColumn<Khadamatukhra, String> colKhadPhone;
                        @FXML private TableColumn<Khadamatukhra, Number> colKhadPrix;
                        private ObservableList<Khadamatukhra> khadamatList;
                        private FilteredList<Khadamatukhra> khadamatFiltered;
                        private Khadamatukhra selectedKhadama;

                //crud rousoum aqaria
                    //crud buttons
                        @FXML private Button clearrousoum;
                        @FXML private Button idhafatrousoum;
                        @FXML private Button backtorousoum;
                    //crud anchropanes rousoum
                        @FXML private AnchorPane crudrousoum;
                        //crud rousoum fileds
                            @FXML private TextField rasmraqm;
                            @FXML private TextField rasmaqariprimary;
                            @FXML private TextField rasmwileya;
                            @FXML private TextField rasmmentaqa;
                            @FXML private VBox dwgFilesContainer;
                            @FXML private VBox photoFilesContainer;
                            private ObservableList<String> rousoumDwgPaths = FXCollections.observableArrayList();
                            private ObservableList<String> rousoumPhotoPaths = FXCollections.observableArrayList();
                            private List<TextField> rousoumFields;
                        @FXML private AnchorPane afficherrousoum;
                        @FXML private AnchorPane rasmaqarifileanchropane;
                        @FXML private GridPane rousoumDetailPanel;
                        @FXML private Label rousoumDetailRaqm;
                        @FXML private Label rousoumDetailRasm;
                        @FXML private Label rousoumDetailWilaya;
                        @FXML private Label rousoumDetailMentaqa;
                        @FXML private VBox detailDwgList;
                        @FXML private VBox detailPhotoList;
                        @FXML private HBox searchRousoumHBox;
                        @FXML private TextField searchRousoum;
                        @FXML private TableView<Rousoum> tableRousoum;
                        @FXML private TableColumn<Rousoum, Number> colRousRaqm;
                        @FXML private TableColumn<Rousoum, String> colRousRasm;
                        @FXML private TableColumn<Rousoum, String> colRousWilaya;
                        @FXML private TableColumn<Rousoum, String> colRousMentaqa;
                        private ObservableList<Rousoum> rousoumList;
                        private FilteredList<Rousoum> rousoumFiltered;
                        private Rousoum selectedRousoum;


    //pages stuff
        @FXML private AnchorPane milafat;
        @FXML private GridPane raisia;
        @FXML private AnchorPane fawatir;
        @FXML private AnchorPane khadamet_ukhra;
        @FXML private AnchorPane rousoum;
    

    private List<Button> navButtons;
    private List<AnchorPane> pages;
    private static final String ACTIVE_CLASS = "nav-button-active";
    private static final DateTimeFormatter FAWATIR_DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private Label previewAmountCaption;

    /**
     * Initialize method called after FXML loading
     */
    @FXML
    public void initialize() {
        Connection connection;
        connection = Sqliteconnection.Connector();
        if(connection == null) System.exit(1);

        // lista mtaa el buttons
        navButtons = new ArrayList<>();
        navButtons.add(navHome);
        navButtons.add(navFiles);
        navButtons.add(navInvoices);
        navButtons.add(navOtherServices);
        navButtons.add(navRealEstateFees);
        // lista mtaa el pages
        pages = new ArrayList<>();
        pages.add(milafat);
        pages.add(fawatir);
        pages.add(khadamet_ukhra);
        pages.add(rousoum);
        for(AnchorPane page : pages)
        {
            page.setVisible(false);
        }
        raisia.setVisible(true);


        // milafet fields list
        milafaFields = new ArrayList<>();
        milafaFields.add(milaf_code);
        milafaFields.add(milaf_annee);
        milafaFields.add(milaf_nomprenom);
        milafaFields.add(milaf_telephone);
        milafaFields.add(milaf_mentaraf);
        milafaFields.add(milaf_gouvernat);
        milafaFields.add(milaf_localisation);
        milafaFields.add(milaf_rasmaqari);

        // fawatir fields list
        fawatirFields = new ArrayList<>();
        fawatirFields.add(nomclientfawatirInput);
        fawatirFields.add(matriculeclientfawatirInput);
        fawatirFields.add(factureclientfawatirInput);
        fawatirFields.add(datefawatirInput);
        fawatirFields.add(designationfawatirInput);
        fawatirFields.add(qtefawatirInput);
        fawatirFields.add(puhtfawatirInput);
        fawatirFields.add(tvafawatirInput);
        fawatirFields.add(timbrefawatirInput);
        // khadamat fields list
        khadamatFields = new ArrayList<>();
        khadamatFields.add(khedmatype);
        khadamatFields.add(khedmamawqaa);
        khadamatFields.add(khedmaraqmtalifun);
        khadamatFields.add(khedmaprix);
        khadamatFields.add(esmkhedma);
        // rousoum aqaria firlds list
        rousoumFields = new ArrayList<>();
        rousoumFields.add(rasmraqm);
        rousoumFields.add(rasmaqariprimary);
        rousoumFields.add(rasmwileya);
        rousoumFields.add(rasmmentaqa);

        // Milafat table setup
        milafatList = FXCollections.observableArrayList();
        milafatFiltered = new FilteredList<>(milafatList, m -> true);
        createMilafatTableIfNotExists();
        colMilafCode.setCellValueFactory(new PropertyValueFactory<>("code"));
        colMilafAnnee.setCellValueFactory(new PropertyValueFactory<>("annee"));
        colMilafNom.setCellValueFactory(new PropertyValueFactory<>("nomPrenom"));
        colMilafGouvernat.setCellValueFactory(new PropertyValueFactory<>("gouvernat"));
        colMilafMentaraf.setCellValueFactory(new PropertyValueFactory<>("mentaraf"));
        colMilafRasm.setCellValueFactory(new PropertyValueFactory<>("rasmaqari"));
        colMilafRasmLink.setCellFactory(col -> new javafx.scene.control.TableCell<Milafat, Void>() {
            private final Button btn = new Button("عرض ←");
            {
                btn.setStyle("-fx-background-color: #403f6d; -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 8px; -fx-cursor: hand; -fx-padding: 4px 8px;");
                btn.setOnAction(e -> {
                    Milafat m = getTableView().getItems().get(getIndex());
                    if (m != null) goToRousoumIfMatchingRasmaqari(m.getRasmaqari());
                });
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) { setGraphic(null); return; }
                Milafat m = getTableView().getItems().get(getIndex());
                boolean hasMatch = m != null && m.getRasmaqari() != null && !m.getRasmaqari().trim().isEmpty()
                        && rousoumList.stream().anyMatch(r -> m.getRasmaqari().trim().equals(r.getRasmaqari() != null ? r.getRasmaqari().trim() : ""));
                setGraphic(hasMatch ? btn : null);
            }
        });
        tableMilafat.setItems(milafatFiltered);
        tableMilafat.setOnMouseClicked(e -> {
            if (e.getClickCount() == 2) {
                Milafat m = tableMilafat.getSelectionModel().getSelectedItem();
                if (m != null) showMilafatDetail(m);
            }
        });
        if (searchMilafat != null) {
            searchMilafat.textProperty().addListener((o, oldVal, newVal) -> filterMilafatTable());
        }

        // Fawatir table setup
        fawatirList = FXCollections.observableArrayList();
        createFawatirTableIfNotExists();
        initializeFawatirTable();
        initializeFawatirForm();

        // Khadamat table setup
        khadamatList = FXCollections.observableArrayList();
        khadamatFiltered = new FilteredList<>(khadamatList, k -> true);
        createKhadamatTableIfNotExists();
        colKhadType.setCellValueFactory(new PropertyValueFactory<>("nawakhedma"));
        colKhadName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colKhadMawqaa.setCellValueFactory(new PropertyValueFactory<>("mawqaa"));
        colKhadPhone.setCellValueFactory(new PropertyValueFactory<>("raqemhatef"));
        colKhadPrix.setCellValueFactory(new PropertyValueFactory<>("se3r"));
        tableKhadamat.setItems(khadamatFiltered);
        tableKhadamat.setOnMouseClicked(e -> {
            if (e.getClickCount() == 2) {
                Khadamatukhra k = tableKhadamat.getSelectionModel().getSelectedItem();
                if (k != null) showKhadamatDetail(k);
            }
        });
        if (searchKhadamat != null) {
            searchKhadamat.textProperty().addListener((o, oldVal, newVal) -> filterKhadamatTable());
        }

        // Rousoum table setup
        rousoumList = FXCollections.observableArrayList();
        rousoumFiltered = new FilteredList<>(rousoumList, r -> true);
        createRousoumTableIfNotExists();
        colRousRaqm.setCellValueFactory(new PropertyValueFactory<>("raqm"));
        colRousRasm.setCellValueFactory(new PropertyValueFactory<>("rasmaqari"));
        colRousWilaya.setCellValueFactory(new PropertyValueFactory<>("wilaya"));
        colRousMentaqa.setCellValueFactory(new PropertyValueFactory<>("mentaqa"));
        tableRousoum.setItems(rousoumFiltered);
        tableRousoum.setOnMouseClicked(e -> {
            if (e.getClickCount() == 2) {
                Rousoum r = tableRousoum.getSelectionModel().getSelectedItem();
                if (r != null) updateRousoumDetailPanel(r);
            }
        });
        if (searchRousoum != null) {
            searchRousoum.textProperty().addListener((o, oldVal, newVal) -> filterRousoumTable());
        }
        setActiveNavButton(navHome);
    }

    @SuppressWarnings("unchecked")
    private void initializeFawatirTable() {
        if (tablefawatir == null) return;

        List<TableColumn<Fawatir, ?>> columns = tablefawatir.getColumns();
        if (columns.size() >= 4) {
            TableColumn<Fawatir, String> factureColumn = (TableColumn<Fawatir, String>) columns.get(0);
            TableColumn<Fawatir, String> matriculeColumn = (TableColumn<Fawatir, String>) columns.get(1);
            TableColumn<Fawatir, String> clientColumn = (TableColumn<Fawatir, String>) columns.get(2);
            TableColumn<Fawatir, String> dateColumn = (TableColumn<Fawatir, String>) columns.get(3);

            factureColumn.setText("رقم الفاتورة");
            matriculeColumn.setText("المعرف الجبائي");
            clientColumn.setText("اسم الحريف");
            dateColumn.setText("التاريخ");

            factureColumn.setCellValueFactory(new PropertyValueFactory<>("facture"));
            matriculeColumn.setCellValueFactory(new PropertyValueFactory<>("matricule"));
            clientColumn.setCellValueFactory(new PropertyValueFactory<>("nomduclient"));
            dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        }

        tablefawatir.setItems(fawatirList);
        tablefawatir.getSelectionModel().selectedItemProperty().addListener((o, oldVal, newVal) -> updateFawatirActionButtons());
        tablefawatir.setOnMouseClicked(e -> {
            if (e.getClickCount() == 2) {
                Fawatir facture = tablefawatir.getSelectionModel().getSelectedItem();
                if (facture != null) {
                    ouvrirFawatirPdf();
                }
            }
        });
        updateFawatirActionButtons();
    }

    private void initializeFawatirForm() {
        if (crudfawatir1 != null) {
            crudfawatir1.setVisible(false);
            crudfawatir1.setManaged(false);
        }
        if (crudfawatir2 != null) {
            crudfawatir2.setVisible(false);
            crudfawatir2.setManaged(false);
        }
        if (nextcrudfawatirbutt != null) {
            nextcrudfawatirbutt.setVisible(false);
            nextcrudfawatirbutt.setManaged(false);
        }
        if (clearfawatir1 != null) {
            clearfawatir1.setVisible(false);
            clearfawatir1.setManaged(false);
        }

        configureInvoiceTopSection();
        configureInvoiceLinesGrid();
        configureInvoiceBottomSection();

        for (TextInputControl field : fawatirFields) {
            if (field != null) {
                field.textProperty().addListener((o, oldVal, newVal) -> refreshFawatirPreview());
            }
        }

        resetFawatirForm();
        updateFawatirFormMode();
        loadFawatirFromDb();
    }

    private void createFawatirTableIfNotExists() {
        String sql = "CREATE TABLE IF NOT EXISTS fawatir ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "facture TEXT NOT NULL, "
                + "matricule TEXT, "
                + "client_name TEXT, "
                + "invoice_date TEXT, "
                + "designation TEXT, "
                + "quantity REAL, "
                + "puht REAL, "
                + "tva_rate REAL, "
                + "timbre REAL, "
                + "pdf_path TEXT)";
        try (Connection conn = Sqliteconnection.Connector();
             Statement st = conn != null ? conn.createStatement() : null) {
            if (st != null) st.executeUpdate(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadFawatirFromDb() {
        if (fawatirList == null) return;
        fawatirList.clear();
        String sql = "SELECT id, facture, matricule, client_name, invoice_date, designation, quantity, puht, tva_rate, timbre, pdf_path "
                + "FROM fawatir ORDER BY id DESC";
        try (Connection conn = Sqliteconnection.Connector();
             PreparedStatement ps = conn != null ? conn.prepareStatement(sql) : null;
             ResultSet rs = ps != null ? ps.executeQuery() : null) {
            if (rs != null) {
                while (rs.next()) {
                    List<Designation> designations = parseStoredDesignations(
                            rs.getString("designation"),
                            rs.getString("quantity"),
                            rs.getString("puht"));
                    fawatirList.add(new Fawatir(
                            rs.getInt("id"),
                            rs.getString("client_name"),
                            rs.getString("matricule"),
                            rs.getString("facture"),
                            rs.getString("invoice_date"),
                            designations,
                            rs.getDouble("tva_rate"),
                            rs.getDouble("timbre"),
                            rs.getString("pdf_path")));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        updateFawatirActionButtons();
    }

    private int saveFawatirToDb(Fawatir facture) throws SQLException {
        String sql = "INSERT INTO fawatir (facture, matricule, client_name, invoice_date, designation, quantity, puht, tva_rate, timbre, pdf_path) "
                + "VALUES (?,?,?,?,?,?,?,?,?,?)";
        try (Connection conn = Sqliteconnection.Connector();
             PreparedStatement ps = conn != null ? conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS) : null) {
            if (ps == null) {
                throw new SQLException("تعذر الاتصال بقاعدة البيانات.");
            }
            ps.setString(1, facture.getFacture());
            ps.setString(2, facture.getMatricule());
            ps.setString(3, facture.getNomduclient());
            ps.setString(4, facture.getDate());
            ps.setString(5, facture.getDesignationText());
            ps.setString(6, facture.getQuantityText());
            ps.setString(7, facture.getPuhtText());
            ps.setDouble(8, facture.getTvaRate());
            ps.setDouble(9, facture.getTimbre());
            ps.setString(10, facture.getPdfPath());
            ps.executeUpdate();

            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys != null && generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                }
            }

            throw new SQLException("تم حفظ الفاتورة لكن تعذر قراءة المعرف الجديد.");
        }
    }

    private int updateFawatirInDb(Fawatir facture) throws SQLException {
        String sql = "UPDATE fawatir SET facture=?, matricule=?, client_name=?, invoice_date=?, designation=?, quantity=?, puht=?, tva_rate=?, timbre=?, pdf_path=? "
                + "WHERE id=?";
        try (Connection conn = Sqliteconnection.Connector();
             PreparedStatement ps = conn != null ? conn.prepareStatement(sql) : null) {
            if (ps == null) {
                throw new SQLException("تعذر الاتصال بقاعدة البيانات.");
            }
            ps.setString(1, facture.getFacture());
            ps.setString(2, facture.getMatricule());
            ps.setString(3, facture.getNomduclient());
            ps.setString(4, facture.getDate());
            ps.setString(5, facture.getDesignationText());
            ps.setString(6, facture.getQuantityText());
            ps.setString(7, facture.getPuhtText());
            ps.setDouble(8, facture.getTvaRate());
            ps.setDouble(9, facture.getTimbre());
            ps.setString(10, facture.getPdfPath());
            ps.setInt(11, facture.getId());
            ps.executeUpdate();
            return facture.getId();
        }
    }

    private void deleteFawatirFromDb(Fawatir facture) throws SQLException {
        String sql = "DELETE FROM fawatir WHERE id=?";
        try (Connection conn = Sqliteconnection.Connector();
             PreparedStatement ps = conn != null ? conn.prepareStatement(sql) : null) {
            if (ps == null) {
                throw new SQLException("تعذر الاتصال بقاعدة البيانات.");
            }
            ps.setInt(1, facture.getId());
            ps.executeUpdate();
        }
    }

    private int persistFawatirToDb(Fawatir facture) throws SQLException {
        if (selectedFawatir != null && selectedFawatir.getId() > 0) {
            return updateFawatirInDb(new Fawatir(
                    selectedFawatir.getId(),
                    facture.getNomduclient(),
                    facture.getMatricule(),
                    facture.getFacture(),
                    facture.getDate(),
                    facture.getDesignations(),
                    facture.getTvaRate(),
                    facture.getTimbre(),
                    facture.getPdfPath()));
        }
        return saveFawatirToDb(facture);
    }

    private void fillFawatirForm(Fawatir facture) {
        if (facture == null) return;
        if (nomclientfawatirInput != null) nomclientfawatirInput.setText(nonEmpty(facture.getNomduclient(), ""));
        if (matriculeclientfawatirInput != null) matriculeclientfawatirInput.setText(nonEmpty(facture.getMatricule(), ""));
        if (factureclientfawatirInput != null) factureclientfawatirInput.setText(nonEmpty(facture.getFacture(), ""));
        if (datefawatirInput != null) datefawatirInput.setText(nonEmpty(facture.getDate(), ""));
        if (designationfawatirInput != null) designationfawatirInput.setText(facture.getDesignationText());
        if (qtefawatirInput != null) qtefawatirInput.setText(facture.getQuantityText());
        if (puhtfawatirInput != null) puhtfawatirInput.setText(facture.getPuhtText());
        if (tvafawatirInput != null) tvafawatirInput.setText(formatNumber(facture.getTvaRate(), true));
        if (timbrefawatirInput != null) timbrefawatirInput.setText(formatMoney(facture.getTimbre()));
        refreshFawatirPreview();
    }

    private void updateFawatirFormMode() {
        if (savefawatirbtn != null) {
            savefawatirbtn.setText(selectedFawatir == null ? "حفظ الفاتورة" : "حفظ التعديل");
        }
    }

    private void updateFawatirActionButtons() {
        boolean hasSelection = tablefawatir != null && tablefawatir.getSelectionModel().getSelectedItem() != null;
        if (ouvrirpdffawatir != null) ouvrirpdffawatir.setDisable(!hasSelection);
        if (exportselectedfawatirpdfbtn != null) exportselectedfawatirpdfbtn.setDisable(!hasSelection);
        if (modifierfawatir != null) modifierfawatir.setDisable(!hasSelection);
        if (supprimerfawatir != null) supprimerfawatir.setDisable(!hasSelection);
    }

    private void finishFawatirFormSave(int factureId, Alert.AlertType alertType, String message) {
        loadFawatirFromDb();
        selectFawatirById(factureId);
        updateFawatirActionButtons();
        selectedFawatir = null;
        updateFawatirFormMode();
        resetFawatirForm();
        showAlert(alertType, alertType == Alert.AlertType.INFORMATION ? "تم" : "تنبيه", message);
    }

    private void selectFawatirById(int factureId) {
        if (tablefawatir == null || factureId <= 0) {
            return;
        }

        for (Fawatir facture : fawatirList) {
            if (facture.getId() == factureId) {
                tablefawatir.getSelectionModel().select(facture);
                tablefawatir.scrollTo(facture);
                return;
            }
        }

        tablefawatir.getSelectionModel().clearSelection();
    }

    private void resetFawatirForm() {
        for (TextInputControl field : fawatirFields) {
            if (field != null) field.clear();
        }
        if (qtefawatirInput != null) qtefawatirInput.setText("1");
        if (puhtfawatirInput != null) puhtfawatirInput.setText("0.000");
        if (tvafawatirInput != null) tvafawatirInput.setText("19");
        if (timbrefawatirInput != null) timbrefawatirInput.setText("1.000");
        if (datefawatirInput != null) datefawatirInput.setText(LocalDate.now().format(FAWATIR_DATE_FORMAT));
        if (factureclientfawatirInput != null) factureclientfawatirInput.setText(generateNextFactureNumber());
        refreshFawatirPreview();
    }

    private String generateNextFactureNumber() {
        int next = 1;
        String sql = "SELECT COALESCE(MAX(id), 0) + 1 AS next_id FROM fawatir";
        try (Connection conn = Sqliteconnection.Connector();
             PreparedStatement ps = conn != null ? conn.prepareStatement(sql) : null;
             ResultSet rs = ps != null ? ps.executeQuery() : null) {
            if (rs != null && rs.next()) {
                next = rs.getInt("next_id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return String.format("%03d/%d", next, Year.now().getValue());
    }

    private void refreshFawatirPreview() {
        Fawatir facture = buildFawatirFromForm(false);
        applyFawatirPreview(facture);
    }

    private void applyFawatirPreview(Fawatir facture) {
        if (facture == null) return;

        configureInvoiceTopSection();
        configureInvoiceLinesGrid();
        configureInvoiceBottomSection();

        if (previewDate != null) previewDate.setText(nonEmpty(facture.getDate(), LocalDate.now().format(FAWATIR_DATE_FORMAT)));
        if (previewFactureNumber != null) previewFactureNumber.setText("FACTURE N°: " + nonEmpty(facture.getFacture(), "---"));
        if (previewClientName != null) previewClientName.setText(nonEmpty(facture.getNomduclient(), "---"));
        if (previewMatricule != null) previewMatricule.setText(nonEmpty(facture.getMatricule(), "---"));
        refreshPreviewLineBoxes(facture);
        if (previewAssietteLabel != null) previewAssietteLabel.setText(formatRate(facture.getTvaRate()));
        if (previewAssiette != null) previewAssiette.setText(formatMoney(facture.getAssiette()));
        if (previewMontantTva != null) previewMontantTva.setText(formatMoney(facture.getMontantTva()));
        if (previewTotalHt != null) previewTotalHt.setText(formatMoney(facture.getAssiette()));
        if (previewTotalTva != null) previewTotalTva.setText(formatMoney(facture.getMontantTva()));
        if (previewTotalTtc != null) previewTotalTtc.setText(formatMoney(facture.getTotalTtc()));
        if (previewTimbre != null) previewTimbre.setText(formatMoney(facture.getTimbre()));
        if (previewNetAPayer != null) previewNetAPayer.setText(formatMoney(facture.getNetAPayer()));
        if (previewAmountSummary != null) {
            previewAmountSummary.setText(formatAmountInWords(facture.getNetAPayer()));
        }
        if (invoicePreviewPane != null) {
            invoicePreviewPane.applyCss();
            invoicePreviewPane.layout();
        }
    }

    private void configureInvoiceTopSection() {
        if (invoicePreviewPane == null) return;

        if (previewClientBubble != null) {
            previewClientBubble.setLayoutX(245);
            previewClientBubble.setLayoutY(188);
            previewClientBubble.setPrefSize(228, 76);
            previewClientBubble.toBack();
        }

        if (previewClientLabel != null) {
            previewClientLabel.setLayoutX(262);
            previewClientLabel.setLayoutY(202);
            previewClientLabel.setPrefWidth(92);
            previewClientLabel.toFront();
        }

        if (previewClientName != null) {
            previewClientName.setLayoutX(352);
            previewClientName.setLayoutY(202);
            previewClientName.setPrefSize(105, 20);
            previewClientName.setAlignment(Pos.CENTER_RIGHT);
            previewClientName.toFront();
        }

        if (previewMatriculeLabel != null) {
            previewMatriculeLabel.setLayoutX(262);
            previewMatriculeLabel.setLayoutY(227);
            previewMatriculeLabel.setPrefWidth(92);
            previewMatriculeLabel.toFront();
        }

        if (previewMatricule != null) {
            previewMatricule.setLayoutX(352);
            previewMatricule.setLayoutY(227);
            previewMatricule.setPrefSize(105, 20);
            previewMatricule.setAlignment(Pos.CENTER_RIGHT);
            previewMatricule.toFront();
        }
    }

    private void configureInvoiceLinesGrid() {
        if (invoicePreviewPane == null) return;

        GridPane linesGrid = findGridPaneByStyle("invoice-lines-grid");
        if (linesGrid == null) return;

        linesGrid.setLayoutX(15);
        linesGrid.setLayoutY(388);
        linesGrid.setPrefSize(470, 165);
        updateColumnConstraints(linesGrid, 58, 246, 50, 58, 58);
        updateRowConstraints(linesGrid, 32, 133);

        for (Node child : linesGrid.getChildren()) {
            if (!(child instanceof Label)) continue;

            Label label = (Label) child;
            Integer rowIndex = GridPane.getRowIndex(label);
            int row = rowIndex == null ? 0 : rowIndex;
            if (row != 0) continue;

            Integer columnIndex = GridPane.getColumnIndex(label);
            int column = columnIndex == null ? 0 : columnIndex;
            if (column == 0) label.setText("Qt\u00E9");
            if (column == 1) label.setText("D\u00E9signation");
            if (column == 2) label.setText("T.TVA");
            if (column == 3) label.setText("P.U.H.T");
            if (column == 4) label.setText("P.T.H.T");
        }

        linesGrid.toFront();
    }

    private void configureInvoiceBottomSection() {
        if (invoicePreviewPane == null) return;

        GridPane smallSummary = findGridPaneByStyle("invoice-small-summary");
        if (smallSummary != null) {
            smallSummary.setLayoutX(25);
            smallSummary.setLayoutY(560);
            smallSummary.setPrefSize(210, 68);
            updateColumnConstraints(smallSummary, 120, 90);
            updateRowConstraints(smallSummary, 22, 22, 24);
            smallSummary.toFront();
        }

        GridPane totalSummary = findGridPaneByStyle("invoice-total-summary");
        if (totalSummary != null) {
            totalSummary.setLayoutX(249);
            totalSummary.setLayoutY(560);
            totalSummary.setPrefSize(226, 68);
            updateColumnConstraints(totalSummary, 136, 90);
            updateRowConstraints(totalSummary, 22, 22, 24);
            configureTotalSummaryGrid(totalSummary);
            totalSummary.toFront();
        }

        GridPane stampSummary = findGridPaneByStyle("invoice-stamp-summary");
        if (stampSummary != null) {
            stampSummary.setLayoutX(249);
            stampSummary.setLayoutY(636);
            stampSummary.setPrefSize(226, 42);
            updateColumnConstraints(stampSummary, 146, 80);
            updateRowConstraints(stampSummary, 21, 21);
            for (Node child : stampSummary.getChildren()) {
                if (child instanceof Label) {
                    Label label = (Label) child;
                    if (label.getStyleClass().contains("invoice-stamp-label")) {
                        Integer rowIndex = GridPane.getRowIndex(label);
                        if (rowIndex != null && rowIndex == 1) {
                            label.setText("Net à Payer");
                        }
                    }
                }
            }
            configureStampSummaryGrid(stampSummary);
            stampSummary.toFront();
        }

        if (previewAmountSummary != null) {
            previewAmountSummary.setLayoutX(235);
            previewAmountSummary.setLayoutY(687);
            previewAmountSummary.setPrefSize(240, 28);
            previewAmountSummary.setAlignment(Pos.CENTER_LEFT);
            previewAmountSummary.setWrapText(true);
            previewAmountSummary.getStyleClass().remove("invoice-preview-value");
            ensureStyleClass(previewAmountSummary, "invoice-amount-value");
        }

        ensurePreviewAmountCaption();

        List<Label> signatureTitles = new ArrayList<>();
        List<AnchorPane> signatureBoxes = new ArrayList<>();
        for (Node child : invoicePreviewPane.getChildren()) {
            if (child instanceof Label) {
                Label label = (Label) child;
                if (label.getStyleClass().contains("invoice-signature-title")) {
                    signatureTitles.add(label);
                }
            } else if (child instanceof AnchorPane) {
                AnchorPane pane = (AnchorPane) child;
                if (pane.getStyleClass().contains("invoice-signature-box")) {
                    signatureBoxes.add(pane);
                }
            }
        }

        signatureTitles.sort((left, right) -> Double.compare(left.getLayoutX(), right.getLayoutX()));
        signatureBoxes.sort((left, right) -> Double.compare(left.getLayoutX(), right.getLayoutX()));

        if (signatureTitles.size() >= 2) {
            configureSignatureTitle(signatureTitles.get(0), 25, "Signature client");
            configureSignatureTitle(signatureTitles.get(1), 280, "Cachet & signature");
        }

        if (signatureBoxes.size() >= 2) {
            configureSignatureBox(signatureBoxes.get(0), 25);
            configureSignatureBox(signatureBoxes.get(1), 280);
        }
    }

    private GridPane findGridPaneByStyle(String styleClass) {
        for (Node child : invoicePreviewPane.getChildren()) {
            if (child instanceof GridPane) {
                GridPane grid = (GridPane) child;
                if (grid.getStyleClass().contains(styleClass)) {
                    return grid;
                }
            }
        }
        return null;
    }

    private void configureTotalSummaryGrid(GridPane grid) {
        for (Node child : grid.getChildren()) {
            if (!(child instanceof Label)) continue;

            Label label = (Label) child;
            Integer columnIndex = GridPane.getColumnIndex(label);
            Integer rowIndex = GridPane.getRowIndex(label);
            int column = columnIndex == null ? 0 : columnIndex;
            int row = rowIndex == null ? 0 : rowIndex;

            if (column == 0) {
                if (row == 0) label.setText("Total H.T");
                if (row == 1) label.setText("Total TVA");
                if (row == 2) label.setText("Total TTC");
                ensureStyleClass(label, "invoice-total-label");
            } else {
                ensureStyleClass(label, "invoice-total-value");
            }
        }
    }

    private void configureStampSummaryGrid(GridPane grid) {
        for (Node child : grid.getChildren()) {
            if (!(child instanceof Label)) continue;

            Label label = (Label) child;
            Integer columnIndex = GridPane.getColumnIndex(label);
            Integer rowIndex = GridPane.getRowIndex(label);
            int column = columnIndex == null ? 0 : columnIndex;
            int row = rowIndex == null ? 0 : rowIndex;

            if (column == 0) {
                label.setText(row == 0 ? "Droit De Timbre" : "Net à Payer");
                ensureStyleClass(label, "invoice-stamp-label");
            } else {
                ensureStyleClass(label, "invoice-stamp-value");
            }
        }
    }

    private void updateColumnConstraints(GridPane grid, double... widths) {
        for (int i = 0; i < widths.length && i < grid.getColumnConstraints().size(); i++) {
            grid.getColumnConstraints().get(i).setMinWidth(widths[i]);
            grid.getColumnConstraints().get(i).setPrefWidth(widths[i]);
        }
    }

    private void updateRowConstraints(GridPane grid, double... heights) {
        for (int i = 0; i < heights.length && i < grid.getRowConstraints().size(); i++) {
            grid.getRowConstraints().get(i).setMinHeight(heights[i]);
            grid.getRowConstraints().get(i).setPrefHeight(heights[i]);
        }
    }

    private void ensurePreviewAmountCaption() {
        if (previewAmountCaption == null) {
            previewAmountCaption = new Label("Arrêter la présente facture a la somme de :");
            previewAmountCaption.setWrapText(true);
            previewAmountCaption.setAlignment(Pos.CENTER_LEFT);
            ensureStyleClass(previewAmountCaption, "invoice-amount-label");
            invoicePreviewPane.getChildren().add(previewAmountCaption);
        }

        previewAmountCaption.setLayoutX(25);
        previewAmountCaption.setLayoutY(687);
        previewAmountCaption.setPrefSize(205, 28);
        previewAmountCaption.toFront();
        if (previewAmountSummary != null) {
            previewAmountSummary.toFront();
        }
    }

    private void configureSignatureTitle(Label label, double layoutX, String text) {
        label.setLayoutX(layoutX);
        label.setLayoutY(721);
        label.setPrefSize(195, 16);
        label.setAlignment(Pos.CENTER);
        label.setText(text);
    }

    private void configureSignatureBox(AnchorPane pane, double layoutX) {
        pane.setLayoutX(layoutX);
        pane.setLayoutY(738);
        pane.setPrefSize(195, 48);
    }

    private void ensureStyleClass(Node node, String styleClass) {
        if (node != null && !node.getStyleClass().contains(styleClass)) {
            node.getStyleClass().add(styleClass);
        }
    }

    private void refreshPreviewLineBoxes(Fawatir facture) {
        List<String> quantityLines = new ArrayList<>();
        List<String> designationLines = new ArrayList<>();
        List<String> tvaLines = new ArrayList<>();
        List<String> puhtLines = new ArrayList<>();
        List<String> pthtLines = new ArrayList<>();

        for (Designation designation : facture.getDesignations()) {
            quantityLines.add(formatNumber(designation.getQte(), true));
            designationLines.add(nonEmpty(designation.getDesignation(), ""));
            tvaLines.add(formatRate(facture.getTvaRate()));
            puhtLines.add(formatMoney(designation.getPuht()));
            pthtLines.add(formatMoney(designation.getPtht()));
        }

        fillPreviewBox(previewQuantityBox, quantityLines, "invoice-line-entry", Pos.TOP_CENTER);
        fillPreviewBox(previewDesignationBox, designationLines, "invoice-line-entry-left", Pos.TOP_LEFT);
        fillPreviewBox(previewTvaRateBox, tvaLines, "invoice-line-entry", Pos.TOP_CENTER);
        fillPreviewBox(previewPuhtBox, puhtLines, "invoice-line-entry", Pos.TOP_CENTER);
        fillPreviewBox(previewPthtBox, pthtLines, "invoice-line-entry", Pos.TOP_CENTER);
    }

    private void fillPreviewBox(VBox container, List<String> lines, String labelStyleClass, Pos alignment) {
        if (container == null) return;

        container.getChildren().clear();
        container.setSpacing(6);
        container.setFillWidth(true);
        container.setAlignment(alignment);

        if (lines == null || lines.isEmpty()) {
            return;
        }

        for (String line : lines) {
            Label label = new Label(line);
            label.setWrapText(true);
            label.setMaxWidth(Double.MAX_VALUE);
            label.setAlignment(alignment);
            label.getStyleClass().add(labelStyleClass);
            container.getChildren().add(label);
        }
    }

    private Fawatir buildFawatirFromForm(boolean strict) {
        try {
            String client = readText(nomclientfawatirInput, strict, "اسم الحريف");
            String matricule = readText(matriculeclientfawatirInput, strict, "المعرف الجبائي");
            String factureNumber = readText(factureclientfawatirInput, strict, "رقم الفاتورة");
            String invoiceDate = readText(datefawatirInput, strict, "التاريخ");
            double tvaRate = readDouble(tvafawatirInput, strict, "نسبة الأداء", 19);
            double timbre = readDouble(timbrefawatirInput, strict, "معلوم الطابع", 1);
            List<Designation> designations = parseDesignationsFromInputs(strict);
            return new Fawatir(client, matricule, factureNumber, invoiceDate, designations, tvaRate, timbre, null);
        } catch (IllegalArgumentException e) {
            if (strict) throw e;
            return new Fawatir(
                    nonEmpty(getControlText(nomclientfawatirInput), ""),
                    nonEmpty(getControlText(matriculeclientfawatirInput), ""),
                    nonEmpty(getControlText(factureclientfawatirInput), generateNextFactureNumber()),
                    nonEmpty(getControlText(datefawatirInput), LocalDate.now().format(FAWATIR_DATE_FORMAT)),
                    parseDesignationsFallback(),
                    readDoubleSafely(getControlText(tvafawatirInput), 19),
                    readDoubleSafely(getControlText(timbrefawatirInput), 1),
                    null);
        }
    }

    private List<Designation> parseDesignationsFromInputs(boolean strict) {
        List<String> designationLines = splitLines(getControlText(designationfawatirInput));
        List<String> quantityLines = splitLines(getControlText(qtefawatirInput));
        List<String> puhtLines = splitLines(getControlText(puhtfawatirInput));

        int rows = Math.max(designationLines.size(), Math.max(quantityLines.size(), puhtLines.size()));
        if (rows == 0) {
            if (strict) throw new IllegalArgumentException("يرجى إدخال عناصر جدول الفاتورة.");
            return defaultDesignationList();
        }

        List<Designation> designations = new ArrayList<>();
        for (int i = 0; i < rows; i++) {
            String designation = i < designationLines.size() ? designationLines.get(i).trim() : "";
            String quantityValue = i < quantityLines.size() ? quantityLines.get(i).trim() : "";
            String puhtValue = i < puhtLines.size() ? puhtLines.get(i).trim() : "";

            boolean rowEmpty = designation.isEmpty() && quantityValue.isEmpty() && puhtValue.isEmpty();
            if (rowEmpty) {
                continue;
            }

            if (strict && (designation.isEmpty() || quantityValue.isEmpty() || puhtValue.isEmpty())) {
                throw new IllegalArgumentException("كل سطر في جدول الفاتورة يجب أن يحتوي على الكمية والبيان والسعر.");
            }

            double quantity = quantityValue.isEmpty() ? 0 : readDoubleSafely(quantityValue, 0);
            double puht = puhtValue.isEmpty() ? 0 : readDoubleSafely(puhtValue, 0);

            if (strict && quantity <= 0) {
                throw new IllegalArgumentException("الكمية في جدول الفاتورة يجب أن تكون أكبر من صفر.");
            }
            if (strict && puht < 0) {
                throw new IllegalArgumentException("السعر في جدول الفاتورة غير صالح.");
            }

            designations.add(new Designation(
                    designation.isEmpty() ? "Designation" : designation,
                    quantity <= 0 ? 1 : quantity,
                    puht));
        }

        if (designations.isEmpty()) {
            if (strict) throw new IllegalArgumentException("يرجى إدخال عناصر جدول الفاتورة.");
            return defaultDesignationList();
        }
        return designations;
    }

    private List<Designation> parseDesignationsFallback() {
        return parseDesignationsFromInputs(false);
    }

    private List<Designation> parseStoredDesignations(String designationText, String quantityText, String puhtText) {
        List<String> designationLines = splitLines(designationText);
        List<String> quantityLines = splitLines(quantityText);
        List<String> puhtLines = splitLines(puhtText);
        int rows = Math.max(designationLines.size(), Math.max(quantityLines.size(), puhtLines.size()));
        List<Designation> designations = new ArrayList<>();
        for (int i = 0; i < rows; i++) {
            String designation = i < designationLines.size() ? designationLines.get(i) : "";
            String quantityValue = i < quantityLines.size() ? quantityLines.get(i) : "";
            String puhtValue = i < puhtLines.size() ? puhtLines.get(i) : "";
            if (designation.trim().isEmpty() && quantityValue.trim().isEmpty() && puhtValue.trim().isEmpty()) {
                continue;
            }
            designations.add(new Designation(
                    designation.trim().isEmpty() ? "Designation" : designation.trim(),
                    readDoubleSafely(quantityValue, 1),
                    readDoubleSafely(puhtValue, 0)));
        }
        return designations.isEmpty() ? defaultDesignationList() : designations;
    }

    private List<Designation> defaultDesignationList() {
        return new ArrayList<>();
    }

    private List<String> splitLines(String value) {
        List<String> lines = new ArrayList<>();
        if (value == null || value.trim().isEmpty()) return lines;
        String[] rawLines = value.replace("\r", "").split("\n");
        for (String rawLine : rawLines) {
            if (!rawLine.trim().isEmpty()) {
                lines.add(rawLine.trim());
            }
        }
        return lines;
    }

    private String readText(TextInputControl control, boolean strict, String fieldName) {
        String value = getControlText(control).trim();
        if (strict && value.isEmpty()) {
            throw new IllegalArgumentException("يرجى إدخال " + fieldName + ".");
        }
        return value;
    }

    private double readDouble(TextInputControl control, boolean strict, String fieldName, double defaultValue) {
        String value = getControlText(control).trim().replace(',', '.');
        if (value.isEmpty()) {
            if (strict) throw new IllegalArgumentException("يرجى إدخال " + fieldName + ".");
            return defaultValue;
        }
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            if (strict) throw new IllegalArgumentException(fieldName + " غير صالح.");
            return defaultValue;
        }
    }

    private double readDoubleSafely(String value, double defaultValue) {
        if (value == null || value.trim().isEmpty()) return defaultValue;
        try {
            return Double.parseDouble(value.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    private String getControlText(TextInputControl control) {
        return control == null || control.getText() == null ? "" : control.getText();
    }

    private String nonEmpty(String value, String fallback) {
        return value == null || value.trim().isEmpty() ? fallback : value.trim();
    }

    private String formatMoney(double value) {
        return String.format(java.util.Locale.US, "%.3f", round3(value));
    }

    private String formatRate(double rate) {
        return formatNumber(rate, true) + "%";
    }

    private String formatNumber(double value, boolean trimDecimals) {
        double rounded = round3(value);
        if (trimDecimals && Math.abs(rounded - Math.rint(rounded)) < 0.0001) {
            return String.valueOf((int) Math.rint(rounded));
        }
        return formatMoney(rounded);
    }

    private double round3(double value) {
        return Math.round(value * 1000.0) / 1000.0;
    }

    private String formatAmountInWords(double amount) {
        double rounded = round3(amount);
        int dinars = (int) Math.floor(rounded);
        int millimes = (int) Math.round((rounded - dinars) * 1000.0);

        if (millimes == 1000) {
            dinars += 1;
            millimes = 0;
        }

        String dinarWords = toFrenchWords(dinars);
        String millimeWords = millimes == 0 ? "zero" : toFrenchWords(millimes);

        String dinarUnit = dinars == 1 ? "dinar" : "dinars";
        String millimeUnit = millimes == 1 ? "millime" : "millimes";

        String sentence = dinarWords + " " + dinarUnit + " et " + millimeWords + " " + millimeUnit;
        if (sentence.isEmpty()) {
            return "zero dinar et zero millime";
        }
        return Character.toUpperCase(sentence.charAt(0)) + sentence.substring(1);
    }

    private String toFrenchWords(int value) {
        if (value == 0) return "zero";
        if (value < 0) return "moins " + toFrenchWords(-value);

        String[] scales = {"", "mille", "million", "milliard"};
        List<String> parts = new ArrayList<>();
        int scaleIndex = 0;
        int remaining = value;

        while (remaining > 0) {
            int chunk = remaining % 1000;
            if (chunk != 0) {
                String chunkWords = convertUnderThousand(chunk);
                String scale = scales[scaleIndex];

                if (scaleIndex == 1) {
                    if (chunk == 1) {
                        parts.add(0, "mille");
                    } else {
                        parts.add(0, chunkWords + " mille");
                    }
                } else if (scaleIndex >= 2) {
                    if (chunk == 1) {
                        parts.add(0, "un " + scale);
                    } else {
                        parts.add(0, chunkWords + " " + scale + "s");
                    }
                } else {
                    parts.add(0, chunkWords);
                }
            }
            remaining /= 1000;
            scaleIndex++;
        }

        return String.join(" ", parts).trim();
    }

    private String convertUnderThousand(int value) {
        if (value < 100) {
            return convertUnderHundred(value);
        }

        int hundreds = value / 100;
        int remainder = value % 100;
        StringBuilder builder = new StringBuilder();

        if (hundreds == 1) {
            builder.append("cent");
        } else {
            builder.append(convertUnderHundred(hundreds)).append(" cent");
            if (remainder == 0) {
                builder.append("s");
            }
        }

        if (remainder > 0) {
            builder.append(" ").append(convertUnderHundred(remainder));
        }

        return builder.toString();
    }

    private String convertUnderHundred(int value) {
        String[] units = {
                "zero", "un", "deux", "trois", "quatre", "cinq", "six", "sept", "huit", "neuf",
                "dix", "onze", "douze", "treize", "quatorze", "quinze", "seize"
        };
        String[] tens = {"", "", "vingt", "trente", "quarante", "cinquante", "soixante"};

        if (value < 17) {
            return units[value];
        }
        if (value < 20) {
            return "dix-" + units[value - 10];
        }
        if (value < 70) {
            int ten = value / 10;
            int unit = value % 10;
            String tenWord = tens[ten];
            if (unit == 0) return tenWord;
            if (unit == 1) return tenWord + " et un";
            return tenWord + "-" + units[unit];
        }
        if (value < 80) {
            if (value == 71) return "soixante et onze";
            return "soixante-" + convertUnderHundred(value - 60);
        }
        if (value == 80) {
            return "quatre-vingts";
        }
        if (value < 100) {
            return "quatre-vingt-" + convertUnderHundred(value - 80);
        }
        return "";
    }

    private String sanitizeFileName(String value) {
        String safeValue = nonEmpty(value, "facture");
        return safeValue.replaceAll("[\\\\/:*?\"<>|]", "_");
    }

    private File normalizePdfTarget(File chosenTarget) {
        if (chosenTarget == null) return null;

        File absoluteTarget = chosenTarget.getAbsoluteFile();
        String absolutePath = absoluteTarget.getAbsolutePath();
        if (!absolutePath.toLowerCase(java.util.Locale.ROOT).endsWith(".pdf")) {
            absoluteTarget = new File(absolutePath + ".pdf");
        }
        return absoluteTarget;
    }

    private boolean isSavedPdf(File file) {
        return file != null && file.isFile() && file.length() > 0;
    }

    private File resolveInitialPdfDirectory(Fawatir facture) {
        if (facture != null && facture.getPdfPath() != null && !facture.getPdfPath().trim().isEmpty()) {
            File existingPdf = new File(facture.getPdfPath()).getAbsoluteFile();
            File parent = existingPdf.getParentFile();
            if (parent != null && parent.isDirectory()) {
                return parent;
            }
        }

        File downloadsDir = new File(System.getProperty("user.home"), "Downloads");
        if (downloadsDir.isDirectory()) {
            return downloadsDir;
        }

        File documentsDir = new File(System.getProperty("user.home"), "Documents");
        if (documentsDir.isDirectory()) {
            return documentsDir;
        }

        File homeDir = new File(System.getProperty("user.home"));
        return homeDir.isDirectory() ? homeDir : null;
    }

    private File choosePdfTarget(Fawatir facture) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("حفظ الفاتورة بصيغة PDF");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF (*.pdf)", "*.pdf"));
        fileChooser.setInitialFileName(sanitizeFileName(facture != null ? facture.getFacture() : "facture") + ".pdf");

        File initialDirectory = resolveInitialPdfDirectory(facture);
        if (initialDirectory != null && initialDirectory.isDirectory()) {
            fileChooser.setInitialDirectory(initialDirectory);
        }

        File chosenTarget = fileChooser.showSaveDialog(navHome != null && navHome.getScene() != null ? navHome.getScene().getWindow() : null);
        return normalizePdfTarget(chosenTarget);
    }

    private void updateFawatirPdfPathInDb(int factureId, String pdfPath) throws SQLException {
        String sql = "UPDATE fawatir SET pdf_path=? WHERE id=?";
        try (Connection conn = Sqliteconnection.Connector();
             PreparedStatement ps = conn != null ? conn.prepareStatement(sql) : null) {
            if (ps == null) {
                throw new SQLException("تعذر الاتصال بقاعدة البيانات.");
            }
            ps.setString(1, pdfPath);
            ps.setInt(2, factureId);
            ps.executeUpdate();
        }
    }

    private File exportFactureToTarget(Fawatir facture, File target) throws IOException {
        File normalizedTarget = normalizePdfTarget(target);
        if (facture == null) {
            throw new IOException("لا توجد بيانات فاتورة صالحة للتصدير.");
        }
        if (normalizedTarget == null) {
            throw new IOException("لم يتم اختيار مسار صالح لحفظ ملف PDF.");
        }

        FawatirPdfExporter.export(facture, normalizedTarget);
        if (!isSavedPdf(normalizedTarget)) {
            throw new IOException("لم يتم إنشاء ملف PDF في:\n" + normalizedTarget.getAbsolutePath());
        }
        return normalizedTarget;
    }

    private void createKhadamatTableIfNotExists() {
        String sql = "CREATE TABLE IF NOT EXISTS khadamat ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "nawakhedma TEXT, "
                + "name TEXT, "
                + "mawqaa TEXT, "
                + "raqemhatef TEXT, "
                + "se3r REAL)";
        try (Connection conn = Sqliteconnection.Connector();
             Statement st = conn != null ? conn.createStatement() : null) {
            if (st != null) st.executeUpdate(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadKhadamatFromDb() {
        khadamatList.clear();
        String sql = "SELECT id, nawakhedma, name, mawqaa, raqemhatef, se3r FROM khadamat ORDER BY id";
        try (Connection conn = Sqliteconnection.Connector();
             PreparedStatement ps = conn != null ? conn.prepareStatement(sql) : null;
             ResultSet rs = ps != null ? ps.executeQuery() : null) {
            if (rs != null) {
                while (rs.next()) {
                    khadamatList.add(new Khadamatukhra(
                            rs.getInt("id"),
                            rs.getString("nawakhedma"),
                            rs.getString("name"),
                            rs.getString("mawqaa"),
                            rs.getString("raqemhatef"),
                            rs.getDouble("se3r")));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void filterKhadamatTable() {
        String search = searchKhadamat == null ? "" : searchKhadamat.getText();
        if (search == null) search = "";
        final String lower = search.trim().toLowerCase();
        khadamatFiltered.setPredicate(k -> {
            if (lower.isEmpty()) return true;
            return matchesKhadama(k, lower);
        });
    }

    private boolean matchesKhadama(Khadamatukhra k, String lower) {
        return str(k.getId()).contains(lower)
                || safe(k.getNawakhedma()).contains(lower)
                || safe(k.getName()).contains(lower)
                || safe(k.getMawqaa()).contains(lower)
                || safe(k.getRaqemhatef()).contains(lower)
                || str(k.getSe3r()).contains(lower);
    }

    private void fillKhadamatForm(Khadamatukhra k) {
        if (k == null) return;
        khedmatype.setText(k.getNawakhedma());
        esmkhedma.setText(k.getName());
        khedmamawqaa.setText(k.getMawqaa());
        khedmaraqmtalifun.setText(k.getRaqemhatef());
        khedmaprix.setText(String.valueOf(k.getSe3r()));
    }

    private Khadamatukhra getKhadamatFromForm() {
        double se3r = 0;
        try {
            if (khedmaprix.getText() != null && !khedmaprix.getText().trim().isEmpty())
                se3r = Double.parseDouble(khedmaprix.getText().trim());
        } catch (NumberFormatException e) {
            return null;
        }
        return new Khadamatukhra(
                khedmatype.getText(),
                esmkhedma.getText(),
                khedmamawqaa.getText(),
                khedmaraqmtalifun.getText(),
                se3r);
    }

    private void createRousoumTableIfNotExists() {
        String sql = "CREATE TABLE IF NOT EXISTS rousoum ("
                + "raqm INTEGER PRIMARY KEY, "
                + "rasmaqari TEXT, "
                + "wilaya TEXT, "
                + "mentaqa TEXT)";
        String sqlFiles = "CREATE TABLE IF NOT EXISTS rousoum_files ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "rousoum_raqm INTEGER, "
                + "file_type TEXT, "
                + "file_path TEXT)";
        try (Connection conn = Sqliteconnection.Connector();
             Statement st = conn != null ? conn.createStatement() : null) {
            if (st != null) {
                st.executeUpdate(sql);
                st.executeUpdate(sqlFiles);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadRousoumFromDb() {
        rousoumList.clear();
        String sql = "SELECT raqm, rasmaqari, wilaya, mentaqa FROM rousoum ORDER BY raqm";
        try (Connection conn = Sqliteconnection.Connector();
             PreparedStatement ps = conn != null ? conn.prepareStatement(sql) : null;
             ResultSet rs = ps != null ? ps.executeQuery() : null) {
            if (rs != null) {
                while (rs.next()) {
                    rousoumList.add(new Rousoum(
                            rs.getInt("raqm"),
                            rs.getString("rasmaqari"),
                            rs.getString("wilaya"),
                            rs.getString("mentaqa")));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadRousoumFiles(int raqm) {
        rousoumDwgPaths.clear();
        rousoumPhotoPaths.clear();
        if (dwgFilesContainer != null) dwgFilesContainer.getChildren().clear();
        if (photoFilesContainer != null) photoFilesContainer.getChildren().clear();
        String sql = "SELECT file_type, file_path FROM rousoum_files WHERE rousoum_raqm=?";
        try (Connection conn = Sqliteconnection.Connector();
             PreparedStatement ps = conn != null ? conn.prepareStatement(sql) : null) {
            if (ps != null) {
                ps.setInt(1, raqm);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        String type = rs.getString("file_type");
                        String path = rs.getString("file_path");
                        if ("dwg".equals(type)) {
                            rousoumDwgPaths.add(path);
                            if (dwgFilesContainer != null) addFileRow(dwgFilesContainer, path, rousoumDwgPaths);
                        } else if ("photo".equals(type)) {
                            rousoumPhotoPaths.add(path);
                            if (photoFilesContainer != null) addFileRow(photoFilesContainer, path, rousoumPhotoPaths);
                        }
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void saveRousoumFiles(Connection conn, int raqm) throws SQLException {
        try (PreparedStatement del = conn.prepareStatement("DELETE FROM rousoum_files WHERE rousoum_raqm=?")) {
            del.setInt(1, raqm);
            del.executeUpdate();
        }
        String ins = "INSERT INTO rousoum_files (rousoum_raqm, file_type, file_path) VALUES (?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(ins)) {
            for (String path : rousoumDwgPaths) {
                ps.setInt(1, raqm);
                ps.setString(2, "dwg");
                ps.setString(3, path);
                ps.executeUpdate();
            }
            for (String path : rousoumPhotoPaths) {
                ps.setInt(1, raqm);
                ps.setString(2, "photo");
                ps.setString(3, path);
                ps.executeUpdate();
            }
        }
    }

    private void addFileRow(VBox container, String path, ObservableList<String> list) {
        HBox row = new HBox(8);
        row.getStyleClass().add("file-row");
        row.setAlignment(Pos.CENTER_RIGHT);
        Label lbl = new Label(new File(path).getName());
        lbl.getStyleClass().add("file-name-label");
        lbl.setMaxWidth(Double.MAX_VALUE);
        javafx.scene.layout.HBox.setHgrow(lbl, javafx.scene.layout.Priority.ALWAYS);
        Button openBtn = new Button("فتح");
        openBtn.getStyleClass().add("crud-browse-btn");
        openBtn.setOnAction(e -> openFile(path));
        Button removeBtn = new Button("✕");
        removeBtn.getStyleClass().add("file-remove-btn");
        removeBtn.setOnAction(e -> {
            list.remove(path);
            container.getChildren().remove(row);
        });
        row.getChildren().addAll(removeBtn, openBtn, lbl);
        container.getChildren().add(row);
    }

    private void addDetailFileRow(VBox container, String path) {
        HBox row = new HBox(10);
        row.getStyleClass().add("detail-file-row");
        row.setAlignment(Pos.CENTER_RIGHT);
        Label lbl = new Label(new File(path).getName());
        lbl.getStyleClass().add("file-name-label");
        lbl.setMaxWidth(Double.MAX_VALUE);
        javafx.scene.layout.HBox.setHgrow(lbl, javafx.scene.layout.Priority.ALWAYS);
        Button openBtn = new Button("فتح");
        openBtn.getStyleClass().add("rasmaqari-detail-btn");
        openBtn.setOnAction(e -> openFile(path));
        row.getChildren().addAll(openBtn, lbl);
        container.getChildren().add(row);
    }

    private void filterRousoumTable() {
        String search = searchRousoum == null ? "" : searchRousoum.getText();
        if (search == null) search = "";
        final String lower = search.trim().toLowerCase();
        rousoumFiltered.setPredicate(r -> {
            if (lower.isEmpty()) return true;
            return matchesRousoum(r, lower);
        });
    }

    private void updateRousoumDetailPanel(Rousoum r) {
        if (r == null) return;
        if (rousoumDetailRaqm != null) rousoumDetailRaqm.setText(String.valueOf(r.getRaqm()));
        if (rousoumDetailRasm != null) rousoumDetailRasm.setText(r.getRasmaqari() != null ? r.getRasmaqari() : "");
        if (rousoumDetailWilaya != null) rousoumDetailWilaya.setText(r.getWilaya() != null ? r.getWilaya() : "");
        if (rousoumDetailMentaqa != null) rousoumDetailMentaqa.setText(r.getMentaqa() != null ? r.getMentaqa() : "");
        if (detailDwgList != null) detailDwgList.getChildren().clear();
        if (detailPhotoList != null) detailPhotoList.getChildren().clear();
        String sql = "SELECT file_type, file_path FROM rousoum_files WHERE rousoum_raqm=?";
        try (Connection conn = Sqliteconnection.Connector();
             PreparedStatement ps = conn != null ? conn.prepareStatement(sql) : null) {
            if (ps != null) {
                ps.setInt(1, r.getRaqm());
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        String type = rs.getString("file_type");
                        String path = rs.getString("file_path");
                        if ("dwg".equals(type) && detailDwgList != null) addDetailFileRow(detailDwgList, path);
                        else if ("photo".equals(type) && detailPhotoList != null) addDetailFileRow(detailPhotoList, path);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        if (afficherrousoum != null) afficherrousoum.setVisible(false);
        if (rasmaqarifileanchropane != null) rasmaqarifileanchropane.setVisible(true);
    }

    private boolean matchesRousoum(Rousoum r, String lower) {
        return str(r.getRaqm()).contains(lower)
                || safe(r.getRasmaqari()).contains(lower)
                || safe(r.getWilaya()).contains(lower)
                || safe(r.getMentaqa()).contains(lower);
    }

    private void fillRousoumForm(Rousoum r) {
        if (r == null) return;
        rasmraqm.setText(String.valueOf(r.getRaqm()));
        rasmaqariprimary.setText(r.getRasmaqari() != null ? r.getRasmaqari() : "");
        rasmwileya.setText(r.getWilaya() != null ? r.getWilaya() : "");
        rasmmentaqa.setText(r.getMentaqa() != null ? r.getMentaqa() : "");
        loadRousoumFiles(r.getRaqm());
    }

    private Rousoum getRousoumFromForm() {
        int raqm = 0;
        try {
            if (rasmraqm.getText() != null && !rasmraqm.getText().trim().isEmpty())
                raqm = Integer.parseInt(rasmraqm.getText().trim());
        } catch (NumberFormatException e) {
            return null;
        }
        return new Rousoum(raqm,
                rasmaqariprimary.getText(),
                rasmwileya.getText(),
                rasmmentaqa.getText());
    }

    @FXML void chooseRousoumDwg() {
        FileChooser fc = new FileChooser();
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("DWG (*.dwg)", "*.dwg"));
        fc.setTitle("اختر ملف DWG");
        java.io.File f = fc.showOpenDialog(dwgFilesContainer != null ? dwgFilesContainer.getScene().getWindow() : null);
        if (f != null && !rousoumDwgPaths.contains(f.getAbsolutePath())) {
            rousoumDwgPaths.add(f.getAbsolutePath());
            if (dwgFilesContainer != null) addFileRow(dwgFilesContainer, f.getAbsolutePath(), rousoumDwgPaths);
        }
    }

    @FXML void chooseRousoumPhoto() {
        FileChooser fc = new FileChooser();
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("JPG / JPEG (*.jpg, *.jpeg)", "*.jpg", "*.jpeg"));
        fc.setTitle("اختر صورة JPG");
        java.io.File f = fc.showOpenDialog(photoFilesContainer != null ? photoFilesContainer.getScene().getWindow() : null);
        if (f != null && !rousoumPhotoPaths.contains(f.getAbsolutePath())) {
            rousoumPhotoPaths.add(f.getAbsolutePath());
            if (photoFilesContainer != null) addFileRow(photoFilesContainer, f.getAbsolutePath(), rousoumPhotoPaths);
        }
    }

    @FXML void backFromRasmaqariFile() {
        if (rasmaqarifileanchropane != null) rasmaqarifileanchropane.setVisible(false);
        if (afficherrousoum != null) afficherrousoum.setVisible(true);
    }

    private void showMilafatDetail(Milafat m) {
        if (milafDetailCode != null) milafDetailCode.setText(String.valueOf(m.getCode()));
        if (milafDetailAnnee != null) milafDetailAnnee.setText(String.valueOf(m.getAnnee()));
        if (milafDetailNom != null) milafDetailNom.setText(m.getNomPrenom() != null ? m.getNomPrenom() : "");
        if (milafDetailTel != null) milafDetailTel.setText(m.getTelephone() != null ? m.getTelephone() : "");
        if (milafDetailMentaraf != null) milafDetailMentaraf.setText(m.getMentaraf() != null ? m.getMentaraf() : "");
        if (milafDetailGouvernat != null) milafDetailGouvernat.setText(m.getGouvernat() != null ? m.getGouvernat() : "");
        if (milafDetailLocalisation != null) milafDetailLocalisation.setText(m.getLocalisation() != null ? m.getLocalisation() : "");
        if (milafDetailRasm != null) milafDetailRasm.setText(m.getRasmaqari() != null ? m.getRasmaqari() : "");
        if (affichermilaf != null) affichermilaf.setVisible(false);
        if (milafatDetailPane != null) milafatDetailPane.setVisible(true);
    }

    @FXML void backFromMilafatDetail() {
        if (milafatDetailPane != null) milafatDetailPane.setVisible(false);
        if (affichermilaf != null) affichermilaf.setVisible(true);
    }

    @FXML void gotoRasmaqariFromMilaf() {
        if (milafDetailRasm == null) return;
        String rasm = milafDetailRasm.getText();
        if (milafatDetailPane != null) milafatDetailPane.setVisible(false);
        if (affichermilaf != null) affichermilaf.setVisible(true);
        goToRousoumIfMatchingRasmaqari(rasm);
    }

    private void showKhadamatDetail(Khadamatukhra k) {
        if (khadDetailType != null) khadDetailType.setText(k.getNawakhedma() != null ? k.getNawakhedma() : "");
        if (khadDetailName != null) khadDetailName.setText(k.getName() != null ? k.getName() : "");
        if (khadDetailMawqaa != null) khadDetailMawqaa.setText(k.getMawqaa() != null ? k.getMawqaa() : "");
        if (khadDetailPhone != null) khadDetailPhone.setText(k.getRaqemhatef() != null ? k.getRaqemhatef() : "");
        if (khadDetailPrice != null) khadDetailPrice.setText(String.valueOf(k.getSe3r()));
        if (affichekhadamat != null) affichekhadamat.setVisible(false);
        if (khadamatDetailPane != null) khadamatDetailPane.setVisible(true);
    }

    @FXML void backFromKhadamatDetail() {
        if (khadamatDetailPane != null) khadamatDetailPane.setVisible(false);
        if (affichekhadamat != null) affichekhadamat.setVisible(true);
    }

    private void openFile(String path) {
        if (path == null || path.trim().isEmpty()) return;
        File f = new File(path.trim());
        if (!f.exists()) {
            showAlert(Alert.AlertType.WARNING, "تحذير", "الملف غير موجود في المسار المحفوظ:\n" + f.getAbsolutePath());
            return;
        }
        try {
            Desktop.getDesktop().open(f);
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "خطأ", "تعذر فتح الملف: " + e.getMessage());
        }
    }

    private void createMilafatTableIfNotExists() {
        try (Connection conn = Sqliteconnection.Connector()) {
            if (conn == null) return;
            // Migrate: if old schema (raqm column), drop and recreate
            boolean needsMigration = false;
            try (ResultSet rs = conn.getMetaData().getColumns(null, null, "milafat", "raqm")) {
                needsMigration = rs.next();
            } catch (Exception ignored) {}
            try (Statement st = conn.createStatement()) {
                if (needsMigration) st.executeUpdate("DROP TABLE IF EXISTS milafat");
                st.executeUpdate("CREATE TABLE IF NOT EXISTS milafat ("
                        + "code INTEGER PRIMARY KEY, "
                        + "annee INTEGER, "
                        + "nom_prenom TEXT, "
                        + "telephone TEXT, "
                        + "mentaraf TEXT, "
                        + "gouvernat TEXT, "
                        + "localisation TEXT, "
                        + "rasmaqari TEXT)");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void filterMilafatTable() {
        String search = searchMilafat == null ? "" : searchMilafat.getText();
        if (search == null) search = "";
        final String lower = search.trim().toLowerCase();
        milafatFiltered.setPredicate(m -> {
            if (lower.isEmpty()) return true;
            return matches(m, lower);
        });
    }

    private boolean matches(Milafat m, String lower) {
        return str(m.getCode()).contains(lower)
                || str(m.getAnnee()).contains(lower)
                || safe(m.getNomPrenom()).contains(lower)
                || safe(m.getTelephone()).contains(lower)
                || safe(m.getMentaraf()).contains(lower)
                || safe(m.getGouvernat()).contains(lower)
                || safe(m.getLocalisation()).contains(lower)
                || safe(m.getRasmaqari()).contains(lower);
    }

    private static String str(Object o) { return o == null ? "" : String.valueOf(o); }
    private static String safe(String s) { return s == null ? "" : s.toLowerCase(); }

    private void loadMilafatFromDb() {
        milafatList.clear();
        String sql = "SELECT code, annee, nom_prenom, telephone, mentaraf, gouvernat, localisation, rasmaqari FROM milafat ORDER BY code";
        try (Connection conn = Sqliteconnection.Connector();
             PreparedStatement ps = conn != null ? conn.prepareStatement(sql) : null;
             ResultSet rs = ps != null ? ps.executeQuery() : null) {
            if (rs != null) {
                while (rs.next()) {
                    milafatList.add(new Milafat(
                            rs.getInt("code"),
                            rs.getInt("annee"),
                            rs.getString("nom_prenom"),
                            rs.getString("telephone"),
                            rs.getString("mentaraf"),
                            rs.getString("gouvernat"),
                            rs.getString("localisation"),
                            rs.getString("rasmaqari")));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void fillMilafForm(Milafat m) {
        if (m == null) return;
        milaf_code.setText(String.valueOf(m.getCode()));
        milaf_annee.setText(String.valueOf(m.getAnnee()));
        milaf_nomprenom.setText(m.getNomPrenom());
        milaf_telephone.setText(m.getTelephone());
        milaf_mentaraf.setText(m.getMentaraf());
        milaf_gouvernat.setText(m.getGouvernat());
        milaf_localisation.setText(m.getLocalisation());
        milaf_rasmaqari.setText(m.getRasmaqari());
    }

    private Milafat getMilafFromForm() {
        int code = 0;
        int annee = 0;
        try {
            if (milaf_code.getText() != null && !milaf_code.getText().trim().isEmpty())
                code = Integer.parseInt(milaf_code.getText().trim());
            if (milaf_annee.getText() != null && !milaf_annee.getText().trim().isEmpty())
                annee = Integer.parseInt(milaf_annee.getText().trim());
        } catch (NumberFormatException e) {
            return null;
        }
        return new Milafat(code, annee,
                milaf_nomprenom.getText(),
                milaf_telephone.getText(),
                milaf_mentaraf.getText(),
                milaf_gouvernat.getText(),
                milaf_localisation.getText(),
                milaf_rasmaqari.getText());
    }

    /**
     * Sets the active state for the specified navigation button
     * @param activeButton The button to set as active
     */
    private void setActiveNavButton(Button activeButton) {
        // Remove active class from all buttons
        for (Button button : navButtons) {
            button.getStyleClass().remove(ACTIVE_CLASS);
        }
        
        // Add active class to the selected button
        if (activeButton != null && !activeButton.getStyleClass().contains(ACTIVE_CLASS)) {
            activeButton.getStyleClass().add(ACTIVE_CLASS);
        }
    }

    // ============================================
    // MAIN CONTENT AREA BUTTON HANDLERS
    // ============================================

    @FXML
    private void handleRealEstateDrawings() {
        navigateToRealEstateFees();
    }

    @FXML
    private void handleOtherServices() {
        navigateToOtherServices();
    }

    @FXML
    private void handleFiles() {
        navigateToFiles();
    }

    @FXML
    private void handleInvoices() {
        navigateToInvoices();
    }



    @FXML
    private void navigateToHome() {
        setActiveNavButton(navHome);
        if (rasmaqarifileanchropane != null) rasmaqarifileanchropane.setVisible(false);
        for(AnchorPane page : pages)
        {
            page.setVisible(false);
        }
        raisia.setVisible(true);
        System.out.println("Navigation: Home (Current Page)");
    }

    @FXML
    private void navigateToFiles() {
        setActiveNavButton(navFiles);
        if (rasmaqarifileanchropane != null) rasmaqarifileanchropane.setVisible(false);
        raisia.setVisible(false);
        for(AnchorPane page : pages)
        {
            page.setVisible(false);
        }
        crudmilaf.setVisible(false);
        affichermilaf.setVisible(true);
        milafat.setVisible(true);
        loadMilafatFromDb();
    }

    @FXML
    private void navigateToInvoices() {
        setActiveNavButton(navInvoices);
        if (rasmaqarifileanchropane != null) rasmaqarifileanchropane.setVisible(false);
        raisia.setVisible(false);
        for(AnchorPane page : pages)
        {
            page.setVisible(false);
        }
        fawatir.setVisible(true);
        afficherfawatir.setVisible(true);
        crudfawatir.setVisible(false);
        loadFawatirFromDb();
        refreshFawatirPreview();

    }

    @FXML
    private void navigateToOtherServices() {
        setActiveNavButton(navOtherServices);
        if (rasmaqarifileanchropane != null) rasmaqarifileanchropane.setVisible(false);
        raisia.setVisible(false);
        for(AnchorPane page : pages)
        {
            page.setVisible(false);
        }
        khadamet_ukhra.setVisible(true);
        crudkhadamat.setVisible(false);
        affichekhadamat.setVisible(true);
        loadKhadamatFromDb();
    }

    @FXML
    private void navigateToRealEstateFees() {
        setActiveNavButton(navRealEstateFees);
        raisia.setVisible(false);
        for(AnchorPane page : pages)
        {
            page.setVisible(false);
        }
        rousoum.setVisible(true);
        crudrousoum.setVisible(false);
        rasmaqarifileanchropane.setVisible(false);
        afficherrousoum.setVisible(true);
        loadRousoumFromDb();
    }

    /**
     * Si un ملف a le même الرسم العقاري qu'un enregistrement في الرسوم العقارية،
     * ouvre صفحة الرسوم العقارية ويحدد ذلك السطر.
     */
    private void goToRousoumIfMatchingRasmaqari(String rasmaqari) {
        if (rasmaqari == null || rasmaqari.trim().isEmpty()) return;
        loadRousoumFromDb();
        String search = rasmaqari.trim();
        for (Rousoum r : rousoumList) {
            if (r.getRasmaqari() != null && r.getRasmaqari().trim().equals(search)) {
                setActiveNavButton(navRealEstateFees);
                raisia.setVisible(false);
                for (AnchorPane page : pages) page.setVisible(false);
                rousoum.setVisible(true);
                crudrousoum.setVisible(false);
                afficherrousoum.setVisible(true);
                tableRousoum.getSelectionModel().select(r);
                tableRousoum.scrollTo(r);
                return;
            }
        }
    }

    @FXML void idhafatmilaf() {
        selectedMilaf = null;
        clearmilaf();
        crudmilaf.setVisible(true);
        affichermilaf.setVisible(false);
    }

    @FXML
    private void backtomilaf() {
        selectedMilaf = null;
        crudmilaf.setVisible(false);
        affichermilaf.setVisible(true);
        loadMilafatFromDb();
    }

    @FXML void clearmilaf() {
        for (TextField field : milafaFields) {
            if (field != null) field.clear();
        }
    }

    @FXML void sauvegarderMilaf() {
        Milafat m = getMilafFromForm();
        if (m == null) {
            showAlert(Alert.AlertType.WARNING, "تحذير", "يرجى تعبئة الرقم والسنة على الأقل.");
            return;
        }
        try (Connection conn = Sqliteconnection.Connector()) {
            if (conn == null) {
                showAlert(Alert.AlertType.ERROR, "خطأ", "تعذر الاتصال بقاعدة البيانات.");
                return;
            }
            if (selectedMilaf != null) {
                String sql = "UPDATE milafat SET annee=?, nom_prenom=?, telephone=?, mentaraf=?, gouvernat=?, localisation=?, rasmaqari=? WHERE code=?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, m.getAnnee());
                    ps.setString(2, m.getNomPrenom());
                    ps.setString(3, m.getTelephone());
                    ps.setString(4, m.getMentaraf());
                    ps.setString(5, m.getGouvernat());
                    ps.setString(6, m.getLocalisation());
                    ps.setString(7, m.getRasmaqari());
                    ps.setInt(8, selectedMilaf.getCode());
                    ps.executeUpdate();
                }
            } else {
                int codeToUse = m.getCode();
                if (codeToUse <= 0) {
                    try (Statement st = conn.createStatement();
                         ResultSet rs = st.executeQuery("SELECT COALESCE(MAX(code),0)+1 AS next FROM milafat")) {
                        if (rs.next()) codeToUse = rs.getInt("next");
                    }
                }
                String sql = "INSERT INTO milafat (code, annee, nom_prenom, telephone, mentaraf, gouvernat, localisation, rasmaqari) VALUES (?,?,?,?,?,?,?,?)";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, codeToUse);
                    ps.setInt(2, m.getAnnee());
                    ps.setString(3, m.getNomPrenom());
                    ps.setString(4, m.getTelephone());
                    ps.setString(5, m.getMentaraf());
                    ps.setString(6, m.getGouvernat());
                    ps.setString(7, m.getLocalisation());
                    ps.setString(8, m.getRasmaqari());
                    ps.executeUpdate();
                }
            }
            loadMilafatFromDb();
            selectedMilaf = null;
            clearmilaf();
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "خطأ في الحفظ", e.getMessage());
        }
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert a = new Alert(type);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(message);
        a.showAndWait();
    }

    @FXML void modifierMilaf() {
        Milafat m = tableMilafat.getSelectionModel().getSelectedItem();
        if (m == null) return;
        selectedMilaf = m;
        fillMilafForm(m);
        crudmilaf.setVisible(true);
        affichermilaf.setVisible(false);
    }

    @FXML void supprimerMilaf() {
        Milafat m = tableMilafat.getSelectionModel().getSelectedItem();
        if (m == null) return;
        String sql = "DELETE FROM milafat WHERE code=?";
        try (Connection conn = Sqliteconnection.Connector();
             PreparedStatement ps = conn != null ? conn.prepareStatement(sql) : null) {
            if (ps != null) {
                ps.setInt(1, m.getCode());
                ps.executeUpdate();
                loadMilafatFromDb();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    @FXML void idhafatfawatir()
    {
        selectedFawatir = null;
        updateFawatirFormMode();
        resetFawatirForm();
        crudfawatir.setVisible(true);
        afficherfawatir.setVisible(false);
    }
    @FXML private void backtofawatir() {
        selectedFawatir = null;
        updateFawatirFormMode();
        crudfawatir.setVisible(false);
        afficherfawatir.setVisible(true);
        for(TextInputControl field : fawatirFields) {
            if (field != null) field.clear();
        }
        resetFawatirForm();
        loadFawatirFromDb();
        updateFawatirActionButtons();
    }
    @FXML void clearfawatir1()
    {
        resetFawatirForm();
    }
    @FXML void nextcrudfawatirbutt()
    {
        saveFawatir();
    }

    @FXML
    private void saveFawatir() {
        Fawatir facture;
        try {
            facture = buildFawatirFromForm(true);
        } catch (IllegalArgumentException e) {
            showAlert(Alert.AlertType.WARNING, "تنبيه", e.getMessage());
            return;
        }

        boolean editing = selectedFawatir != null && selectedFawatir.getId() > 0;
        Fawatir factureToSave = new Fawatir(
                facture.getNomduclient(),
                facture.getMatricule(),
                facture.getFacture(),
                facture.getDate(),
                facture.getDesignations(),
                facture.getTvaRate(),
                facture.getTimbre(),
                null);

        try {
            int savedFactureId = persistFawatirToDb(factureToSave);
            finishFawatirFormSave(
                    savedFactureId,
                    Alert.AlertType.INFORMATION,
                    editing
                            ? "تم تحديث الفاتورة في قاعدة البيانات. يمكنك الآن اختيارها من القائمة وتصديرها إلى PDF."
                            : "تم حفظ الفاتورة في قاعدة البيانات. يمكنك الآن اختيارها من القائمة وتصديرها إلى PDF.");
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "خطأ", "تعذر حفظ بيانات الفاتورة: " + e.getMessage());
        }
    }

    @FXML
    private void exportSelectedFawatirPdf() {
        Fawatir facture = tablefawatir != null ? tablefawatir.getSelectionModel().getSelectedItem() : null;
        if (facture == null) {
            showAlert(Alert.AlertType.WARNING, "تنبيه", "يرجى اختيار فاتورة من القائمة أولا.");
            return;
        }

        File target = choosePdfTarget(facture);
        if (target == null) {
            return;
        }

        try {
            File exportedPdf = exportFactureToTarget(facture, target);
            updateFawatirPdfPathInDb(facture.getId(), exportedPdf.getAbsolutePath());

            loadFawatirFromDb();
            selectFawatirById(facture.getId());
            updateFawatirActionButtons();
            showAlert(Alert.AlertType.INFORMATION, "تم", "تم إنشاء ملف PDF في:\n" + exportedPdf.getAbsolutePath());
            openFile(exportedPdf.getAbsolutePath());
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "خطأ", "تعذر إنشاء ملف PDF: " + e.getMessage());
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "خطأ", "تم إنشاء ملف PDF لكن تعذر حفظ مساره في قاعدة البيانات: " + e.getMessage());
        }
    }

    @FXML
    private void ouvrirFawatirPdf() {
        Fawatir facture = tablefawatir != null ? tablefawatir.getSelectionModel().getSelectedItem() : null;
        if (facture == null) {
            showAlert(Alert.AlertType.WARNING, "تنبيه", "يرجى اختيار فاتورة من القائمة أولا.");
            return;
        }

        if (facture.getPdfPath() == null || facture.getPdfPath().trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "تنبيه", "لا يوجد ملف PDF مرتبط بهذه الفاتورة. قم بالتصدير أولا.");
            return;
        }

        try {
            File storedPdf = new File(facture.getPdfPath().trim());
            if (isSavedPdf(storedPdf)) {
                openFile(storedPdf.getAbsolutePath());
                return;
            }

            File regeneratedPdf = exportFactureToTarget(facture, storedPdf);
            updateFawatirPdfPathInDb(facture.getId(), regeneratedPdf.getAbsolutePath());
            loadFawatirFromDb();
            selectFawatirById(facture.getId());
            updateFawatirActionButtons();
            openFile(regeneratedPdf.getAbsolutePath());
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "خطأ", "تعذر فتح ملف PDF: " + e.getMessage());
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "خطأ", "تم إنشاء ملف PDF لكن تعذر حفظ مساره في قاعدة البيانات: " + e.getMessage());
        }
    }

    @FXML
    private void modifierFawatir() {
        Fawatir facture = tablefawatir != null ? tablefawatir.getSelectionModel().getSelectedItem() : null;
        if (facture == null) {
            showAlert(Alert.AlertType.WARNING, "تنبيه", "يرجى اختيار فاتورة من القائمة أولا.");
            return;
        }
        selectedFawatir = facture;
        updateFawatirFormMode();
        fillFawatirForm(facture);
        crudfawatir.setVisible(true);
        afficherfawatir.setVisible(false);
    }

    @FXML
    private void supprimerFawatir() {
        Fawatir facture = tablefawatir != null ? tablefawatir.getSelectionModel().getSelectedItem() : null;
        if (facture == null) {
            showAlert(Alert.AlertType.WARNING, "تنبيه", "يرجى اختيار فاتورة من القائمة أولا.");
            return;
        }
        try {
            deleteFawatirFromDb(facture);
            if (selectedFawatir != null && selectedFawatir.getId() == facture.getId()) {
                selectedFawatir = null;
                updateFawatirFormMode();
            }
            loadFawatirFromDb();
            if (tablefawatir != null) {
                tablefawatir.getSelectionModel().clearSelection();
            }
            updateFawatirActionButtons();
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "خطأ في الحذف", e.getMessage());
        }
    }

    @FXML void idhafatkhadamat() {
        selectedKhadama = null;
        clearkhadamat();
        crudkhadamat.setVisible(true);
        affichekhadamat.setVisible(false);
    }

    @FXML void backtokhadamat() {
        selectedKhadama = null;
        crudkhadamat.setVisible(false);
        affichekhadamat.setVisible(true);
        loadKhadamatFromDb();
    }

    @FXML void clearkhadamat() {
        for (TextField field : khadamatFields) {
            if (field != null) field.clear();
        }
    }

    @FXML void sauvegarderKhadama() {
        Khadamatukhra k = getKhadamatFromForm();
        if (k == null) {
            showAlert(Alert.AlertType.WARNING, "تحذير", "يرجى تعبئة الحقول بشكل صحيح (السعر رقم).");
            return;
        }
        try (Connection conn = Sqliteconnection.Connector()) {
            if (conn == null) {
                showAlert(Alert.AlertType.ERROR, "خطأ", "تعذر الاتصال بقاعدة البيانات.");
                return;
            }
            if (selectedKhadama != null) {
                String sql = "UPDATE khadamat SET nawakhedma=?, name=?, mawqaa=?, raqemhatef=?, se3r=? WHERE id=?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, k.getNawakhedma());
                    ps.setString(2, k.getName());
                    ps.setString(3, k.getMawqaa());
                    ps.setString(4, k.getRaqemhatef());
                    ps.setDouble(5, k.getSe3r());
                    ps.setInt(6, selectedKhadama.getId());
                    ps.executeUpdate();
                }
            } else {
                String sql = "INSERT INTO khadamat (nawakhedma, name, mawqaa, raqemhatef, se3r) VALUES (?,?,?,?,?)";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, k.getNawakhedma());
                    ps.setString(2, k.getName());
                    ps.setString(3, k.getMawqaa());
                    ps.setString(4, k.getRaqemhatef());
                    ps.setDouble(5, k.getSe3r());
                    ps.executeUpdate();
                }
            }
            loadKhadamatFromDb();
            selectedKhadama = null;
            clearkhadamat();
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "خطأ في الحفظ", e.getMessage());
        }
    }

    @FXML void modifierKhadama() {
        Khadamatukhra k = tableKhadamat.getSelectionModel().getSelectedItem();
        if (k == null) return;
        selectedKhadama = k;
        fillKhadamatForm(k);
        crudkhadamat.setVisible(true);
        affichekhadamat.setVisible(false);
    }

    @FXML void supprimerKhadama() {
        Khadamatukhra k = tableKhadamat.getSelectionModel().getSelectedItem();
        if (k == null) return;
        String sql = "DELETE FROM khadamat WHERE id=?";
        try (Connection conn = Sqliteconnection.Connector();
             PreparedStatement ps = conn != null ? conn.prepareStatement(sql) : null) {
            if (ps != null) {
                ps.setInt(1, k.getId());
                ps.executeUpdate();
                loadKhadamatFromDb();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "خطأ في الحذف", e.getMessage());
        }
    }
    @FXML void idhafatrousoum() {
        selectedRousoum = null;
        clearrousoum();
        if (rasmaqarifileanchropane != null) rasmaqarifileanchropane.setVisible(false);
        crudrousoum.setVisible(true);
        afficherrousoum.setVisible(false);
    }

    @FXML void backtorousoum() {
        selectedRousoum = null;
        crudrousoum.setVisible(false);
        rasmaqarifileanchropane.setVisible(false);
        afficherrousoum.setVisible(true);
        loadRousoumFromDb();
    }

    @FXML void clearrousoum() {
        for (TextField field : rousoumFields) {
            if (field != null) field.clear();
        }
        rousoumDwgPaths.clear();
        rousoumPhotoPaths.clear();
        if (dwgFilesContainer != null) dwgFilesContainer.getChildren().clear();
        if (photoFilesContainer != null) photoFilesContainer.getChildren().clear();
    }

    @FXML void sauvegarderRousoum() {
        Rousoum r = getRousoumFromForm();
        if (r == null) {
            showAlert(Alert.AlertType.WARNING, "تحذير", "يرجى تعبئة الرقم بشكل صحيح.");
            return;
        }
        try (Connection conn = Sqliteconnection.Connector()) {
            if (conn == null) {
                showAlert(Alert.AlertType.ERROR, "خطأ", "تعذر الاتصال بقاعدة البيانات.");
                return;
            }
            int raqmToUse;
            if (selectedRousoum != null) {
                String sql = "UPDATE rousoum SET rasmaqari=?, wilaya=?, mentaqa=? WHERE raqm=?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, r.getRasmaqari());
                    ps.setString(2, r.getWilaya());
                    ps.setString(3, r.getMentaqa());
                    ps.setInt(4, selectedRousoum.getRaqm());
                    ps.executeUpdate();
                }
                raqmToUse = selectedRousoum.getRaqm();
            } else {
                raqmToUse = r.getRaqm();
                if (raqmToUse <= 0) {
                    try (Statement st = conn.createStatement();
                         ResultSet rs = st.executeQuery("SELECT COALESCE(MAX(raqm),0)+1 AS next FROM rousoum")) {
                        if (rs.next()) raqmToUse = rs.getInt("next");
                    }
                }
                String sql = "INSERT INTO rousoum (raqm, rasmaqari, wilaya, mentaqa) VALUES (?,?,?,?)";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, raqmToUse);
                    ps.setString(2, r.getRasmaqari());
                    ps.setString(3, r.getWilaya());
                    ps.setString(4, r.getMentaqa());
                    ps.executeUpdate();
                }
            }
            saveRousoumFiles(conn, raqmToUse);
            loadRousoumFromDb();
            selectedRousoum = null;
            clearrousoum();
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "خطأ في الحفظ", e.getMessage());
        }
    }

    @FXML void modifierRousoum() {
        Rousoum r = tableRousoum.getSelectionModel().getSelectedItem();
        if (r == null) return;
        selectedRousoum = r;
        fillRousoumForm(r);
        if (rasmaqarifileanchropane != null) rasmaqarifileanchropane.setVisible(false);
        crudrousoum.setVisible(true);
        afficherrousoum.setVisible(false);
    }

    @FXML void supprimerRousoum() {
        Rousoum r = tableRousoum.getSelectionModel().getSelectedItem();
        if (r == null) return;
        try (Connection conn = Sqliteconnection.Connector()) {
            if (conn != null) {
                try (PreparedStatement ps = conn.prepareStatement("DELETE FROM rousoum_files WHERE rousoum_raqm=?")) {
                    ps.setInt(1, r.getRaqm());
                    ps.executeUpdate();
                }
                try (PreparedStatement ps = conn.prepareStatement("DELETE FROM rousoum WHERE raqm=?")) {
                    ps.setInt(1, r.getRaqm());
                    ps.executeUpdate();
                }
                loadRousoumFromDb();
            }
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "خطأ في الحذف", e.getMessage());
        }
    }






    /**
     * Loads a new FXML page
     * @param fxmlFile The FXML file name
     * @param title The window title
     */
    private void loadPage(String fxmlFile, String title) {
        try {
            // Get the current stage
            Stage stage = (Stage) navHome.getScene().getWindow();
            
            // Load the new FXML
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Parent root = loader.load();
            
            // Create new scene
            Scene scene = new Scene(root, 1280, 720);
            
            // Set the scene
            stage.setScene(scene);
            stage.setTitle(title);
            
            System.out.println("Navigation: Loaded " + fxmlFile);
            
        } catch (IOException e) {
            System.err.println("Error loading page: " + fxmlFile);
            e.printStackTrace();
            
            // If page doesn't exist yet, show a message
            System.out.println("Page " + fxmlFile + " is not yet implemented.");
        }
    }
}
