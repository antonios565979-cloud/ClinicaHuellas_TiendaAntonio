module org.example.clinicahuellas {
    requires javafx.controls;
    requires javafx.fxml;

    opens org.example.clinicahuellas to javafx.fxml;
    opens org.example.clinicahuellas.controller to javafx.fxml;

    exports org.example.clinicahuellas;
    exports org.example.clinicahuellas.controller;
    exports org.example.clinicahuellas.model;
    exports org.example.clinicahuellas.data;
}