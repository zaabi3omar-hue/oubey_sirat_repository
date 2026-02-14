package com.desktop_app;

import java.io.IOException;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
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
                        @FXML private TextField raqem_milaf;
                        @FXML private TextField sana_milaf;
                        @FXML private TextField talebkhedma;
                        @FXML private TextField mentaraf;
                        @FXML private TextField maloumet;
                        @FXML private TextField mawqaa;
                        @FXML private TextField rasmaqari;
                        @FXML private TextField molahada;
                        private List<TextField> milafaFields;
                @FXML private AnchorPane affichermilaf;
                //crud tables milaf
                    @FXML private TableView milaftable;







            //crud fawatir
                //crud buttons
                    @FXML private Button idhafatfawatir;
                    @FXML private Button backtofawatir;
                    @FXML private Button clearfawatir1;
                    @FXML private Button nextcrudfawatirbutt;
                //crud Anchropane
                    @FXML private AnchorPane afficherfawatir;
                    @FXML private AnchorPane crudfawatir;
                    //crud form fawatir
                        @FXML private TextField nomclientfawatir;
                        @FXML private TextField matriculeclientfawatir;
                        @FXML private TextField factureclientfawatir;
                        @FXML private TextField datefawatir;
                        private List<TextField> fawatirFields;
                    @FXML private AnchorPane nextcrudfawatir;
                    @FXML private AnchorPane crudfawatir1;
                    @FXML private AnchorPane crudfawatir2;
                //table fawatirq
                    @FXML private TableView tablefawatir;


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
                            private List<TextField> rousoumFields;
                        @FXML private AnchorPane afficherrousoum;



    //pages stuff
        @FXML private AnchorPane milafat;
        @FXML private GridPane raisia;
        @FXML private AnchorPane fawatir;
        @FXML private AnchorPane khadamet_ukhra;
        @FXML private AnchorPane rousoum;
    

    private List<Button> navButtons;
    private List<AnchorPane> pages;
    private static final String ACTIVE_CLASS = "nav-button-active";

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
        milafaFields.add(raqem_milaf);
        milafaFields.add(sana_milaf);
        milafaFields.add(talebkhedma);
        milafaFields.add(mentaraf);
        milafaFields.add(maloumet);
        milafaFields.add(mawqaa);
        milafaFields.add(rasmaqari);
        milafaFields.add(molahada);

        // fawatir fields list
        fawatirFields = new ArrayList<>();
        fawatirFields.add(nomclientfawatir);
        fawatirFields.add(matriculeclientfawatir);
        fawatirFields.add(factureclientfawatir);
        fawatirFields.add(datefawatir);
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

        setActiveNavButton(navHome);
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
        raisia.setVisible(false);
        for(AnchorPane page : pages)
        {
            page.setVisible(false);
        }
        crudmilaf.setVisible(false);
        affichermilaf.setVisible(true);
        milafat.setVisible(true);

    }

    @FXML
    private void navigateToInvoices() {
        setActiveNavButton(navInvoices);
        raisia.setVisible(false);
        for(AnchorPane page : pages)
        {
            page.setVisible(false);
        }
        fawatir.setVisible(true);
        afficherfawatir.setVisible(true);
        crudfawatir.setVisible(false);
        crudfawatir1.setVisible(true);
        crudfawatir2.setVisible(false);

    }

    @FXML
    private void navigateToOtherServices() {
        setActiveNavButton(navOtherServices);
        raisia.setVisible(false);
        for(AnchorPane page : pages)
        {
            page.setVisible(false);
        }
        khadamet_ukhra.setVisible(true);
        crudkhadamat.setVisible(false);
        affichekhadamat.setVisible(true);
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
        afficherrousoum.setVisible(true);
    }
    @FXML void idhafatmilaf()
    {
        crudmilaf.setVisible(true);
        affichermilaf.setVisible(false);
        
    }

    @FXML
    private void backtomilaf() {
        crudmilaf.setVisible(false);
        affichermilaf.setVisible(true);
    }
    @FXML void clearmilaf()
    {
        for(TextField field : milafaFields)
        {
            if (field != null) field.clear();
        }
    }
    @FXML void idhafatfawatir()
    {
        crudfawatir.setVisible(true);
        afficherfawatir.setVisible(false);
        
    }
    @FXML private void backtofawatir() {
        crudfawatir.setVisible(false);
        afficherfawatir.setVisible(true);
        for(TextField field : fawatirFields)
        {
            if (field != null) field.clear();
        }
    }
    @FXML void clearfawatir1()
    {
        for(TextField field : fawatirFields)
        {
            if (field != null) field.clear();
        }
    }
    @FXML void nextcrudfawatirbutt()
    {
        crudfawatir1.setVisible(false);
        crudfawatir2.setVisible(true);
        System.out.println("Next step in invoice creation (not implemented yet)");
    }

    @FXML void idhafatkhadamat()
    {
        crudkhadamat.setVisible(true);
        affichekhadamat.setVisible(false);
    }
    @FXML void backtokhadamat()
    {
        crudkhadamat.setVisible(false);
        affichekhadamat.setVisible(true);
    }
    @FXML void clearkhadamat()
    {
        for(TextField field : khadamatFields)
        {
            if (field != null) field.clear();
        }
    }
    @FXML void idhafatrousoum()
    {
        crudrousoum.setVisible(true);
        afficherrousoum.setVisible(false);
    }
    @FXML void  backtorousoum()
    {
        crudrousoum.setVisible(false);
        afficherrousoum.setVisible(true);
    }
    @FXML void clearrousoum()
    {
        for(TextField field : rousoumFields)
        {
            if (field != null) field.clear();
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
