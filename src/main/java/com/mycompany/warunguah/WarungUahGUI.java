
package com.mycompany.warunguah;

import java.util.ArrayList;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class WarungUahGUI extends Application {

    @Override
    public void start(Stage primaryStage) {

        ArrayList<Menu> daftarMenu = new ArrayList<>();
        ArrayList<Transaksi> daftarTransaksi = new ArrayList<>();

        daftarMenu.add(new Makanan(1, "Pecel"));
        daftarMenu.add(new Makanan(2, "Soto"));
        daftarMenu.add(new Makanan(3, "Rujak Soun"));
        daftarMenu.add(new Makanan(4, "Lontong Sayur"));
        daftarMenu.add(new Makanan(5, "Nasi Sayur"));
        daftarMenu.add(new Makanan(6, "Lontong Kecap"));
        daftarMenu.add(new Makanan(7, "Gorengan"));
        daftarMenu.add(new Minuman(8, "Es Cendol"));
        daftarMenu.add(new Minuman(9, "Es Teh"));
        daftarMenu.add(new Minuman(10, "Es Cincau"));
        daftarMenu.add(new Minuman(11, "Air Mineral"));

        Label judul = new Label("WARUNG UAH");
        Label subjudul = new Label("Form Pencatatan Pesanan");

        Label lblNama = new Label("Nama Pelanggan:");
        TextField txtNama = new TextField();
        txtNama.setPromptText("Masukkan nama pelanggan");

        Label lblDaftarMenu = new Label("DAFTAR MENU");

        String daftarMenuTeks = "";

        for (Menu menu : daftarMenu) {
            daftarMenuTeks += menu.getId() + ". "
                    + menu.getNama() + " - "
                    + menu.getJenis() + "\n";
        }

        Label isiMenu = new Label(daftarMenuTeks);

        Label lblIdMenu = new Label("ID Menu:");
        TextField txtIdMenu = new TextField();
        txtIdMenu.setPromptText("Masukkan ID menu");

        Label lblJumlah = new Label("Jumlah Pesanan:");
        TextField txtJumlah = new TextField();
        txtJumlah.setPromptText("Masukkan jumlah pesanan");

        Button btnSimpan = new Button("Simpan Pesanan");
        Button btnReset = new Button("Reset Form");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);
        grid.setPadding(new Insets(15));

        grid.add(lblNama, 0, 0);
        grid.add(txtNama, 1, 0);

        grid.add(lblIdMenu, 0, 1);
        grid.add(txtIdMenu, 1, 1);

        grid.add(lblJumlah, 0, 2);
        grid.add(txtJumlah, 1, 2);

        HBox tombol = new HBox(10, btnSimpan, btnReset);

        VBox layout = new VBox(10,
                judul,
                subjudul,
                lblDaftarMenu,
                isiMenu,
                grid,
                tombol
        );

        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));

        btnReset.setOnAction(e -> {
            txtNama.clear();
            txtIdMenu.clear();
            txtJumlah.clear();
            txtNama.requestFocus();
        });

        btnSimpan.setOnAction(e -> {

            String nama = txtNama.getText().trim();
            String strId = txtIdMenu.getText().trim();
            String strJumlah = txtJumlah.getText().trim();

            if (nama.isEmpty() || strId.isEmpty() || strJumlah.isEmpty()) {
                tampilkanAlert(AlertType.WARNING, "Peringatan",
                        "Seluruh kolom wajib diisi!");
                return;
            }

            try {
                int id = Integer.parseInt(strId);
                int jumlah = Integer.parseInt(strJumlah);

                if (jumlah <= 0) {
                    tampilkanAlert(AlertType.WARNING, "Peringatan",
                            "Jumlah pesanan harus lebih dari 0!");
                    return;
                }

                Menu menuDipilih = null;

                for (Menu menu : daftarMenu) {
                    if (menu.getId() == id) {
                        menuDipilih = menu;
                        break;
                    }
                }

                if (menuDipilih == null) {
                    tampilkanAlert(AlertType.WARNING, "Peringatan",
                            "ID menu tidak ditemukan!");
                    return;
                }

                Transaksi transaksi = new Transaksi(
                        nama, menuDipilih, jumlah);

                daftarTransaksi.add(transaksi);

                String pesan = "Pesanan Berhasil Dicatat!\n\n"
                        + "Nama Pelanggan: " + transaksi.getNamaPelanggan() + "\n"
                        + "Nama Menu: " + transaksi.getMenu().getNama() + "\n"
                        + "Jenis: " + transaksi.getMenu().getJenis() + "\n"
                        + "Jumlah Pesanan: " + transaksi.getJumlah();

                tampilkanAlert(AlertType.INFORMATION,
                        "Pesanan Berhasil", pesan);

                txtNama.clear();
                txtIdMenu.clear();
                txtJumlah.clear();
                txtNama.requestFocus();

            } catch (NumberFormatException ex) {
                tampilkanAlert(AlertType.ERROR, "Kesalahan Format",
                        "ID menu dan jumlah harus berupa angka!");
            }
        });

        Scene scene = new Scene(layout, 500, 550);

        primaryStage.setTitle("WarungUah");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    private void tampilkanAlert(AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
