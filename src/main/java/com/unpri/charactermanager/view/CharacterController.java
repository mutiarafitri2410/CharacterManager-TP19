
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.beans.value.ChangeListener;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;
import javafx.scene.Node;

public class CharacterController {

    @FXML private TextField nameField;
    @FXML private ComboBox<CharacterType> typeCombo;
    @FXML private ComboBox<String> filterCombo;
    @FXML private Spinner<Integer> levelSpinner;

    @FXML private Label nameCounter;
    @FXML private Label messageLabel;
    @FXML private Label countLabel;
    @FXML private Label statusLabel;

    @FXML private Button saveButton;
    @FXML private Button deleteButton;

    @FXML private VBox cardsBox;

    private CharacterManager manager;
    private Character selectedCharacter;
    private boolean hasError = false;

    @FXML
    public void initialize() {

        typeCombo.getItems().setAll(CharacterType.values());
        typeCombo.setValue(CharacterType.WARRIOR);

        filterCombo.getItems().setAll(
                "SEMUA",
                "WARRIOR",
                "MAGE",
                "ARCHER",
                "HEALER"
        );
        filterCombo.setValue("SEMUA");

        levelSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 99, 1)
        );

        ChangeListener<String> nameListener =
                (observable, oldValue, newValue) -> updateNameCounter(newValue);

        nameField.textProperty().addListener(nameListener);

        updateNameCounter(nameField.getText());

        deleteButton.setDisable(true);
        statusLabel.setText("Belum ada karakter dipilih.");
    }

    public void setManager(CharacterManager manager) {
        this.manager = manager;
        refreshList();
    }

    private void updateNameCounter(String name) {
        if (name == null) {
            name = "";
        }

        nameCounter.setText(name.length() + "/20");

        saveButton.setDisable(name.trim().isEmpty());

        if (hasError) {
            messageLabel.setText("");
            hasError = false;
        }
    }

    private boolean validateName(String name) {

        if (name == null || name.trim().isEmpty()) {
            showError("Nama karakter wajib diisi.");
            return false;
        }

        String cleanName = name.trim();

        if (cleanName.length() < 3 || cleanName.length() > 20) {
            showError("Nama harus terdiri dari 3 sampai 20 karakter.");
            return false;
        }

        if (!cleanName.matches("[a-zA-Z ]+")) {
            showError("Nama hanya boleh menggunakan huruf dan spasi.");
            return false;
        }

        if (manager.findByName(cleanName) != null) {
            showError("Nama karakter sudah digunakan.");
            return false;
        }

        return true;
    }

    private void showError(String message) {
        messageLabel.setText(message);
        hasError = true;
    }

    @FXML
    private void handleSave() {

        if (manager == null) {
            showError("Data karakter belum siap.");
            return;
        }

        String name = nameField.getText();

        if (!validateName(name)) {
            return;
        }

        Character character = new Character(
                name.trim(),
                typeCombo.getValue(),
                levelSpinner.getValue(),
                100 * levelSpinner.getValue(),
                10 * levelSpinner.getValue()
        );

        if (manager.addCharacter(character)) {
            messageLabel.setText("Karakter berhasil disimpan.");
            hasError = false;

            refreshList();
            resetForm();
        } else {
            showError("Karakter gagal disimpan.");
        }
    }

    @FXML
    private void handleNameKey(KeyEvent event) {

        if (event.getCode() == KeyCode.ESCAPE) {
            resetForm();
            event.consume();
        }
    }

    private void resetForm() {
        nameField.clear();
        typeCombo.setValue(CharacterType.WARRIOR);
        levelSpinner.getValueFactory().setValue(1);

        messageLabel.setText("");
        hasError = false;

        nameField.requestFocus();
    }

    @FXML
    private void handleFilter() {

        if (manager == null || filterCombo.getValue() == null) {
            return;
        }

        refreshList();
    }

    private void refreshList() {

        if (manager == null) {
            return;
        }

        cardsBox.getChildren().clear();

        String selectedFilter = filterCombo.getValue();

        java.util.List<Character> visibleCharacters;

        if (selectedFilter == null || selectedFilter.equals("SEMUA")) {
            visibleCharacters = manager.getAllCharacters();
        } else {
            CharacterType type =
                    CharacterType.valueOf(selectedFilter);

            visibleCharacters = manager.findByType(type);
        }

        for (Character character : visibleCharacters) {
            Label card = createCard(character);
            cardsBox.getChildren().add(card);
        }

        countLabel.setText(
                visibleCharacters.size() + " dari "
                + manager.getTotalCharacters() + " karakter"
        );
    }

    private Label createCard(Character character) {

        Label card = new Label(
                character.getName()
                + "\n" + character.getType()
                + "\nLevel: " + character.getLevel()
                + "\nHP: " + character.getHitPoints()
                + " | Attack: " + character.getAttackPower()
        );

        card.setMaxWidth(Double.MAX_VALUE);
        card.setMinHeight(105);
        card.setWrapText(true);
        card.setStyle(
                "-fx-background-color: #f0f3f8;"
                + "-fx-padding: 15;"
                + "-fx-background-radius: 10;"
                + "-fx-font-size: 14px;"
                + "-fx-cursor: hand;"
        );

        Tooltip.install(
                card,
                new Tooltip(
                        "HP: " + character.getHitPoints()
                        + " | Attack: " + character.getAttackPower()
                )
        );

        card.setOnMouseEntered(event -> {
            if (selectedCharacter != character) {
                card.setStyle(
                        "-fx-background-color: #dce8ff;"
                        + "-fx-padding: 15;"
                        + "-fx-background-radius: 10;"
                        + "-fx-font-size: 14px;"
                        + "-fx-cursor: hand;"
                );
            }
        });

        card.setOnMouseExited(event -> {
            if (selectedCharacter != character) {
                card.setStyle(
                        "-fx-background-color: #f0f3f8;"
                        + "-fx-padding: 15;"
                        + "-fx-background-radius: 10;"
                        + "-fx-font-size: 14px;"
                        + "-fx-cursor: hand;"
                );
            }
        });

        card.setOnMouseClicked(event -> {

            if (event.getClickCount() == 2) {
                nameField.setText(character.getName());
                nameField.requestFocus();
                nameField.selectAll();
                return;
            }

            selectCard(character, card);
        });

        return card;
    }

    private void selectCard(Character character, Node selectedNode) {

        selectedCharacter = character;

        for (Node node : cardsBox.getChildren()) {
            node.setStyle(
                    "-fx-background-color: #f0f3f8;"
                    + "-fx-padding: 15;"
                    + "-fx-background-radius: 10;"
                    + "-fx-font-size: 14px;"
                    + "-fx-cursor: hand;"
            );
        }

        selectedNode.setStyle(
                "-fx-background-color: #b9d3ff;"
                + "-fx-padding: 15;"
                + "-fx-background-radius: 10;"
                + "-fx-font-size: 14px;"
                + "-fx-cursor: hand;"
        );

        deleteButton.setDisable(false);

        statusLabel.setText(
                "Dipilih: " + character.getName()
                + " | Role: " + character.getType()
                + " | Level: " + character.getLevel()
        );
    }

    @FXML
    private void handleDelete() {

        if (manager == null || selectedCharacter == null) {
            return;
        }

        String name = selectedCharacter.getName();

        if (manager.removeCharacter(name)) {
            selectedCharacter = null;
            deleteButton.setDisable(true);
            statusLabel.setText("Karakter " + name + " berhasil dihapus.");

            refreshList();
        }
    }
}
