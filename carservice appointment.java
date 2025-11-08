package application;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Main extends Application {

    private ObservableList<Appointment> appointments = FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {
        // Input fields
        TextField nameField = new TextField();
        nameField.setPromptText("Customer Name");

        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone Number");

        TextField carField = new TextField();
        carField.setPromptText("Car Model");

        DatePicker datePicker = new DatePicker();

        ComboBox<String> serviceBox = new ComboBox<>();
        serviceBox.getItems().addAll("Oil Change", "Full Wash", "Brake Check", "General Service");

        Button bookBtn = new Button("Book Appointment");
        ListView<Appointment> listView = new ListView<>(appointments);

        // Button action
        bookBtn.setOnAction(e -> {
            String name = nameField.getText();
            String phone = phoneField.getText();
            String car = carField.getText();
            String service = serviceBox.getValue();
            var date = datePicker.getValue();

            if (name.isEmpty() || phone.isEmpty() || car.isEmpty() || service == null || date == null) {
                showAlert("Error", "Please fill all fields!");
            } else {
                Appointment a = new Appointment(name, phone, car, service, date.toString());
                appointments.add(a);
                nameField.clear();
                phoneField.clear();
                carField.clear();
                serviceBox.setValue(null);
                datePicker.setValue(null);
                showAlert("Success", "Appointment booked!");
            }
        });

        // Layout
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(
                new Label("🚗 Car Service Scheduler"),
                nameField, phoneField, carField, datePicker, serviceBox, bookBtn,
                new Label("Appointments:"), listView
        );

        Scene scene = new Scene(layout, 400, 500);
        stage.setScene(scene);
        stage.setTitle("Car Service Scheduler");
        stage.show();
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
package application;

public class Appointment {
    private String name;
    private String phone;
    private String car;
    private String service;
    private String date;

    public Appointment(String name, String phone, String car, String service, String date) {
        this.name = name;
        this.phone = phone;
        this.car = car;
        this.service = service;
        this.date = date;
    }

    @Override
    public String toString() {
        return date + " | " + name + " | " + car + " | " + service;
    }
}
