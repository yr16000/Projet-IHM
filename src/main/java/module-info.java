module org.example.projet_ihm {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires com.google.gson;


    opens org.example.projet_ihm to javafx.fxml;
    exports org.example.projet_ihm;
    exports org.example.projet_ihm.VIEW;
    opens org.example.projet_ihm.VIEW to javafx.fxml;
    opens org.example.projet_ihm.MODEL to javafx.fxml, com.google.gson;
    opens org.example.projet_ihm.CONTROLLER to javafx.fxml;

    exports org.example.projet_ihm.MODEL;
    exports org.example.projet_ihm.CONTROLLER;


}