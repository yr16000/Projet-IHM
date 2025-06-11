module org.example.projet_ihm {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;


    opens org.example.projet_ihm to javafx.fxml;
    exports org.example.projet_ihm;
    exports org.example.projet_ihm.VIEW;
    opens org.example.projet_ihm.VIEW to javafx.fxml;


}