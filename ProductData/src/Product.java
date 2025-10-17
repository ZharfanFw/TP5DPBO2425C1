public class Product {
    private String id;
    private String nama;
    private double harga;
    private String os;
    private String kategori;

    public Product(String id, String nama, double harga, String os, String kategori) {
        this.id = id;
        this.nama = nama;
        this.harga = harga;
        this.os = os;
        this.kategori = kategori;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public void setOs(String os) {
        this.os = os;
    }

    public String getId() {
        return this.id;
    }

    public String getNama() {
        return this.nama;
    }

    public double getHarga() {
        return this.harga;
    }

    public String getKategori() {
        return this.kategori;
    }

    public String getOs() {
        return this.os;
    }
}
