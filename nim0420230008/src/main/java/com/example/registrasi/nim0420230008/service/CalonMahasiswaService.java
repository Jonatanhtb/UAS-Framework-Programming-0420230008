package com.example.registrasi.nim0420230008.service;

import com.example.registrasi.nim0420230008.model.CalonMahasiswa;
import com.example.registrasi.nim0420230008.repository.CalonMahasiswaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;

@Service
public class CalonMahasiswaService {

    @Autowired
    private CalonMahasiswaRepository repository;

    public void simpanData(CalonMahasiswa calon) {
        repository.save(calon);
    }

    public boolean cekUmurValid(LocalDate tanggalLahir) {
        if (tanggalLahir == null) return false;
        int umur = Period.between(tanggalLahir, LocalDate.now()).getYears();
        return umur >= 18;
    }

    public List<CalonMahasiswa> cariSemua() {
        return repository.findAll();
    }

    public List<CalonMahasiswa> cariBerdasarkanKeyword(String keyword) {
        return repository.findByNamaLengkapContainingOrNimContaining(keyword, keyword);
    }

    public CalonMahasiswa cariBerdasarkanId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public long hitungTotal() {
        return repository.count();
    }
}