package user;


// Kelas User (Superclass)
class User {
    private String nama;
    private String email;
    private String alamat;
    private String noHP;

    public User() {}

    public User(String nama, String email, String alamat, String noHP) {
        setNama(nama);
        setEmail(email);
        setAlamat(alamat);
        setNoHP(noHP);
    }

    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("Email: " + email);
        System.out.println("Alamat: " + alamat);
        System.out.println("No HP: " + noHP);
    }

    public String getNama() { return nama; }
    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            System.out.println("Error: Nama tidak boleh kosong!");
            return;
        }
        if (!nama.matches("[a-zA-Z ]+")) {
            System.out.println("Error: Nama hanya boleh huruf!");
            return;
        }
        this.nama = nama;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            System.out.println("Error: Email tidak boleh kosong!");
            return;
        }
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            System.out.println("Error: Format email tidak valid!");
            return;
        }
        this.email = email;
    }

    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) {
        if (alamat == null || alamat.trim().isEmpty()) {
            System.out.println("Error: Alamat tidak boleh kosong!");
            return;
        }
        if (alamat.length() < 5) {
            System.out.println("Error: Alamat terlalu pendek!");
            return;
        }
        this.alamat = alamat;
    }

    public String getNoHP() { return noHP; }
    public void setNoHP(String noHP) {
        if (noHP == null || noHP.trim().isEmpty()) {
            System.out.println("Error: No HP tidak boleh kosong!");
            return;
        }
        if (!noHP.matches("[0-9]+")) {
            System.out.println("Error: No HP hanya boleh angka!");
            return;
        }
        if (noHP.length() < 10) {
            System.out.println("Error: No HP minimal 10 digit!");
            return;
        }
        this.noHP = noHP;
    }
}

// Kelas Mahasiswa (Turunan dari User)
class Mahasiswa extends User {
    private String nim;
    private String jurusan;
    private double ipk;

    public Mahasiswa() {
        super();
    }

    public Mahasiswa(String nama, String email, String alamat, String noHP,
                     String nim, String jurusan, double ipk) {
        super(nama, email, alamat, noHP);
        setNim(nim);
        setJurusan(jurusan);
        setIpk(ipk);
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("=== DATA MAHASISWA ===");
        super.tampilkanInfo();
        System.out.println("NIM: " + nim);
        System.out.println("Jurusan: " + jurusan);
        System.out.println("IPK: " + ipk);
    }

    public String getNim() { return nim; }
    public void setNim(String nim) {
        if (nim == null || nim.trim().isEmpty()) {
            System.out.println("Error: NIM tidak boleh kosong!");
            return;
        }
        if (!nim.matches("^M[0-9]{4,}$")) {
            System.out.println("Error: NIM harus diawali 'M' dan minimal 4 angka!");
            return;
        }
        this.nim = nim;
    }

    public String getJurusan() { return jurusan; }
    public void setJurusan(String jurusan) {
        if (jurusan == null || jurusan.trim().isEmpty()) {
            System.out.println("Error: Jurusan tidak boleh kosong!");
            return;
        }
        this.jurusan = jurusan;
    }

    public double getIpk() { return ipk; }
    public void setIpk(double ipk) {
        if (ipk < 0.00 || ipk > 4.00) {
            System.out.println("Error: IPK harus 0.00 - 4.00!");
            return;
        }
        this.ipk = ipk;
    }

    public void ambilMataKuliah(MataKuliah mk) {
        System.out.println("Mahasiswa " + getNama() + " mengambil mata kuliah: " + mk.getNamaMatkul());
    }
}

// Kelas Dosen
class Dosen extends User {
    private String nidn;
    private String mataKuliahAjar;

    public Dosen() {
        super();
    }

    public Dosen(String nama, String email, String alamat, String noHP,
                 String nidn, String mataKuliahAjar) {
        super(nama, email, alamat, noHP);
        setNidn(nidn);
        setMataKuliahAjar(mataKuliahAjar);
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("=== DATA DOSEN ===");
        super.tampilkanInfo();
        System.out.println("NIDN: " + nidn);
        System.out.println("Mata Kuliah Ajar: " + mataKuliahAjar);
    }

    public String getNidn() { return nidn; }
    public void setNidn(String nidn) {
        if (nidn == null || nidn.trim().isEmpty()) {
            System.out.println("Error: NIDN tidak boleh kosong!");
            return;
        }
        if (!nidn.matches("^D[0-9]{4,}$")) {
            System.out.println("Error: NIDN harus diawali 'D' dan minimal 4 angka!");
            return;
        }
        this.nidn = nidn;
    }

    public String getMataKuliahAjar() { return mataKuliahAjar; }
    public void setMataKuliahAjar(String mataKuliahAjar) {
        if (mataKuliahAjar == null || mataKuliahAjar.trim().isEmpty()) {
            System.out.println("Error: Mata kuliah ajar tidak boleh kosong!");
            return;
        }
        this.mataKuliahAjar = mataKuliahAjar;
    }

    public void mengajar() {
        System.out.println("Dosen " + getNama() + " sedang mengajar mata kuliah: " + mataKuliahAjar);
    }
}

// Kelas MataKuliah
class MataKuliah {
    private String kode;
    private String namaMatkul;
    private int sks;

    public MataKuliah() {}

    public MataKuliah(String kode, String namaMatkul, int sks) {
        setKode(kode);
        setNamaMatkul(namaMatkul);
        setSks(sks);
    }

    public String getKode() { return kode; }
    public void setKode(String kode) {
        if (kode == null || kode.trim().isEmpty()) {
            System.out.println("Error: Kode matkul tidak boleh kosong!");
            return;
        }
        if (!kode.matches("^MK[0-9]{3,}$")) {
            System.out.println("Error: Kode harus format MKXXX (contoh: MK101)!");
            return;
        }
        this.kode = kode;
    }

    public String getNamaMatkul() { return namaMatkul; }
    public void setNamaMatkul(String namaMatkul) {
        if (namaMatkul == null || namaMatkul.trim().isEmpty()) {
            System.out.println("Error: Nama matkul tidak boleh kosong!");
            return;
        }
        this.namaMatkul = namaMatkul;
    }

    public int getSks() { return sks; }
    public void setSks(int sks) {
        if (sks < 1 || sks > 4) {
            System.out.println("Error: SKS harus antara 1 - 4!");
            return;
        }
        this.sks = sks;
    }

    public void tampilkanInfo() {
        System.out.println("=== DATA MATA KULIAH ===");
        System.out.println("Kode: " + kode);
        System.out.println("Nama Matakuliah: " + namaMatkul);
        System.out.println("SKS: " + sks);
    }
}
