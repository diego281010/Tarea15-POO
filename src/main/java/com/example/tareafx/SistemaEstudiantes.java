package com.example.tareafx;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SistemaEstudiantes extends Application {

    private ObservableList<String> listaEstudiantes = FXCollections.observableArrayList();
    private double sumaNotas = 0;
    private int cantidadNotas = 0;

    @Override
    public void start(Stage stage) {

        // Labels
        Label titulo = new Label("Sistema de Gestión de Estudiantes");
        titulo.getStyleClass().addAll("h2");
        Label lblNombre = new Label("Nombre del estudiante:");
        Label lblMateria = new Label("Materia:");
        Label lblNota = new Label("Calificación:");
        Label lblResultado = new Label("Promedio: ");
        lblResultado.getStyleClass().addAll("alert", "alert-info");

        // TextFields
        TextField txtNombre = new TextField();
        TextField txtNota = new TextField();

        txtNombre.getStyleClass().add("form-control");
        txtNota.getStyleClass().add("form-control");

        // ComboBox
        ComboBox<String> cbMateria = new ComboBox<>();
        cbMateria.getItems().addAll(
                "Matemáticas",
                "Programación",
                "Física",
                "Base de Datos"
        );
        cbMateria.setPromptText("Seleccione una materia");
        cbMateria.getStyleClass().add("form-control");

        // ListView
        ListView<String> listView = new ListView<>(listaEstudiantes);
        listView.setPrefHeight(200);
        listView.getStyleClass().add("list-group");

        // Botón agregar
        Button btnAgregar = new Button("Agregar estudiante");

        btnAgregar.setOnAction(e -> {
            try {
                String nombre = txtNombre.getText();
                String materia = cbMateria.getValue();
                double nota = Double.parseDouble(txtNota.getText());

                if (nombre.isEmpty() || materia == null) {
                    mostrarAlerta("Complete todos los campos.");
                    return;
                }

                listaEstudiantes.add(
                        nombre + " | " + materia + " | Nota: " + nota
                );

                sumaNotas += nota;
                cantidadNotas++;

                txtNombre.clear();
                txtNota.clear();

            } catch (NumberFormatException ex) {
                mostrarAlerta("Ingrese una calificación válida.");
            }
        });
        btnAgregar.getStyleClass().addAll("btn", "btn-success");

        // Botón calcular promedio
        Button btnPromedio = new Button("Calcular promedio");

        btnPromedio.setOnAction(e -> {
            if (cantidadNotas > 0) {
                double promedio = sumaNotas / cantidadNotas;
                lblResultado.setText(
                        String.format("Promedio: %.2f", promedio)
                );
            }
        });

        btnPromedio.getStyleClass().addAll("btn", "btn-primary");

        btnAgregar.setMaxWidth(Double.MAX_VALUE);
        btnPromedio.setMaxWidth(Double.MAX_VALUE);

        VBox root = new VBox(15,
                lblNombre,
                txtNombre,
                lblMateria,
                cbMateria,
                lblNota,
                txtNota,
                btnAgregar,
                listView,
                btnPromedio,
                lblResultado
        );

        root.setPadding(new Insets(20));
        root.setStyle("fx-alignment: center;");
//        root.setFillWidth(true);

        Scene scene = new Scene(root, 400, 500);
        scene.getStylesheets().add(org.kordamp.bootstrapfx.BootstrapFX.bootstrapFXStylesheet());
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());

        stage.setTitle("Sistema de Estudiantes");
        stage.setScene(scene);
        stage.show();
    }

    private void mostrarAlerta(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}