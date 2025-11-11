module cz.filipciksps.filipcikaplikace {
    requires javafx.controls;
    requires javafx.fxml;


    opens cz.filipciksps.filipcikaplikace to javafx.fxml;
    exports cz.filipciksps.filipcikaplikace;
}