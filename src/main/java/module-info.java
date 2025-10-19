module com.rodriguezaidan.colorchooserapp {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.rodriguezaidan.colorchooserapp to javafx.fxml;
    exports com.rodriguezaidan.colorchooserapp;
}