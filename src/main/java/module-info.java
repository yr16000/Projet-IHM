module org.example.projet_ihm {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.projet_ihm to javafx.fxml;
    exports org.example.projet_ihm;
}