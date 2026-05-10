package com.example.registrasi.nim0420230008.repository;

import com.example.registrasi.nim0420230008.model.CalonMahasiswa;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CalonMahasiswaRepository extends JpaRepository<CalonMahasiswa, Long> {
    List<CalonMahasiswa> findByNamaLengkapContainingOrNimContaining(String nama, String nim);
}