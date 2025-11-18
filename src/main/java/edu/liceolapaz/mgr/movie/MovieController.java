package edu.liceolapaz.mgr.movie;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.ComboBox;

public class MovieController implements Initializable {
    @FXML
    private TableView<Movie> movieTable;

    @FXML
    private TextField titleField;
    @FXML
    private TextField directorField;
    @FXML
    private TextField yearField;
    @FXML
    private ComboBox<String> genreComboBox;
    @FXML
    private Button addButton;

    private ObservableList<Movie> movieList;

    @Override
    public void initialize(java.net.URL location, java.util.ResourceBundle resources) {
        movieList = FXCollections.observableArrayList();
        movieTable.setItems(movieList);
    }

    @FXML
    protected void onAddButtonClick(ActionEvent event) {
        String title = titleField.getText();
        String director = directorField.getText();
        String genre = genreComboBox.getValue();
        int year = 0;
        try {
            year = Integer.parseInt(yearField.getText());
        } catch (NumberFormatException e) {
            showAlert("Error de Formato", "El año debe ser un número entero válido.");
            return;
        }

        Movie newMovie = new Movie(title, director, year, genre);
        movieList.add(newMovie);

        titleField.clear();
        directorField.clear();
        yearField.clear();
        genreComboBox.setValue(null);
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    public void onAddButtonAction(ActionEvent actionEvent) {
    }
}
