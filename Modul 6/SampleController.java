package Application;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;

public class SampleController implements Initializable {

    @FXML
    private TableView<Mahasiswa> tblMhs;

    @FXML
    private TableColumn<Mahasiswa, String> colNama;

    @FXML
    private TableColumn<Mahasiswa, String> colNim;

    private ObservableList<Mahasiswa> list;

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));
        colNim.setCellValueFactory(new PropertyValueFactory<>("nim"));

        tblMhs.setEditable(true);
        colNama.setCellFactory(TextFieldTableCell.forTableColumn());
        colNama.setOnEditCommit(event -> {
            Mahasiswa mhs = event.getRowValue();
            mhs.setNama(event.getNewValue());
        });

        List<Mahasiswa> members = new ArrayList<>(List.of(
            new Mahasiswa(1, "fatih", "123"),
            new Mahasiswa(2, "lana", "123"),
            new Mahasiswa(3, "hafi", "124123"),
            new Mahasiswa(4, "itib", "1241234"),
            new Mahasiswa(5, "izai", "1241235"),
            new Mahasiswa(6, "deni", "1241236"),
            new Mahasiswa(7, "favian", "1241237"),
            new Mahasiswa(8, "rayyan", "1241238"),
            new Mahasiswa(9, "daus", "1241239"),
            new Mahasiswa(10, "gerry", "1241240")
        ));

        list = FXCollections.observableArrayList(members);
        tblMhs.setItems(list);
    }
}