package com.example.registrasi.nim0420230008.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
public class CalonMahasiswa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(min = 4, message = "inputan nama tidak valid, kurang dari empat karakter") 
    private String namaLengkap;

    @Pattern(regexp = "^[0-9]{10}$", message = "Panjang NIM tidak valid") 
    @Column(unique = true)
    private String nim;

    @Email(message = "Format email tidak valid")
    @Column(unique = true) 
    private String email;

    @Pattern(regexp = "^(08|62)[0-9]{8,11}$", message = "Nomor Telepon tidak valid") 
    private String noTelepon;

    @NotNull(message = "Tanggal lahir wajib diisi")
    private LocalDate tanggalLahir; 

    private String programStudi;
    private String provinsi;

    @Size(min = 15, message = "Alamat minimal 15 karakter") 
    private String alamat;

    private String status = "Pending"; 

    // Getter dan Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNamaLengkap() { return namaLengkap; }
    public void setNamaLengkap(String namaLengkap) { this.namaLengkap = namaLengkap; }
    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getNoTelepon() { return noTelepon; }
    public void setNoTelepon(String noTelepon) { this.noTelepon = noTelepon; }
    public LocalDate getTanggalLahir() { return tanggalLahir; }
    public void setTanggalLahir(LocalDate tanggalLahir) { this.tanggalLahir = tanggalLahir; }
    public String getProgramStudi() { return programStudi; }
    public void setProgramStudi(String programStudi) { this.programStudi = programStudi; }
    public String getProvinsi() { return provinsi; }
    public void setProvinsi(String provinsi) { this.provinsi = provinsi; }
    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}