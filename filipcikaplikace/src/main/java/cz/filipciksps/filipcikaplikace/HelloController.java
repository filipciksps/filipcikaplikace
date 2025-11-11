package cz.filipciksps.filipcikaplikace;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.Random;

public class HelloController {

    @FXML
    private Label labelCislo;
    String cisloBin="0101";

    @FXML
    private Label labelVysledek;

    @FXML
    private TextField txtfield1;

    @FXML
    private TextField txtfield2;

    @FXML
    void btnVyhodnot(ActionEvent event) {

    }

    @FXML
    void btnVytvor(int event) {
        String cisloBin="0101";
        int hodnotaDecimalni = Integer.parseInt(cisloBin,2);

        String cisloHex="1f";
        hodnotaDecimalni = Integer.parseInt(cisloHex, 16);

        Random rnd = new Random();
        int cislo = rnd.nextInt(250);
        btnVytvor(cislo);

    }

}
