
package com.mycompany.warunguah.view;

import com.mycompany.warunguah.controller.MenuController;
import com.mycompany.warunguah.controller.TransaksiController;
import com.mycompany.warunguah.model.Menu;
import com.mycompany.warunguah.model.Transaksi;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class WarungUahGUI extends Application {

    private MenuController menuController;
    private TransaksiController transaksiController;

    private ComboBox<String> cbMenu;
    private TextField txtNama, txtJumlah;
    private TextArea areaPesanan;
    private Label lblTotal;

    private ComboBox<String> cbKelolaMenu, cbJenisMenu;
    private TextField txtNamaMenu, txtHargaMenu;
    private TextArea areaDaftarMenu, areaRiwayat;

    private StackPane areaKonten;

    private Button navPesanan;
    private Button navMenu;
    private Button navRiwayat;

    private final String COKELAT = "#493326";
    private final String COKELAT_MUDA = "#80634F";
    private final String CREAM = "#F5F1EB";
    private final String PUTIH = "#FFFFFF";
    private final String GARIS = "#E9E1D8";

    @Override
    public void start(Stage primaryStage) {

        menuController = new MenuController();
        transaksiController = new TransaksiController();

        areaKonten = new StackPane();
        areaKonten.setStyle("-fx-background-color: " + CREAM + ";");

        navPesanan = tombolNavigasi("Catat Pesanan");
        navMenu = tombolNavigasi("Kelola Menu");
        navRiwayat = tombolNavigasi("Riwayat Transaksi");

        VBox sidebar = buatSidebar();

        VBox halamanPesanan = buatHalamanPesanan();
        VBox halamanMenu = buatHalamanMenu();
        VBox halamanRiwayat = buatHalamanRiwayat();

        navPesanan.setOnAction(e ->
                tampilkanHalaman(halamanPesanan, navPesanan));

        navMenu.setOnAction(e ->
                tampilkanHalaman(halamanMenu, navMenu));

        navRiwayat.setOnAction(e ->
                tampilkanHalaman(halamanRiwayat, navRiwayat));

        BorderPane root = new BorderPane();
        root.setLeft(sidebar);
        root.setCenter(areaKonten);
        root.setStyle("-fx-background-color: " + CREAM + ";");

        perbaruiPilihanMenu();
        perbaruiDaftarMenu();
        perbaruiRiwayat();

        tampilkanHalaman(halamanPesanan, navPesanan);

        Scene scene = new Scene(root, 1050, 720);

        primaryStage.setTitle("WarungUah - Sistem Pencatatan Pesanan");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(900);
        primaryStage.setMinHeight(650);
        primaryStage.show();
    }

    // ================= SIDEBAR =================

    private VBox buatSidebar() {

        Label namaWarung = new Label("WarungUah");
        namaWarung.setFont(Font.font("Arial", 23));
        namaWarung.setStyle(
                "-fx-font-weight: bold;" +
                "-fx-text-fill: white;"
        );

        Label keterangan = new Label("ORDER MANAGEMENT");
        keterangan.setStyle(
                "-fx-text-fill: #CBB8A8;" +
                "-fx-font-size: 10px;" +
                "-fx-font-weight: bold;"
        );

        Region jarak = new Region();
        VBox.setVgrow(jarak, Priority.ALWAYS);

        Label menuLabel = new Label("MENU UTAMA");
        menuLabel.setStyle(
                "-fx-text-fill: #BBA796;" +
                "-fx-font-size: 10px;" +
                "-fx-font-weight: bold;"
        );

        Label footer = new Label("Sistem Pencatatan\nPesanan Warung");
        footer.setStyle(
                "-fx-text-fill: #CBB8A8;" +
                "-fx-font-size: 11px;"
        );

        VBox sidebar = new VBox(
                12,
                namaWarung,
                keterangan,
                new Separator(),
                menuLabel,
                navPesanan,
                navMenu,
                navRiwayat,
                jarak,
                new Separator(),
                footer
        );

        sidebar.setPadding(new Insets(30, 18, 25, 18));
        sidebar.setPrefWidth(225);
        sidebar.setMinWidth(225);
        sidebar.setStyle(
                "-fx-background-color: " + COKELAT + ";"
        );

        return sidebar;
    }

    private Button tombolNavigasi(String teks) {

        Button button = new Button(teks);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setPadding(new Insets(13, 14, 13, 14));

        button.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-text-fill: #E9DED5;" +
                "-fx-font-size: 13px;" +
                "-fx-background-radius: 7;" +
                "-fx-cursor: hand;"
        );

        return button;
    }

    private void tampilkanHalaman(Node halaman, Button tombolAktif) {

        areaKonten.getChildren().setAll(halaman);

        Button[] semuaTombol = {
            navPesanan, navMenu, navRiwayat
        };

        for (Button button : semuaTombol) {
            button.setStyle(
                    "-fx-background-color: transparent;" +
                    "-fx-text-fill: #E9DED5;" +
                    "-fx-font-size: 13px;" +
                    "-fx-background-radius: 7;" +
                    "-fx-cursor: hand;"
            );
        }

        tombolAktif.setStyle(
                "-fx-background-color: #80634F;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 7;" +
                "-fx-cursor: hand;"
        );
    }

    // ================= HALAMAN PESANAN =================

    private VBox buatHalamanPesanan() {

        txtNama = buatTextField("Masukkan nama pelanggan");

        cbMenu = new ComboBox<>();
        cbMenu.setPromptText("Pilih menu");
        cbMenu.setMaxWidth(Double.MAX_VALUE);
        aturComboBox(cbMenu);

        txtJumlah = buatTextField("Masukkan jumlah");

        Button btnTambah = tombolUtama("Tambah ke Pesanan");
        Button btnSimpan = tombolUtama("Simpan Pesanan");
        Button btnBatal = tombolSekunder("Batalkan");

        areaPesanan = new TextArea();
        areaPesanan.setEditable(false);
        areaPesanan.setPrefHeight(220);
        areaPesanan.setPromptText(
                "Belum ada menu yang ditambahkan ke pesanan."
        );
        aturTextArea(areaPesanan);

        lblTotal = new Label("Total Pesanan    Rp0");
        lblTotal.setFont(Font.font("Arial", 18));
        lblTotal.setStyle(
                "-fx-font-weight: bold;" +
                "-fx-text-fill: " + COKELAT + ";"
        );

        GridPane form = buatForm();

        form.add(labelForm("Nama Pelanggan"), 0, 0);
        form.add(txtNama, 1, 0);

        form.add(labelForm("Pilih Menu"), 0, 1);
        form.add(cbMenu, 1, 1);

        form.add(labelForm("Jumlah"), 0, 2);
        form.add(txtJumlah, 1, 2);

        btnTambah.setOnAction(e -> tambahPesanan());
        btnSimpan.setOnAction(e -> simpanPesanan());
        btnBatal.setOnAction(e -> batalkanPesanan());

        HBox tombol = new HBox(10, btnTambah, btnSimpan, btnBatal);
        tombol.setAlignment(Pos.CENTER_LEFT);

        VBox panelInput = panel(
                judulBagian("Informasi Pesanan"),
                form,
                tombol
        );

        VBox panelDaftar = panel(
                judulBagian("Daftar Pesanan"),
                areaPesanan,
                new Separator(),
                lblTotal
        );

        VBox halaman = new VBox(
                20,
                judulHalaman(
                        "Catat Pesanan",
                        "Masukkan pesanan pelanggan yang datang ke warung."
                ),
                panelInput,
                panelDaftar
        );

        return bungkusHalaman(halaman);
    }

    private void tambahPesanan() {

        String nama = txtNama.getText().trim();
        String pilihan = cbMenu.getValue();
        String jumlahTeks = txtJumlah.getText().trim();

        if (nama.isEmpty() || pilihan == null || jumlahTeks.isEmpty()) {
            tampilkanAlert(Alert.AlertType.WARNING, "Peringatan",
                    "Semua kolom harus diisi!");
            return;
        }

        try {
            int jumlah = Integer.parseInt(jumlahTeks);

            if (jumlah <= 0) {
                tampilkanAlert(Alert.AlertType.WARNING, "Peringatan",
                        "Jumlah harus lebih dari 0!");
                return;
            }

            Menu menu = cariMenu(pilihan);

            if (menu == null) {
                tampilkanAlert(Alert.AlertType.ERROR, "Kesalahan",
                        "Menu tidak ditemukan!");
                return;
            }

            Transaksi aktif = transaksiController.getTransaksiAktif();

            if (aktif == null) {
                transaksiController.mulaiTransaksi(nama);
            } else if (!aktif.getNamaPelanggan().equalsIgnoreCase(nama)) {
                tampilkanAlert(Alert.AlertType.WARNING, "Peringatan",
                        "Selesaikan atau batalkan pesanan sebelumnya!");
                return;
            }

            transaksiController.tambahPesanan(menu, jumlah);
            perbaruiTampilanPesanan();
            txtJumlah.clear();

        } catch (NumberFormatException ex) {
            tampilkanAlert(Alert.AlertType.ERROR, "Kesalahan",
                    "Jumlah harus berupa angka!");
        }
    }

    private void perbaruiTampilanPesanan() {

        Transaksi transaksi = transaksiController.getTransaksiAktif();

        if (transaksi == null) return;

        StringBuilder hasil = new StringBuilder();

        hasil.append("ID Transaksi: ")
                .append(transaksi.getIdTransaksi()).append("\n");

        hasil.append("Pelanggan: ")
                .append(transaksi.getNamaPelanggan()).append("\n\n");

        for (int i = 0; i < transaksi.getDaftarMenu().size(); i++) {

            Menu menu = transaksi.getDaftarMenu().get(i);

            hasil.append(menu.getNama())
                    .append(" x ")
                    .append(transaksi.getDaftarJumlah().get(i))
                    .append(" = Rp")
                    .append(transaksi.hitungSubtotal(i))
                    .append("\n");
        }

        areaPesanan.setText(hasil.toString());
        lblTotal.setText("Total Pesanan    Rp" + transaksi.hitungTotal());
    }

    private void simpanPesanan() {

        if (transaksiController.simpanTransaksi()) {

            tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil",
                    "Pesanan berhasil disimpan!");

            txtNama.clear();
            txtJumlah.clear();
            areaPesanan.clear();
            lblTotal.setText("Total Pesanan    Rp0");

            perbaruiRiwayat();

        } else {
            tampilkanAlert(Alert.AlertType.WARNING, "Peringatan",
                    "Belum ada pesanan yang dapat disimpan!");
        }
    }

    private void batalkanPesanan() {

        transaksiController.batalkanTransaksi();

        txtNama.clear();
        txtJumlah.clear();
        areaPesanan.clear();
        lblTotal.setText("Total Pesanan    Rp0");

        tampilkanAlert(Alert.AlertType.INFORMATION, "Informasi",
                "Pesanan dibatalkan.");
    }

    // ================= HALAMAN KELOLA MENU =================

    private VBox buatHalamanMenu() {

        cbKelolaMenu = new ComboBox<>();
        cbKelolaMenu.setPromptText("Pilih menu yang akan dikelola");
        cbKelolaMenu.setMaxWidth(Double.MAX_VALUE);
        aturComboBox(cbKelolaMenu);

        txtNamaMenu = buatTextField("Nama menu");
        
        cbJenisMenu = new ComboBox<>();
        cbJenisMenu.getItems().addAll("Makanan", "Minuman");
        cbJenisMenu.setPromptText("Pilih jenis menu");
        cbJenisMenu.setMaxWidth(Double.MAX_VALUE);
        aturComboBox(cbJenisMenu);

        txtHargaMenu = buatTextField("Harga dalam angka");

        areaDaftarMenu = new TextArea();
        areaDaftarMenu.setEditable(false);
        areaDaftarMenu.setPrefHeight(230);
        areaDaftarMenu.setPromptText("Daftar menu masih kosong.");
        aturTextArea(areaDaftarMenu);

        GridPane form = buatForm();

        form.add(labelForm("Pilih Menu"), 0, 0);
        form.add(cbKelolaMenu, 1, 0);

        form.add(labelForm("Nama Menu"), 0, 1);
        form.add(txtNamaMenu, 1, 1);

        form.add(labelForm("Jenis Menu"), 0, 2);
        form.add(cbJenisMenu, 1, 2);

        form.add(labelForm("Harga"), 0, 3);
        form.add(txtHargaMenu, 1, 3);

        Button btnTambah = tombolUtama("Tambah Menu");
        Button btnEdit = tombolSekunder("Perbarui Menu");
        Button btnHapus = tombolHapus("Hapus Menu");

        cbKelolaMenu.setOnAction(e -> isiFormMenu());
        btnTambah.setOnAction(e -> tambahMenu());
        btnEdit.setOnAction(e -> editMenu());
        btnHapus.setOnAction(e -> hapusMenu());

        HBox tombol = new HBox(10, btnTambah, btnEdit, btnHapus);

        VBox panelForm = panel(
                judulBagian("Data Menu"),
                form,
                tombol
        );

        VBox panelDaftar = panel(
                judulBagian("Daftar Menu Tersedia"),
                areaDaftarMenu
        );

        VBox halaman = new VBox(
                20,
                judulHalaman(
                        "Kelola Menu",
                        "Tambahkan, perbarui, dan hapus menu warung."
                ),
                panelForm,
                panelDaftar
        );

        return bungkusHalaman(halaman);
    }

    private void tambahMenu() {

        String nama = txtNamaMenu.getText().trim();
        String jenis = cbJenisMenu.getValue();
        String hargaTeks = txtHargaMenu.getText().trim();

        if (nama.isEmpty() || jenis == null || hargaTeks.isEmpty()) {
            tampilkanAlert(Alert.AlertType.WARNING, "Peringatan",
                    "Semua kolom harus diisi!");
            return;
        }

        try {
            int harga = Integer.parseInt(hargaTeks);

            if (harga < 0) {
                tampilkanAlert(Alert.AlertType.WARNING, "Peringatan",
                        "Harga tidak boleh negatif!");
                return;
            }

            if (menuController.tambahMenu(nama, jenis, harga)) {
                tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil",
                        "Menu berhasil ditambahkan!");

                bersihkanFormMenu();
                perbaruiPilihanMenu();
                perbaruiDaftarMenu();
            }

        } catch (NumberFormatException ex) {
            tampilkanAlert(Alert.AlertType.ERROR, "Kesalahan",
                    "Harga harus berupa angka!");
        }
    }

    private void editMenu() {

        String pilihan = cbKelolaMenu.getValue();
        String nama = txtNamaMenu.getText().trim();
        String hargaTeks = txtHargaMenu.getText().trim();

        if (pilihan == null || nama.isEmpty() || hargaTeks.isEmpty()) {
            tampilkanAlert(Alert.AlertType.WARNING, "Peringatan",
                    "Lengkapi data menu terlebih dahulu!");
            return;
        }

        try {
            int id = ambilId(pilihan);
            int harga = Integer.parseInt(hargaTeks);

            if (harga < 0) {
                tampilkanAlert(Alert.AlertType.WARNING, "Peringatan",
                        "Harga tidak boleh negatif!");
                return;
            }

            if (menuController.editMenu(id, nama, harga)) {
                tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil",
                        "Menu berhasil diperbarui!");

                bersihkanFormMenu();
                perbaruiPilihanMenu();
                perbaruiDaftarMenu();
            }

        } catch (NumberFormatException ex) {
            tampilkanAlert(Alert.AlertType.ERROR, "Kesalahan",
                    "Harga harus berupa angka!");
        }
    }

    private void hapusMenu() {

        String pilihan = cbKelolaMenu.getValue();

        if (pilihan == null) {
            tampilkanAlert(Alert.AlertType.WARNING, "Peringatan",
                    "Pilih menu yang ingin dihapus!");
            return;
        }

        Alert konfirmasi = new Alert(Alert.AlertType.CONFIRMATION);
        konfirmasi.setTitle("Konfirmasi");
        konfirmasi.setHeaderText(null);
        konfirmasi.setContentText("Yakin ingin menghapus menu ini?");

        if (konfirmasi.showAndWait().orElse(ButtonType.CANCEL)
                == ButtonType.OK) {

            if (menuController.hapusMenu(ambilId(pilihan))) {
                tampilkanAlert(Alert.AlertType.INFORMATION, "Berhasil",
                        "Menu berhasil dihapus!");

                bersihkanFormMenu();
                perbaruiPilihanMenu();
                perbaruiDaftarMenu();
            }
        }
    }

    private void isiFormMenu() {

        String pilihan = cbKelolaMenu.getValue();
        if (pilihan == null) return;

        int id = ambilId(pilihan);

        for (Menu menu : menuController.getDaftarMenu()) {
            if (menu.getId() == id) {
                txtNamaMenu.setText(menu.getNama());
                txtHargaMenu.setText(String.valueOf(menu.getHarga()));
                cbJenisMenu.setValue(menu.getJenis());
                break;
            }
        }
    }

    private void bersihkanFormMenu() {
        txtNamaMenu.clear();
        txtHargaMenu.clear();
        cbJenisMenu.setValue(null);
        cbKelolaMenu.setValue(null);
    }

    private void perbaruiPilihanMenu() {

        cbMenu.getItems().clear();
        cbKelolaMenu.getItems().clear();

        for (Menu menu : menuController.getDaftarMenu()) {

            String pilihan = menu.getId() + " - "
                    + menu.getNama() + " (Rp"
                    + menu.getHarga() + ")";

            cbMenu.getItems().add(pilihan);
            cbKelolaMenu.getItems().add(pilihan);
        }
    }

    private void perbaruiDaftarMenu() {

        StringBuilder hasil = new StringBuilder();

        for (Menu menu : menuController.getDaftarMenu()) {
            hasil.append(menu.getId()).append(". ")
                    .append(menu.getNama()).append(" | ")
                    .append(menu.getJenis()).append(" | Rp")
                    .append(menu.getHarga()).append("\n");
        }

        if (hasil.length() == 0) {
            hasil.append("Belum ada menu yang tersedia.");
        }

        areaDaftarMenu.setText(hasil.toString());
    }

    // ================= HALAMAN RIWAYAT =================

    private VBox buatHalamanRiwayat() {

        areaRiwayat = new TextArea();
        areaRiwayat.setEditable(false);
        areaRiwayat.setPrefHeight(480);
        areaRiwayat.setPromptText("Riwayat transaksi akan muncul di sini.");
        aturTextArea(areaRiwayat);

        VBox panelRiwayat = panel(
                judulBagian("Daftar Transaksi"),
                areaRiwayat
        );

        VBox halaman = new VBox(
                20,
                judulHalaman(
                        "Riwayat Transaksi",
                        "Lihat kembali pesanan yang sudah disimpan."
                ),
                panelRiwayat
        );

        return bungkusHalaman(halaman);
    }

    private void perbaruiRiwayat() {

        StringBuilder hasil = new StringBuilder();

        for (Transaksi transaksi : transaksiController.getDaftarTransaksi()) {

            hasil.append("ID: ")
                    .append(transaksi.getIdTransaksi()).append("\n");

            hasil.append("Tanggal: ")
                    .append(transaksi.getTanggal()).append("\n");

            hasil.append("Pelanggan: ")
                    .append(transaksi.getNamaPelanggan()).append("\n");

            for (int i = 0; i < transaksi.getDaftarMenu().size(); i++) {

                Menu menu = transaksi.getDaftarMenu().get(i);

                hasil.append("- ")
                        .append(menu.getNama())
                        .append(" x ")
                        .append(transaksi.getDaftarJumlah().get(i))
                        .append(" = Rp")
                        .append(transaksi.hitungSubtotal(i))
                        .append("\n");
            }

            hasil.append("TOTAL: Rp")
                    .append(transaksi.hitungTotal())
                    .append("\n");

            hasil.append("----------------------------------------\n\n");
        }

        if (hasil.length() == 0) {
            hasil.append("Belum ada riwayat transaksi.");
        }

        areaRiwayat.setText(hasil.toString());
    }

    // ================= KOMPONEN DESAIN =================

    private VBox bungkusHalaman(VBox halaman) {

        halaman.setPadding(new Insets(30));
        halaman.setFillWidth(true);

        ScrollPane scroll = new ScrollPane(halaman);
        scroll.setFitToWidth(true);
        scroll.setStyle(
                "-fx-background: " + CREAM + ";" +
                "-fx-background-color: " + CREAM + ";" +
                "-fx-border-color: transparent;"
        );

        VBox.setVgrow(scroll, Priority.ALWAYS);

        VBox pembungkus = new VBox(scroll);
        pembungkus.setStyle("-fx-background-color: " + CREAM + ";");

        return pembungkus;
    }

    private VBox judulHalaman(String judul, String deskripsi) {

        Label labelJudul = new Label(judul);
        labelJudul.setFont(Font.font("Arial", 25));
        labelJudul.setStyle(
                "-fx-font-weight: bold;" +
                "-fx-text-fill: " + COKELAT + ";"
        );

        Label labelDeskripsi = new Label(deskripsi);
        labelDeskripsi.setStyle(
                "-fx-font-size: 12px;" +
                "-fx-text-fill: " + COKELAT_MUDA + ";"
        );

        return new VBox(7, labelJudul, labelDeskripsi);
    }

    private VBox panel(Node... komponen) {

        VBox panel = new VBox(16, komponen);
        panel.setPadding(new Insets(22));
        panel.setStyle(
                "-fx-background-color: " + PUTIH + ";" +
                "-fx-background-radius: 10;" +
                "-fx-border-color: " + GARIS + ";" +
                "-fx-border-radius: 10;"
        );

        return panel;
    }

    private Label judulBagian(String teks) {

        Label label = new Label(teks);
        label.setFont(Font.font("Arial", 15));
        label.setStyle(
                "-fx-font-weight: bold;" +
                "-fx-text-fill: " + COKELAT + ";"
        );

        return label;
    }

    private Label labelForm(String teks) {

        Label label = new Label(teks);
        label.setStyle(
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: " + COKELAT_MUDA + ";"
        );

        return label;
    }

    private GridPane buatForm() {

        GridPane form = new GridPane();
        form.setHgap(20);
        form.setVgap(15);

        ColumnConstraints kolomLabel = new ColumnConstraints();
        kolomLabel.setMinWidth(125);

        ColumnConstraints kolomInput = new ColumnConstraints();
        kolomInput.setHgrow(Priority.ALWAYS);

        form.getColumnConstraints().addAll(
                kolomLabel,
                kolomInput
        );

        return form;
    }

    private TextField buatTextField(String prompt) {

        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setPrefHeight(38);
        field.setStyle(
                "-fx-background-color: #FAF9F7;" +
                "-fx-border-color: " + GARIS + ";" +
                "-fx-border-radius: 6;" +
                "-fx-background-radius: 6;" +
                "-fx-padding: 8 11;" +
                "-fx-font-size: 12px;"
        );

        return field;
    }

    private void aturComboBox(ComboBox<String> combo) {

        combo.setPrefHeight(38);
        combo.setStyle(
                "-fx-background-color: #FAF9F7;" +
                "-fx-border-color: " + GARIS + ";" +
                "-fx-border-radius: 6;" +
                "-fx-background-radius: 6;" +
                "-fx-font-size: 12px;"
        );
    }

    private void aturTextArea(TextArea area) {

        area.setStyle(
                "-fx-control-inner-background: #FAF9F7;" +
                "-fx-background-color: #FAF9F7;" +
                "-fx-border-color: " + GARIS + ";" +
                "-fx-border-radius: 6;" +
                "-fx-background-radius: 6;" +
                "-fx-font-size: 12px;"
        );
    }

    private Button tombolUtama(String teks) {

        Button button = new Button(teks);
        button.setPrefHeight(38);
        button.setPadding(new Insets(9, 17, 9, 17));
        button.setStyle(
                "-fx-background-color: " + COKELAT + ";" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 12px;" +
                "-fx-background-radius: 6;" +
                "-fx-cursor: hand;"
        );

        return button;
    }

    private Button tombolSekunder(String teks) {

        Button button = new Button(teks);
        button.setPrefHeight(38);
        button.setPadding(new Insets(9, 17, 9, 17));
        button.setStyle(
                "-fx-background-color: #F0EAE3;" +
                "-fx-text-fill: " + COKELAT + ";" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 12px;" +
                "-fx-background-radius: 6;" +
                "-fx-cursor: hand;"
        );

        return button;
    }

    private Button tombolHapus(String teks) {

        Button button = new Button(teks);
        button.setPrefHeight(38);
        button.setPadding(new Insets(9, 17, 9, 17));
        button.setStyle(
                "-fx-background-color: #F8E9E5;" +
                "-fx-text-fill: #A34F3D;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 12px;" +
                "-fx-background-radius: 6;" +
                "-fx-cursor: hand;"
        );

        return button;
    }

    // ================= UTILITAS =================

    private Menu cariMenu(String pilihan) {

        int id = ambilId(pilihan);

        for (Menu menu : menuController.getDaftarMenu()) {
            if (menu.getId() == id) return menu;
        }

        return null;
    }

    private int ambilId(String pilihan) {
        return Integer.parseInt(pilihan.split(" - ")[0]);
    }

    private void tampilkanAlert(
            Alert.AlertType tipe, String judul, String pesan) {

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
