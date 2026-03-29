module cr.ac.ucenfotec.subastasfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens cr.ac.ucenfotec.subastasfx to javafx.fxml;
    exports cr.ac.ucenfotec.subastasfx;
}