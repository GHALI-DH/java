package controlleur;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Label; // Ajouté pour le Label de l'interface
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.ObservableList;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import models.Employe;
import models.Producteur;
import implimentation.GestionEmployeDb;
import models.Vendeur;
import models.Representant;
import models.Manutentionnaire;
import java.util.List;

public class Controller {

    @FXML private TextField txtName;
    @FXML private TextField txtAge;
    @FXML private TextField txtValeur;
    @FXML private TextField txtEntre;
    @FXML private Label lblSalaireMoyen; 

    @FXML private TableView<Employe> tableEmployes;
    @FXML private TableColumn<Employe, Integer> colId;
    @FXML private TableColumn<Employe, String> colNom;
    @FXML private TableColumn<Employe, Integer> colAge;
    @FXML private TableColumn<Employe, String> colDate;
    @FXML private TableColumn<Employe, Double> colSalaire;
    @FXML private javafx.scene.control.ComboBox<String> comboTypeEmploye;


    private ObservableList<Employe> listeEmployes = FXCollections.observableArrayList();
    private boolean validateInputs() {
        if (txtName.getText().isBlank()
            || txtAge.getText().isBlank()
            || txtValeur.getText().isBlank()
            || txtEntre.getText().isBlank()) {
            showInfo("Erreur", "Veuillez remplir tous les champs avant de continuer.");
            return false;
        }
        return true;
    }
    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colAge.setCellValueFactory(new PropertyValueFactory<>("age"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("dateEntre"));
        colSalaire.setCellValueFactory(new PropertyValueFactory<>("salaire"));
        comboTypeEmploye.getItems().addAll(
                "VENDEUR",
                "REPRESENTANT",
                "PRODUCTEUR",
                "MANUTENTIONNAIRE"
        );
            comboTypeEmploye.setValue("PRODUCTEUR");
            txtAge.setTextFormatter(new javafx.scene.control.TextFormatter<>(c -> {
                return c.getControlNewText().matches("\\d*") ? c : null;
            }));

            txtValeur.setTextFormatter(new javafx.scene.control.TextFormatter<>(c -> {
                return c.getControlNewText().matches("\\d*(\\.\\d*)?") ? c : null;
            }));
            tableEmployes.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
                if (newSelection != null) {
                    txtName.setText(newSelection.getNom());
                    txtAge.setText(String.valueOf(newSelection.getAge()));
                    txtEntre.setText(newSelection.getDateEntre());
                }
            });
        tableEmployes.setItems(listeEmployes);
        afficherAction();
    }

    @FXML
    private void ajouterAction(ActionEvent event) {
        try {
            if (!validateInputs()) return;

            String nom = txtName.getText().trim();
            int age = Integer.parseInt(txtAge.getText().trim());
            double valeur = Double.parseDouble(txtValeur.getText().trim()); // used as chiffreAffaire, nbHeure, or unitePro
            String dateEntre = txtEntre.getText().trim();
            String type = comboTypeEmploye.getValue();
            Employe employe;

            switch (type) {
                case "VENDEUR":
                    employe = new Vendeur(nom, age, dateEntre, valeur); // valeur = chiffreAffaire
                    break;
                case "REPRESENTANT":
                    employe = new Representant(nom, age, dateEntre, valeur); // valeur = chiffreAffaire
                    break;
                case "MANUTENTIONNAIRE":
                    employe = new Manutentionnaire(nom, age, dateEntre, valeur); // valeur = nbHeure
                    break;
                case "PRODUCTEUR":
                    employe = new Producteur(nom, age, dateEntre, (int) valeur); // valeur = unitePro
                    break;
                default:
                    showInfo("Erreur", "Type employé inconnu.");
                    return;
            }

            GestionEmployeDb.addEmployee(employe, type, valeur, false);
            listeEmployes.add(employe);

            showInfo("Succès", "Employé ajouté : " + nom + " (" + type + ")");
            clearFields();
        } catch (NumberFormatException e) {
            showInfo("Erreur", "Âge et valeur doivent être des nombres valides.");
        } catch (Exception e) {
            showInfo("Erreur", e.getMessage());
        }
    }
    @FXML
    private void modifierAction(ActionEvent event) {
        Employe selected = tableEmployes.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showInfo("Erreur", "Veuillez sélectionner un employé dans le tableau.");
            return;
        }

        try {
            if (!validateInputs()) return;

            String nom = txtName.getText().trim();
            int age = Integer.parseInt(txtAge.getText().trim());
            double valeur = Double.parseDouble(txtValeur.getText().trim());
            String date = txtEntre.getText().trim();
            String type = comboTypeEmploye.getValue();

            // Création de l'objet pour recalculer dynamiquement le salaire
            Employe updated = switch (type) {
                case "VENDEUR" -> new Vendeur(nom, age, date, valeur);
                case "REPRESENTANT" -> new Representant(nom, age, date, valeur);
                case "PRODUCTEUR" -> new Producteur(nom, age, date, (int) valeur);
                default -> new Manutentionnaire(nom, age, date, valeur);
            };
            updated.setId(selected.getId());
            GestionEmployeDb.updateEmployee(updated, nom, age, date, valeur, false);

            afficherAction();
            clearFields();
            showInfo("Succès", "L'employé et son salaire ont été mis à jour.");

        } catch (Exception e) {
            showInfo("Erreur", "Saisie invalide : " + e.getMessage());
        }
    }
    @FXML
    private void supprimerAction(ActionEvent event) {
        Employe selected = tableEmployes.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                GestionEmployeDb.deleteEmployee(selected.getId());
                listeEmployes.remove(selected);
                showInfo("Suppression", "Employé supprimé.");
            } catch (Exception e) {
                showInfo("Erreur", e.getMessage());
            }
        } else {
            showInfo("Erreur", "Veuillez sélectionner un employé à supprimer.");
        }
    }

    @FXML
    private void afficherAction() {
        try {
            List<Employe> data = GestionEmployeDb.getAllEmployees();
            if (data != null) {
                listeEmployes.setAll(data);
            }
        } catch (Exception e) {
            showInfo("Erreur", "Impossible de charger les employés : " + e.getMessage());
        }
    }

    @FXML
    private void salaireMoyenAction() {
        try {
            double moyenne = GestionEmployeDb.getAverageSalary();
            lblSalaireMoyen.setText(String.format("Salaire moyen : %.2f Dhs", moyenne));
            showInfo("Salaire Moyen", "Le salaire moyen est : " + moyenne + " DH");
        } catch (Exception e) {
            showInfo("Erreur", e.getMessage());
        }
    }

    private void clearFields() {
        txtName.clear();
        txtAge.clear();
        txtValeur.clear();
        txtEntre.clear();
    }

    private void showInfo(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}