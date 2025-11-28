/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package user;

/**
 *
 * @author HAFIZUL HADI
 */
public class Main {
    public static void main(String[] args) {

       
        MataKuliah mk = new MataKuliah();

        mk.setKode("MK101");
        mk.setNamaMatkul("Pemrograman Java");
        mk.setSks(3);

        System.out.println("=== DATA MATA KULIAH ===");
        mk.tampilkanInfo();
        System.out.println();


        
        Mahasiswa mhs = new Mahasiswa();

        mhs.setNama("hafiz");
        mhs.setEmail("hafiz@gmail.com");
        mhs.setAlamat("Pulau Sangkar");
        mhs.setNoHP("081234567890");

        mhs.setNim("M12345");
        mhs.setJurusan("Teknik Informatika");
        mhs.setIpk(3.85);

        System.out.println("=== DATA MAHASISWA ===");
        mhs.tampilkanInfo();
        System.out.println();

        // Mahasiswa mengambil mata kuliah
        System.out.println("=== AKTIVITAS ===");
        mhs.ambilMataKuliah(mk);
        System.out.println();


        
        Dosen dosen = new Dosen();

        dosen.setNama("Pak Budi");
        dosen.setEmail("budi@kampus.ac.id");
        dosen.setAlamat("Jambi");
        dosen.setNoHP("089876543210");

        dosen.setNidn("D67890");
        dosen.setMataKuliahAjar("Pemrograman Java");

        System.out.println("=== DATA DOSEN ===");
        dosen.tampilkanInfo();
        System.out.println();

        // Aktivitas dosen
        dosen.mengajar();
    }
}
