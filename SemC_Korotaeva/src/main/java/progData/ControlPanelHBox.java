package progData;

import enumClass.EnumPozice;
import generator.Generator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import praceZSoubory.CteniZText;
import praceZSoubory.ZapisDoText;
import priorQueueZaznam.PriorQueueZaznam;
import priorQueueZaznam.Zaznam;
import spravaOblasti.Oblast;
//import spravaOblasti.SpravaOblasti;

public class ControlPanelHBox {

    //private final ListView<String> listOblasti;
    private final ListView<String> listZaznamy;
    private final HBox hboxPanel1 = new HBox();
    private final HBox hboxPanel2 = new HBox();
    private final HBox hboxPanel3 = new HBox();
    private final HBox hboxPanel4 = new HBox();
    //private final ObservableList<String> obsListOblast = FXCollections.observableArrayList();
    private final ObservableList<String> obsListZaznam = FXCollections.observableArrayList();

    private final Generator generator = new Generator();

    private final Button btnGenerateAll = new Button("Generate all");
    private final Button btnImport = new Button("Import");
    private final Button btnSave = new Button("Save");
    private final Button btnZrus = new Button("Vymazat");
    private final Button btnNovyZaznam = new Button("Novy zaznam");
    private final Button btnOdeberZaznam = new Button("Odeber zaznam");
    private final Button btnOdeberMaxZaznam = new Button("Odeber max");
    private final Button btnZmenPrioritu = new Button("Zmena priority");
    private final Button btnPreorganizuj = new Button("Preorganizuj");
    private final Button btnZpristupni = new Button("Zpristupni max");
    private final Button btnSelect = new Button("Select");
    private final Button btnRank = new Button("Rank");

    private final ChoiceBox<EnumPozice> zpristupniOblast = new ChoiceBox<>();

    //private final Label labelZpristupniOblast = new Label("Zpristupni oblast:");
    private final Label labelPocetPrioritniFronty = new Label("");
    private final Label labelZpristupniZaznam = new Label("Zpristupni zaznam:");

    private static final int ROOT_WIDTH = 900;
    private static final int ROOT_HEIGHT = 430;
    private static final int HBOX_HEIGHT = 80;
    private static final int VELKY_WIDTH = 100;
    private static final int WIDTH = 80;
    private static final int IMPORT_WIDTH = 65;
    private static final int SAVE_WIDTH = 60;
    private static final int GENERATE_ALL_WIDTH = 95;
    private static final int SPACING = 10;

    private PriorQueueZaznam priorQueueZaznam;
    private Zaznam aktualniZaznam = null;
    private int sortedKapacita = 0;

    //private final ObservableList<EnumPozice> pozice = FXCollections.observableArrayList(EnumPozice.values());
    public ControlPanelHBox(HBox hbox, PriorQueueZaznam priorQueueZaznam) {

        this.priorQueueZaznam = priorQueueZaznam;

        //zpristupniOblast.setItems(pozice);
        //zpristupniOblast.getSelectionModel().clearSelection();
        this.btnGenerateAll.setPrefWidth(GENERATE_ALL_WIDTH);
        this.btnImport.setPrefWidth(IMPORT_WIDTH);
        this.btnSave.setPrefWidth(SAVE_WIDTH);
        this.btnZrus.setPrefWidth(WIDTH);
        this.btnNovyZaznam.setPrefWidth(VELKY_WIDTH);
        this.btnOdeberZaznam.setPrefWidth(VELKY_WIDTH);
        this.btnOdeberMaxZaznam.setPrefWidth(100);
        this.btnZmenPrioritu.setPrefWidth(VELKY_WIDTH);
        this.btnPreorganizuj.setPrefWidth(VELKY_WIDTH);
        this.btnZpristupni.setPrefWidth(130);
        this.btnSelect.setPrefWidth(WIDTH);
        this.btnRank.setPrefWidth(WIDTH);
        this.zpristupniOblast.setPrefWidth(VELKY_WIDTH);

        //this.listOblasti = new ListView();
        this.listZaznamy = new ListView();
        //listOblasti.setMaxSize(VELKY_WIDTH, ROOT_HEIGHT);
        //listOblasti.setItems(obsListOblast);
        //listOblasti.setItems(obsListZaznam);

        btnGenerateAllAction();
        btnImportAction();
        btnSaveAction();
        btnNovyZaznamAction();
        btnOdeberZaznamAction();
        btnOdeberMaxZaznamAction();
        btnZmenPriorituAction();
        btnPreorganizujAction();
        btnZpristupniAction();
        btnSelectAction();
        btnRankAction();
        btnZrusAction();

        GridPane grid = new GridPane();

        ColumnConstraints col = new ColumnConstraints();
        col.setHgrow(Priority.ALWAYS);
        grid.getColumnConstraints().add(col);

        RowConstraints row1 = new RowConstraints();
        row1.setVgrow(Priority.ALWAYS);
        grid.getRowConstraints().addAll(row1, new RowConstraints(), new RowConstraints());
        grid.setAlignment(Pos.CENTER);
        grid.setVgap(SPACING);
        grid.setHgap(SPACING);
        grid.setMinSize(520, 480);
        grid.setPadding(new Insets(SPACING, SPACING, SPACING, SPACING));

        hboxPanel1.getChildren().addAll(btnNovyZaznam, btnOdeberZaznam, btnOdeberMaxZaznam);
        hboxPanel2.getChildren().addAll(labelZpristupniZaznam, btnZpristupni);
        hboxPanel3.getChildren().addAll(btnZmenPrioritu, btnPreorganizuj, btnSelect, btnRank);
        hboxPanel4.getChildren().addAll(btnGenerateAll, btnZrus, btnImport, btnSave);

        hboxPanel1.setMaxSize(ROOT_WIDTH, HBOX_HEIGHT);
        hboxPanel1.setSpacing(SPACING);
        hboxPanel1.setAlignment(Pos.CENTER);
        hboxPanel2.setMaxSize(ROOT_WIDTH, HBOX_HEIGHT);
        hboxPanel2.setSpacing(SPACING);
        hboxPanel2.setAlignment(Pos.CENTER);
        hboxPanel3.setMaxSize(ROOT_WIDTH, HBOX_HEIGHT);
        hboxPanel3.setSpacing(SPACING);
        hboxPanel3.setAlignment(Pos.CENTER);
        hboxPanel4.setMaxSize(ROOT_WIDTH, HBOX_HEIGHT);
        hboxPanel4.setSpacing(SPACING);
        hboxPanel4.setAlignment(Pos.CENTER);
        clickedOnListZaznamu();

//        labelSeznamOblasti.setMaxSize(350, 30);
//        listOblasti.setMaxSize(350, 420);
        listZaznamy.setMaxSize(380, 400);

//        VBox vboxRight = new VBox();
//        vboxRight.setMaxSize(250, 450);
//        vboxRight.setAlignment(Pos.CENTER);
//        vboxRight.getChildren().addAll(labelSeznamOblasti, listOblasti);
        VBox vboxCenter = new VBox();
        vboxCenter.setMaxSize(500, 450);

        GridPane gridCenter = new GridPane();
        gridCenter.setAlignment(Pos.CENTER);
        gridCenter.add(labelPocetPrioritniFronty, 0, 0);
        gridCenter.add(listZaznamy, 0, 1);
        gridCenter.add(hboxPanel1, 0, 2);
        gridCenter.add(hboxPanel2, 0, 3);
        gridCenter.add(hboxPanel3, 0, 4);
        gridCenter.add(hboxPanel4, 0, 5);
        gridCenter.setVgap(SPACING);
        gridCenter.setHgap(SPACING);
        gridCenter.setPadding(new Insets(SPACING, SPACING, SPACING, SPACING));
        vboxCenter.getChildren().add(gridCenter);

        //grid.add(vboxRight, 0, 0);
        //grid.add(vboxCenter, 1, 0);
        hbox.setSpacing(SPACING);
        hbox.setAlignment(Pos.CENTER);
        hbox.getChildren().addAll(vboxCenter);
    }

    private void btnGenerateAllAction() {
        btnGenerateAll.setOnAction((event) -> {
            obsListZaznam.clear();
            listZaznamy.setItems(obsListZaznam);

            try {
                Stage stage = new Stage();
                GridPane grid = new GridPane();
                Label labelVel = new Label("Zadejte velikost prioritni fronty: ");
                labelVel.setPrefWidth(170);

                TextField tfVel = new TextField();
                Button btnOk = new Button("Ok");
                Button btnCancel = new Button("Cancel");
                tfVel.setPrefWidth(90);
                btnOk.setPrefWidth(90);
                btnCancel.setPrefWidth(90);

                btnOk.setOnAction((eventOk) -> {
                    if (!tfVel.getText().isEmpty()) {
                        try {
                            priorQueueZaznam = generator.generateZaznamy(priorQueueZaznam, Integer.parseInt(tfVel.getText()));
                            labelPocetPrioritniFronty.setText("Prioritni Fronta obsahuje " + tfVel.getText() + " prvků z "
                                    + priorQueueZaznam.getPocetZaznamu() + " všech");
                            sortedKapacita = Integer.parseInt(tfVel.getText());
                            vyplneniZaznamu();
                        } catch (NullPointerException | NumberFormatException | NoSuchElementException ex) {
                            Alert alert = new Alert(Alert.AlertType.ERROR);
                            alert.setTitle("Error");
                            alert.setHeaderText("Chyba při vytvoření zaznamu.");
                            alert.setContentText(ex.getMessage());
                            alert.showAndWait();
                        }
                    } else {
                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setTitle("Error");
                        alert.setHeaderText(null);
                        alert.setContentText("Špatně zadané údaje.");
                        alert.showAndWait();
                    }
                    stage.close();
                }
                );

                btnCancel.setOnAction((eventCance) -> {
                    stage.close();
                });

                grid.setPadding(
                        new Insets(SPACING, SPACING, SPACING, SPACING));
                grid.setHgap(SPACING);

                grid.setVgap(SPACING);

                grid.setMaxSize(
                        400, 600);
                grid.add(labelVel, 0, 0);
                grid.add(tfVel, 1, 0);
                grid.add(btnOk, 0, 3);
                grid.add(btnCancel, 1, 3);
                Scene scene = new Scene(grid);

                stage.setScene(scene);

                stage.setResizable(false);
                stage.show();

            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
        });
    }

    private void btnImportAction() {
        btnImport.setOnAction((event) -> {
            //obsListOblast.clear();
            obsListZaznam.clear();
            priorQueueZaznam.zrus();
            ///aktualniOblast = null;
            String soubor = "data.txt";
            priorQueueZaznam = new PriorQueueZaznam();
            CteniZText cteni = new CteniZText();
            cteni.ObnovovaniZTextSoubor(soubor, priorQueueZaznam);
            //aktualniOblast = spravaOblasti.zpristupniOblast(EnumPozice.PRVNI);
            //vyplneniListu();
            vyplneniZaznamu();
            labelPocetPrioritniFronty.setText("Prioritni Fronta obsahuje " + cteni.getSortedKapacita() + " prvků z "
                    + priorQueueZaznam.getPocetZaznamu() + " všech");
            sortedKapacita = cteni.getSortedKapacita();
        });
    }

    private void btnSaveAction() {
        btnSave.setOnAction((event) -> {
            if (!obsListZaznam.isEmpty()) {
                try {
                    String soubor = "data.txt";
                    ZapisDoText zapis = new ZapisDoText();
                    zapis.zapisDoTextSouboru(soubor, priorQueueZaznam);
                } catch (Exception ex) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setHeaderText(null);
                    alert.setContentText(ex.getMessage());
                    alert.showAndWait();
                }
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("Seznam je prazdný!");
                alert.showAndWait();
            }
        });
    }

    private void btnNovyZaznamAction() {
        btnNovyZaznam.setOnAction((event) -> {
            try {
                Stage stage = new Stage();
                GridPane grid = new GridPane();
                Label labelID = new Label("ID: ");
                labelID.setPrefWidth(90);
                Label labelJmeno = new Label("Jmeno: ");
                labelJmeno.setPrefWidth(90);
                Label labelPriorita = new Label("Priorita: ");
                labelJmeno.setPrefWidth(100);

                TextField tfID = new TextField();
                TextField tfJmeno = new TextField();
                TextField tfPriorita = new TextField();
                Button btnOk = new Button("Ok");
                Button btnCancel = new Button("Cancel");
                tfID.setPrefWidth(90);
                tfJmeno.setPrefWidth(90);
                btnOk.setPrefWidth(90);
                btnCancel.setPrefWidth(90);

                btnOk.setOnAction((eventOk) -> {
                    if (!tfJmeno.getText().isEmpty() && !tfID.getText().isEmpty() && !tfPriorita.getText().isEmpty()) {
                        try {
                            Zaznam zaznam = new Zaznam(Integer.parseInt(tfID.getText()), tfJmeno.getText());
                            zaznam.setPriority(Integer.parseInt(tfPriorita.getText()));
                            priorQueueZaznam.vloz(zaznam);
                            labelPocetPrioritniFronty.setText("Prioritni Fronta obsahuje " + sortedKapacita + " prvků z "
                                    + priorQueueZaznam.getPocetZaznamu() + " všech");
                            //vyplneniListu();
                            vyplneniZaznamu();
//                            if (aktualniOblast.getAktKapacita() < aktualniOblast.getMaxKapacita()) {
//                                spravaOblasti.vlozZaznam(zaznam);
//                                vyplneniListu();
//                                vyplneniZaznamu();
//                            } else {
//                                Alert alert = new Alert(Alert.AlertType.ERROR);
//                                alert.setTitle("Error");
//                                alert.setHeaderText("Chyba pri vlozeni zaznamu.");
//                                alert.setContentText("Aktualni oblast vypylnena!");
//                                alert.showAndWait();
//                            }

                        } catch (NullPointerException | NumberFormatException | NoSuchElementException ex) {
                            Alert alert = new Alert(Alert.AlertType.ERROR);
                            alert.setTitle("Error");
                            alert.setHeaderText("Chyba při vytvoření zaznamu.");
                            alert.setContentText(ex.getMessage());
                            alert.showAndWait();
                        }
                    } else {
                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setTitle("Error");
                        alert.setHeaderText(null);
                        alert.setContentText("Špatně zadané údaje.");
                        alert.showAndWait();
                    }
                    stage.close();
                }
                );

                btnCancel.setOnAction((eventCance) -> {
                    stage.close();
                });

                grid.setPadding(
                        new Insets(SPACING, SPACING, SPACING, SPACING));
                grid.setHgap(SPACING);

                grid.setVgap(SPACING);

                grid.setMaxSize(
                        400, 600);
                grid.add(labelID, 0, 0);
                grid.add(tfID, 1, 0);
                grid.add(labelJmeno, 0, 1);
                grid.add(tfJmeno, 1, 1);
                grid.add(labelPriorita, 0, 2);
                grid.add(tfPriorita, 1, 2);
                grid.add(btnOk, 0, 3);
                grid.add(btnCancel, 1, 3);
                Scene scene = new Scene(grid);

                stage.setScene(scene);

                stage.setResizable(false);
                stage.show();

            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
        });
    }

//    private void zpristupniOblastAction() {
//        zpristupniOblast.setOnAction((event) -> {
//            if (!obsListOblast.isEmpty()) {
//                try {
//                    if (zpristupniOblast.getSelectionModel().getSelectedItem() == EnumPozice.AKTUALNI && aktualniOblast == null) {
//                        Alert alert = new Alert(Alert.AlertType.ERROR);
//                        alert.setTitle("Error");
//                        alert.setHeaderText(null);
//                        alert.setContentText("Aktualní oblast nenastavena.");
//                        alert.showAndWait();
//                    } else {
//                        if (zpristupniOblast.getSelectionModel().getSelectedItem() != EnumPozice.AKTUALNI) {
//                            Oblast oblast = spravaOblasti.zpristupniOblast(zpristupniOblast.getSelectionModel().getSelectedItem());
//                            aktualniOblast = oblast;
//                            zpristupniOblast.getSelectionModel().clearSelection();
//                            listOblasti.getSelectionModel().select(aktualniOblast.toString());
//                            obsListZaznam.clear();
//                            listZaznamy.setItems(obsListZaznam);
//
//                            vyplneniZaznamu();
//                        }
//                    }
//
//                } catch (Exception ex) {
//                    Alert alert = new Alert(Alert.AlertType.ERROR);
//                    alert.setTitle("Error");
//                    alert.setHeaderText(null);
//                    alert.setContentText(ex.getMessage());
//                    alert.showAndWait();
//                }
//            } else {
//                Alert alert = new Alert(Alert.AlertType.ERROR);
//                alert.setTitle("Error");
//                alert.setHeaderText(null);
//                alert.setContentText("Seznam je prazdný.");
//                alert.showAndWait();
//            }
//            zpristupniOblast.getSelectionModel().clearSelection();
//        });
//    }
    private void btnOdeberZaznamAction() {
        btnOdeberZaznam.setOnAction((event) -> {
//            if (!obsListOblast.isEmpty() && aktualniOblast != null) {
            Stage stage = new Stage();
            GridPane grid = new GridPane();
            Label labelID = new Label("Zadejte ID: ");
            labelID.setPrefWidth(90);

            TextField tfID = new TextField();
            Button btnOk = new Button("Ok");
            Button btnCancel = new Button("Cancel");
            tfID.setPrefWidth(90);
            btnOk.setPrefWidth(90);
            btnCancel.setPrefWidth(90);

            btnOk.setOnAction((eventOk) -> {
                if (!tfID.getText().isEmpty()) {
                    try {
                        //Iterator<Zaznam> it = aktualniOblast.getZaznamy().iterator();

                        Iterator<Zaznam> it = priorQueueZaznam.iterator();
                        Zaznam zaznam = null;
                        while (it.hasNext()) {
                            zaznam = it.next();
                            if (zaznam.getID() == Integer.parseInt(tfID.getText())) {
                                //spravaOblasti.odeberZaznam(zaznam);
                                //vyplneniListu();
                                priorQueueZaznam.odeber(zaznam.getPriority());
                                labelPocetPrioritniFronty.setText("Prioritni Fronta obsahuje " + sortedKapacita + " prvků z "
                                        + priorQueueZaznam.getPocetZaznamu() + " všech");
                                vyplneniZaznamu();
                                break;
                            }
//                            Alert alert = new Alert(Alert.AlertType.INFORMATION);
//                            alert.setTitle("");
//                            alert.setHeaderText(null);
//                            alert.setContentText("Zaznam neexistuje.");
//                            alert.showAndWait();
                        }
                        if (zaznam == null) {
                            Alert alert = new Alert(Alert.AlertType.ERROR);
                            alert.setTitle("Error");
                            alert.setHeaderText("Zaznam neexistuje.");
                            alert.setContentText(null);
                            alert.showAndWait();
                        } else {
//                            spravaOblasti.odeberZaznam(zaznam);
//                            aktualniOblast = spravaOblasti.zpristupniOblast(EnumPozice.AKTUALNI);
//                            vyplneniListu();
                            vyplneniZaznamu();
                        }
                    } catch (NullPointerException | NumberFormatException | NoSuchElementException ex) {
                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setTitle("Error");
                        alert.setHeaderText("Chyba při odebirani zaznamu.");
                        alert.setContentText(ex.getMessage());
                        alert.showAndWait();
                    }
                } else {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setHeaderText(null);
                    alert.setContentText("Špatně zadané údaje.");
                    alert.showAndWait();
                }
                stage.close();
            }
            );

            btnCancel.setOnAction((eventCance) -> {
                stage.close();
            });

            grid.setPadding(
                    new Insets(SPACING, SPACING, SPACING, SPACING));
            grid.setHgap(SPACING);

            grid.setVgap(SPACING);

            grid.setMaxSize(
                    400, 600);
            grid.add(labelID, 0, 0);
            grid.add(tfID, 1, 0);
            grid.add(btnOk, 0, 1);
            grid.add(btnCancel, 1, 1);
            Scene scene = new Scene(grid);

            stage.setTitle("Odebirani zaznamu.");
            stage.setScene(scene);

            stage.setResizable(false);
            stage.show();

            //vyplneniListu();
//            } else if (obsListOblast.isEmpty()) {
//                Alert alert = new Alert(Alert.AlertType.ERROR);
//                alert.setTitle("Error");
//                alert.setHeaderText("Chyba při odebírání záznamu.");
//                alert.setContentText("Seznam je prazdný.");
//                alert.showAndWait();
//            } else if (aktualniOblast == null) {
//                Alert alert = new Alert(Alert.AlertType.ERROR);
//                alert.setTitle("Error");
//                alert.setHeaderText("Chyba při odebírání záznamu.");
//                alert.setContentText("Aktualní oblast nenastavena.");
//                alert.showAndWait();
//            }
        });
    }

    private void btnOdeberMaxZaznamAction() {
        btnOdeberMaxZaznam.setOnAction((event) -> {
            //spravaOblasti.odeberMaxZaznam();
            //vyplneniListu();
            priorQueueZaznam.odeberMax();
            labelPocetPrioritniFronty.setText("Prioritni Fronta obsahuje " + sortedKapacita + " prvků z "
                    + priorQueueZaznam.getPocetZaznamu() + " všech");
            vyplneniZaznamu();
        });
    }

    private void btnZmenPriorituAction() {
        btnZmenPrioritu.setOnAction((event) -> {
            try {
                Stage stage = new Stage();
                GridPane grid = new GridPane();
                Label labelID = new Label("Zadejte ID zaznamu: ");
                Label labelPriorita = new Label("Zadejte novu prioritu: ");
                labelID.setPrefWidth(130);
                labelPriorita.setPrefWidth(130);

                TextField tfID = new TextField();
                TextField tfPriorita = new TextField();
                Button btnOk = new Button("Ok");
                Button btnCancel = new Button("Cancel");
                tfID.setPrefWidth(90);
                tfPriorita.setPrefWidth(90);
                btnOk.setPrefWidth(90);
                btnCancel.setPrefWidth(90);

                btnOk.setOnAction((eventOk) -> {
                    if (!tfID.getText().isEmpty() && !tfPriorita.getText().isEmpty()) {
                        try {
                            //Iterator<Zaznam> it = aktualniOblast.getZaznamy().iterator();
                            Iterator<Zaznam> it = priorQueueZaznam.iterator();
                            Zaznam zaznam = null;
                            boolean existuje = false;
                            while (it.hasNext()) {
                                zaznam = it.next();
                                if (zaznam.getID() == Integer.parseInt(tfID.getText())) {
                                    //spravaOblasti.zmenPrioritu(zaznam, Integer.parseInt(tfPriorita.getText()));
                                    priorQueueZaznam.zmenPrioritu(zaznam, Integer.parseInt(tfPriorita.getText()));
                                    vyplneniZaznamu();
                                    existuje = true;
                                    break;
                                }
                            }
                            if (!existuje) {
                                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                                alert.setTitle("");
                                alert.setHeaderText(null);
                                alert.setContentText("Zaznam neexistuje.");
                                alert.showAndWait();
                            }
                        } catch (NullPointerException | NumberFormatException | NoSuchElementException ex) {
                            Alert alert = new Alert(Alert.AlertType.ERROR);
                            alert.setTitle("Error");
                            alert.setHeaderText("Chyba při vytvoření zaznamu.");
                            alert.setContentText(ex.getMessage());
                            alert.showAndWait();
                        }
                    } else {
                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setTitle("Error");
                        alert.setHeaderText(null);
                        alert.setContentText("Špatně zadané údaje.");
                        alert.showAndWait();
                    }
                    stage.close();
                }
                );

                btnCancel.setOnAction((eventCance) -> {
                    stage.close();
                });

                grid.setPadding(
                        new Insets(SPACING, SPACING, SPACING, SPACING));
                grid.setHgap(SPACING);

                grid.setVgap(SPACING);

                grid.setMaxSize(
                        400, 600);
                grid.add(labelID, 0, 0);
                grid.add(tfID, 1, 0);
                grid.add(labelPriorita, 0, 1);
                grid.add(tfPriorita, 1, 1);
                grid.add(btnOk, 0, 2);
                grid.add(btnCancel, 1, 2);
                Scene scene = new Scene(grid);

                stage.setScene(scene);

                stage.setResizable(false);
                stage.show();

            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
        });
    }

    private void btnPreorganizujAction() {
        btnPreorganizuj.setOnAction((event) -> {
            //aktualniOblast.getZaznamy().preorganizuj();
            if (!priorQueueZaznam.jePrazdny()) {
                priorQueueZaznam.preorganizuj();
                vyplneniZaznamu();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("Seznam je prazdny.");
                alert.showAndWait();
            }
        });
    }

    private void btnZpristupniAction() {
        btnZpristupni.setOnAction((event) -> {
            if (!priorQueueZaznam.jePrazdny()) {
                aktualniZaznam = priorQueueZaznam.zpristupni();
                vyplneniZaznamu();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("Seznam je prazdny.");
                alert.showAndWait();
            }
//            if (aktualniOblast != null) {
//                Oblast oblast = spravaOblasti.zpristupniOblast(EnumPozice.AKTUALNI);
//                aktualniZaznam = (Zaznam) oblast.getZaznamy().zpristupni();
//                vyplneniZaznamu();
//            } else {
//                Alert alert = new Alert(Alert.AlertType.ERROR);
//                alert.setTitle("Error");
//                alert.setHeaderText(null);
//                alert.setContentText("Aktualní oblast nenastavena.");
//                alert.showAndWait();
//            }
        });
    }

    private void btnSelectAction() {
        btnSelect.setOnAction((event) -> {
            try {
                if (priorQueueZaznam.jePrazdny()) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setHeaderText(null);
                    alert.setContentText("Seznam je prazdny.");
                    alert.showAndWait();
                } else {
                    Stage stage = new Stage();
                    GridPane grid = new GridPane();
                    Label labelPriorita = new Label("Zadejte prioritu zaznamu: ");
                    labelPriorita.setPrefWidth(90);

                    TextField tfPriorita = new TextField();
                    Button btnOk = new Button("Ok");
                    Button btnCancel = new Button("Cancel");
                    tfPriorita.setPrefWidth(90);
                    btnOk.setPrefWidth(90);
                    btnCancel.setPrefWidth(90);

                    btnOk.setOnAction((eventOk) -> {
                        if (!tfPriorita.getText().isEmpty()) {
                            try {
//                            if (aktualniOblast != null) {
                                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                                alert.setTitle("Select zaznam");
                                alert.setHeaderText("Zaznam s k-tou nejvyšší prioritou:");
                                alert.setContentText(priorQueueZaznam
                                        .select(Integer.parseInt(tfPriorita.getText())).toString());
                                alert.showAndWait();
//                            } else {
//                                Alert alert = new Alert(Alert.AlertType.ERROR);
//                                alert.setTitle("Error");
//                                alert.setHeaderText(null);
//                                alert.setContentText("Aktualní oblast nenastavena.");
//                                alert.showAndWait();
//                            }
                            } catch (NullPointerException | NumberFormatException | NoSuchElementException ex) {
                                Alert alert = new Alert(Alert.AlertType.ERROR);
                                alert.setTitle("Error");
                                alert.setHeaderText("Chyba při vytvoření zaznamu.");
                                alert.setContentText(ex.getMessage());
                                alert.showAndWait();
                            }
                        } else {
                            Alert alert = new Alert(Alert.AlertType.ERROR);
                            alert.setTitle("Error");
                            alert.setHeaderText(null);
                            alert.setContentText("Špatně zadané údaje.");
                            alert.showAndWait();
                        }
                        stage.close();
                    }
                    );

                    btnCancel.setOnAction((eventCance) -> {
                        stage.close();
                    });

                    grid.setPadding(
                            new Insets(SPACING, SPACING, SPACING, SPACING));
                    grid.setHgap(SPACING);

                    grid.setVgap(SPACING);

                    grid.setMaxSize(
                            400, 600);
                    grid.add(labelPriorita, 0, 0);
                    grid.add(tfPriorita, 1, 0);
                    grid.add(btnOk, 0, 1);
                    grid.add(btnCancel, 1, 1);
                    Scene scene = new Scene(grid);

                    stage.setScene(scene);

                    stage.setResizable(false);
                    stage.show();
                }
            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
        });
    }

    private void btnRankAction() {
        btnRank.setOnAction((event) -> {
            try {
                if (priorQueueZaznam.jePrazdny()) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setHeaderText(null);
                    alert.setContentText("Seznam je prazdny.");
                    alert.showAndWait();
                } else {
                    Stage stage = new Stage();
                    GridPane grid = new GridPane();
                    Label labelID = new Label("Zadejte id zaznamu: ");
                    labelID.setPrefWidth(90);

                    TextField tfID = new TextField();
                    Button btnOk = new Button("Ok");
                    Button btnCancel = new Button("Cancel");
                    tfID.setPrefWidth(90);
                    btnOk.setPrefWidth(90);
                    btnCancel.setPrefWidth(90);

                    btnOk.setOnAction((eventOk) -> {
                        if (!tfID.getText().isEmpty()) {
                            try {
                                //if (aktualniOblast != null) {
//                                Iterator<Zaznam> it = aktualniOblast.getZaznamy().iterator();
                                Iterator<Zaznam> it = priorQueueZaznam.iterator();
                                Zaznam zaznam = null;
                                while (it.hasNext()) {
                                    zaznam = it.next();
                                    if (zaznam.getID() == Integer.parseInt(tfID.getText())) {
                                        Alert alert = new Alert(Alert.AlertType.INFORMATION);
                                        alert.setTitle("Rank zaznam");
                                        alert.setHeaderText("Cislo, kolik zaznamu má vyšší prioritu než vstupní zaznam:");
                                        alert.setContentText("" + priorQueueZaznam.rank(zaznam));
                                        alert.showAndWait();
                                        break;
                                    }
                                }
                                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                                alert.setTitle("");
                                alert.setHeaderText(null);
                                alert.setContentText("Zaznam neexistuje.");
                                alert.showAndWait();
//                            } else {
//                                Alert alert = new Alert(Alert.AlertType.ERROR);
//                                alert.setTitle("Error");
//                                alert.setHeaderText(null);
//                                alert.setContentText("Aktualní oblast nenastavena.");
//                                alert.showAndWait();
//                            }
                            } catch (NullPointerException | NumberFormatException | NoSuchElementException ex) {
                                Alert alert = new Alert(Alert.AlertType.ERROR);
                                alert.setTitle("Error");
                                alert.setHeaderText("Chyba při vytvoření zaznamu.");
                                alert.setContentText(ex.getMessage());
                                alert.showAndWait();
                            }
                        } else {
                            Alert alert = new Alert(Alert.AlertType.ERROR);
                            alert.setTitle("Error");
                            alert.setHeaderText(null);
                            alert.setContentText("Špatně zadané údaje.");
                            alert.showAndWait();
                        }
                        stage.close();
                    }
                    );

                    btnCancel.setOnAction((eventCance) -> {
                        stage.close();
                    });

                    grid.setPadding(
                            new Insets(SPACING, SPACING, SPACING, SPACING));
                    grid.setHgap(SPACING);

                    grid.setVgap(SPACING);

                    grid.setMaxSize(
                            400, 600);
                    grid.add(labelID, 0, 0);
                    grid.add(tfID, 1, 0);
                    grid.add(btnOk, 0, 1);
                    grid.add(btnCancel, 1, 1);
                    Scene scene = new Scene(grid);

                    stage.setScene(scene);

                    stage.setResizable(false);
                    stage.show();
                }
            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
        });
    }

    private void btnZrusAction() {
        btnZrus.setOnAction((event) -> {
            //obsListOblast.clear();
            obsListZaznam.clear();
            //spravaOblasti.zrus();
            priorQueueZaznam.zrus();
            //aktualniOblast = null;
            //listOblasti.setItems(obsListOblast);
            listZaznamy.setItems(obsListZaznam);
        });
    }

//    private void clickedOnListOblasti() {
//        listOblasti.addEventFilter(MouseEvent.MOUSE_CLICKED, event -> {
//            if (listOblasti.getSelectionModel().getSelectedItem() != null) {
//                listOblasti.getSelectionModel().clearSelection();
//            }
//            if (aktualniOblast != null) {
//                Iterator<Oblast> iterator = spravaOblasti.iterator();
//
//                while (iterator.hasNext()) {
//                    Oblast oblast = iterator.next();
//                    if (aktualniOblast == oblast) {
//                        listOblasti.getSelectionModel().select(oblast.toString());
//                        break;
//                    }
//                }
//            }
//        });
//    }
    private void clickedOnListZaznamu() {
        listZaznamy.addEventFilter(MouseEvent.MOUSE_CLICKED, event -> {
            if (listZaznamy.getSelectionModel().getSelectedItem() != null) {
                listZaznamy.getSelectionModel().clearSelection();
                if (aktualniZaznam != null) {
                    listZaznamy.getSelectionModel().select(aktualniZaznam.toString());
                }
            }
        });
    }

    private void vyplneniZaznamu() {
        obsListZaznam.clear();
        //Iterator<Zaznam> it = aktualniOblast.getZaznamy().iterator();
        Iterator<Zaznam> it = priorQueueZaznam.iterator();
        Zaznam zaznam = null;
        while (it.hasNext()) {
            zaznam = it.next();
            obsListZaznam.add(zaznam.toString());
        }
        listZaznamy.setItems(obsListZaznam);
        if (aktualniZaznam != null) {
            listZaznamy.getSelectionModel().select(aktualniZaznam.toString());
        }
    }

//    private void vyplneniListu() {
//        obsListOblast.clear();
//
//        Iterator<Oblast> iteratorOblasti = spravaOblasti.iterator();
//        Oblast oblast = null;
//        while (iteratorOblasti.hasNext()) {
//            oblast = iteratorOblasti.next();
//            obsListOblast.add(oblast.toString());
//        }
//        listOblasti.setItems(obsListOblast);
//
//        if (aktualniOblast != null) {
//            Iterator<Oblast> iterator = spravaOblasti.iterator();
//
//            while (iterator.hasNext()) {
//                Oblast obl = iterator.next();
//                if (aktualniOblast == obl) {
//                    listOblasti.getSelectionModel().select(obl.toString());
//                    break;
//                }
//            }
//        }
//    }
}
