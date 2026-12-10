package com.example.konyvtar_2;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.util.ArrayList;
import java.util.Scanner;

public class HelloController {

    @FXML
    private TextField fileTextfield;
    @FXML
    private Label infoLabel;
    @FXML
    private ListView<Konyv> konyvListView;
    @FXML
    private Button betoltesButton;
    @FXML
    private RadioButton cimRadioButton;
    @FXML
    private RadioButton kiadas_eveRadioButton;
    @FXML
    private RadioButton szerzoRadioButton;
    @FXML
    private RadioButton mufajRadioButton;
    @FXML
    private TextField keresesTextField;
    @FXML
    private CheckBox kolcsonozhetoCheckBox;

    ArrayList<Konyv> konyvArrayList = new ArrayList<>();

    @FXML
    protected void Betoltes() {
        Scanner scanner = null;
        String fileNev = fileTextfield.getText();

        try {
            scanner = new Scanner(HelloApplication.class.getResourceAsStream(fileNev));
            scanner.nextLine();

            while (scanner.hasNext()) {
                String[] data = scanner.nextLine().split(";");
                konyvArrayList.add(new Konyv(data[0], data[1], data[2], Integer.parseInt(data[3]), Boolean.parseBoolean(data[4])));
            }

            infoLabel.setText(konyvArrayList.size() + " db könyv betöltve");
            konyvListView.getItems().clear();
            konyvListView.getItems().addAll(konyvArrayList);
            betoltesButton.setDisable(true);
        } catch (Exception e) {
            infoLabel.setText("Nem sikerült betölteni a fájlt");
        } finally {
            if (scanner != null) scanner.close();
        }
    }

    @FXML
    protected void Kereses() {
        Boolean cim = cimRadioButton.isSelected();
        Boolean szerzo = szerzoRadioButton.isSelected();
        Boolean kiadas_eve = kiadas_eveRadioButton.isSelected();
        Boolean mufaj = mufajRadioButton.isSelected();
        Boolean kolcsonozheto = kolcsonozhetoCheckBox.isSelected();
        String kereses = keresesTextField.getText();

        if (!cim && !szerzo && !kiadas_eve && !mufaj || kereses.equals("")) return;

        if (cim) {
            if (kolcsonozheto) {
                konyvListView.getItems().clear();
                konyvListView.getItems().addAll(
                        konyvArrayList.stream().filter(k -> k.cim.toLowerCase().contains(kereses.toLowerCase()) && k.kolcsonzheto).toList()
                );
            } else {
                konyvListView.getItems().clear();
                konyvListView.getItems().addAll(
                        konyvArrayList.stream().filter(k -> k.cim.toLowerCase().contains(kereses.toLowerCase())).toList()
                );
            }
            infoLabel.setText(konyvListView.getItems().size() + " db találat a keresésre:");
        }

        else if (szerzo) {
            if (kolcsonozheto) {
                konyvListView.getItems().clear();
                konyvListView.getItems().addAll(
                        konyvArrayList.stream().filter(k -> k.szerzo.toLowerCase().contains(kereses.toLowerCase()) && k.kolcsonzheto).toList()
                );
            } else {
                konyvListView.getItems().clear();
                konyvListView.getItems().addAll(
                        konyvArrayList.stream().filter(k -> k.szerzo.toLowerCase().contains(kereses.toLowerCase())).toList()
                );
            }
            infoLabel.setText(konyvListView.getItems().size() + " db találat a keresésre:");
        }

        else if (kiadas_eve) {
            if (kolcsonozheto) {
                konyvListView.getItems().clear();
                konyvListView.getItems().addAll(
                        konyvArrayList.stream().filter(k -> String.valueOf(k.kiadas_eve).contains(kereses) && k.kolcsonzheto).toList()
                );
            } else {
                konyvListView.getItems().clear();
                konyvListView.getItems().addAll(
                        konyvArrayList.stream().filter(k -> String.valueOf(k.kiadas_eve).contains(kereses)).toList()
                );
            }
            infoLabel.setText(konyvListView.getItems().size() + " db találat a keresésre:");
        }

        else if (mufaj) {
            if (kolcsonozheto) {
                konyvListView.getItems().clear();
                konyvListView.getItems().addAll(
                        konyvArrayList.stream().filter(k -> k.mufaj.toLowerCase().contains(kereses.toLowerCase()) && k.kolcsonzheto).toList()
                );
            } else {
                konyvListView.getItems().clear();
                konyvListView.getItems().addAll(
                        konyvArrayList.stream().filter(k -> k.mufaj.toLowerCase().contains(kereses.toLowerCase())).toList()
                );
            }
            infoLabel.setText(konyvListView.getItems().size() + " db találat a keresésre:");
        }
    }

    @FXML
    protected void OsszesMegjelenitese() {
        konyvListView.getItems().clear();
        konyvListView.getItems().addAll(konyvArrayList);
        infoLabel.setText(konyvArrayList.size() + " db könyv megjelenítve");
    }

}