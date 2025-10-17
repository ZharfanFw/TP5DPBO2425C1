import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProductMenu extends JFrame {
    public static void main(String[] args) {
        // buat object window
        ProductMenu menu = new ProductMenu();

        // atur ukuran window
        menu.setSize(700, 600);

        // letakkan window di tengah layar
        menu.setLocationRelativeTo(null);

        // isi window
        menu.setContentPane(menu.mainPanel);

        // ubah warna background
        menu.getContentPane().setBackground(Color.WHITE);

        // tampilkan window
        menu.setVisible(true);

        // agar program ikut berhenti saat window diclose
        menu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }

    // index baris yang diklik
    private int selectedIndex = -1;

    // list untuk menampung semua produk
    private ArrayList<Product> listProduct;
    private Database database;

    private JPanel mainPanel;
    private JTextField idField;
    private JTextField namaField;
    private JTextField hargaField;
    private JTable productTable;
    private JButton addUpdateButton;
    private JButton cancelButton;
    private JComboBox<String> kategoriComboBox;
    private JButton deleteButton;
    private JLabel titleLabel;
    private JLabel idLabel;
    private JLabel namaLabel;
    private JLabel hargaLabel;
    private JLabel kategoriLabel;
    private JLabel osLabel;
    private JTextField osField;

    // constructor
    public ProductMenu() {
        // inisialisasi listProduct
        listProduct = new ArrayList<>();

        // buat objek database
        database = new Database();

        // isi listProduct
        populateList();

        // isi tabel produk
        productTable.setModel(setTable());

        // ubah styling title
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 20f));

        // atur isi combo box
        String[] kategoriData = { "Laptop", "Handphone", "Desktop" };
        kategoriComboBox.setModel(new DefaultComboBoxModel<>(kategoriData));

        // sembunyikan button delete
        deleteButton.setVisible(false);

        // saat tombol add/update ditekan
        addUpdateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (selectedIndex == -1) {
                    insertData();
                } else {
                    updateData();
                }
            }
        });
        // saat tombol delete ditekan
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO: tambahkan konfirmasi sebelum menghapus data
                int confirm = JOptionPane.showConfirmDialog(
                        null,
                        "Apakah kamu yakin ingin menghapus data ini?",
                        "Konfirmasi Hapus",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    deleteData();
                } else {
                    JOptionPane.showMessageDialog(null, "Penghapusan dibatalkan.");
                }
            }
        });

        // saat tombol cancel ditekan
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });

        // saat salah satu baris tabel ditekan
        productTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                // ubah selectedIndex menjadi baris tabel yang diklik
                selectedIndex = productTable.getSelectedRow();

                // simpan value textfield dan combo box
                String curId =  productTable.getModel().getValueAt(selectedIndex, 1).toString();
                String curNama =  productTable.getModel().getValueAt(selectedIndex, 2).toString();
                String curHarga =  productTable.getModel().getValueAt(selectedIndex, 3).toString();
                String curOs =  productTable.getModel().getValueAt(selectedIndex, 4).toString();
                String curKategori =  productTable.getModel().getValueAt(selectedIndex, 5).toString();

                // ubah isi textfield dan combo box
                idField.setText(curId);
                namaField.setText(curNama);
                hargaField.setText(curHarga);
                osField.setText(curOs);
                kategoriComboBox.setSelectedItem(curKategori);

                // ubah button "Add" menjadi "Update"
                addUpdateButton.setText("Update");

                // tampilkan button delete
                deleteButton.setVisible(true);
            }
        });
    }

    public final DefaultTableModel setTable() {
        // tentukan kolom tabel
        Object[] cols = { "No", "Id Produk", "Nama", "Harga", "OS", "Kategori" };

        // buat objek tabel dengan kolom yang sudah dibuat
        DefaultTableModel tmp = new DefaultTableModel(null, cols);

        try {
            ResultSet resultSet = database.selectQuery("SELECT * FROM product");

            int i = 0;
            while (resultSet.next()) {
                Object[] row = new Object[6];
                row[0] = i + 1;
                row[1] = resultSet.getString("id");
                row[2] = resultSet.getString("nama");
                row[3] = resultSet.getString("harga");
                row[4] = resultSet.getString("os");
                row[5] = resultSet.getString("kategori");
                tmp.addRow(row);
                i++;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return tmp; // return juga harus diganti
    }

    public void insertData() {
        try {
            // ambil value dari textfield dan combobox
            String id = idField.getText();
            String nama = namaField.getText();
            double harga = Double.parseDouble(hargaField.getText());
            String os = osField.getText();
            String kategori = kategoriComboBox.getSelectedItem().toString();

            // VALIDASI: pastikan tidak ada field yang kosong
            if (id.isEmpty() || nama.isEmpty() || os.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Field tidak boleh kosong!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 🔍 CEK DUPLIKAT
            String checkQuery = "SELECT COUNT(*) AS total FROM product WHERE id='" + id + "'";
            ResultSet rs = database.selectQuery(checkQuery);

            if (rs != null && rs.next() && rs.getInt("total") > 0) {
                JOptionPane.showMessageDialog(null, "ID atau Nama sudah ada di database!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // tambahkan data ke dalam database
            String sqlQuery = "INSERT INTO product VALUES ('" + id + "', '" + nama + "', '" + harga + "', '" + os + "', '" + kategori + "')";
            database.insertUpdateDeleteQuery(sqlQuery);

            // update tabel
            productTable.setModel(setTable());

            // bersihkan form
            clearForm();

            // feedback
            System.out.println("Insert berhasil");
            JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Harga harus berupa angka!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan database: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void updateData() {
        try {
            String oldId = productTable.getModel().getValueAt(selectedIndex, 1).toString(); // id lama
            String newId = idField.getText();
            String nama = namaField.getText();
            double harga = Double.parseDouble(hargaField.getText());
            String os = osField.getText();
            String kategori = kategoriComboBox.getSelectedItem().toString();

            if (newId.isEmpty() || nama.isEmpty() || os.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Field tidak boleh kosong!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 🔍 Cek apakah ID baru sudah dipakai produk lain
            String checkQuery = "SELECT COUNT(*) AS total FROM product " +
                    "WHERE id='" + newId + "' AND id <> '" + oldId + "'";
            ResultSet rs = database.selectQuery(checkQuery);

            if (rs != null && rs.next() && rs.getInt("total") > 0) {
                JOptionPane.showMessageDialog(null, "ID baru sudah digunakan oleh produk lain!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Jalankan update
            String sqlQuery = "UPDATE product SET id='" + newId + "', nama='" + nama + "', harga='" + harga +
                    "', os='" + os + "', kategori='" + kategori + "' WHERE id='" + oldId + "'";
            database.insertUpdateDeleteQuery(sqlQuery);

            productTable.setModel(setTable());
            clearForm();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Harga harus berupa angka!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Kesalahan database: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }




    public void deleteData() {
        String id = idField.getText();

        String sqlQuery = "DELETE FROM product WHERE id='" + id + "'";
        database.insertUpdateDeleteQuery(sqlQuery);

        // update tabel
        productTable.setModel(setTable());

        // bersihkan form
        clearForm();

        // feedback
        System.out.println("Delete berhasil");
        JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
    }

    public void clearForm() {
        // kosongkan semua texfield dan combo box
        idField.setText("");
        namaField.setText("");
        hargaField.setText("");
        osField.setText("");
        kategoriComboBox.setSelectedIndex(0);

        // ubah button "Update" menjadi "Add"
        addUpdateButton.setText("Add");

        // sembunyikan button delete
        deleteButton.setVisible(false);

        // ubah selectedIndex menjadi -1 (tidak ada baris yang dipilih)
        selectedIndex = -1;
    }

    // panggil prosedur ini untuk mengisi list produk
    private void populateList() {
        listProduct.add(new Product("P001", "Asus ZenBook 14", 11500000.0, "Windows 11", "Laptop"));
        listProduct.add(new Product("P002", "MacBook Air M2", 18500000.0, "macOS", "Laptop"));
        listProduct.add(new Product("P003", "Lenovo ThinkPad X1", 16000000.0, "Windows 11", "Laptop"));
        listProduct.add(new Product("P004", "HP Pavilion 15", 9500000.0, "Windows 10", "Laptop"));
        listProduct.add(new Product("P005", "Acer Aspire 5", 8700000.0, "Windows 11", "Laptop"));
        listProduct.add(new Product("P006", "Dell OptiPlex 7090", 12500000.0, "Windows 10", "Desktop"));
        listProduct.add(new Product("P007", "iMac 24\"", 23000000.0, "macOS", "Desktop"));
        listProduct.add(new Product("P008", "MSI Pro DP20Z", 10500000.0, "Windows 11", "Desktop"));
        listProduct.add(new Product("P009", "Raspberry Pi 5", 1500000.0, "Linux", "Desktop"));
        listProduct.add(new Product("P010", "Lenovo IdeaCentre AIO", 9700000.0, "Windows 11", "Desktop"));
        listProduct.add(new Product("P011", "Samsung Galaxy S24", 14000000.0, "Android 14", "Handphone"));
        listProduct.add(new Product("P012", "iPhone 15", 22000000.0, "iOS 18", "Handphone"));
        listProduct.add(new Product("P013", "Xiaomi Redmi Note 13", 3500000.0, "Android 14", "Handphone"));
        listProduct.add(new Product("P014", "Oppo Reno 11", 6800000.0, "Android 13", "Handphone"));
        listProduct.add(new Product("P015", "Infinix Zero 30", 4200000.0, "Android 13", "Handphone"));
    }
}