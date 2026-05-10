package com.example.registrasi.nim0420230008.controller;

import com.example.registrasi.nim0420230008.model.CalonMahasiswa;
import com.example.registrasi.nim0420230008.service.CalonMahasiswaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class RegistrasiController {

    @Autowired
    private CalonMahasiswaService service;

    @GetMapping("/")
    public String tampilkanForm(Model model) {
        model.addAttribute("calonMahasiswa", new CalonMahasiswa());
        return "pendaftaran"; 
    }

    @PostMapping("/daftar")
    public String prosesDaftar(@Valid @ModelAttribute("calonMahasiswa") CalonMahasiswa calon, 
                               BindingResult result, Model model) {
        
        if (!service.cekUmurValid(calon.getTanggalLahir())) {
            result.rejectValue("tanggalLahir", "error.tanggalLahir", "Calon mahasiswa harus minimal berumur 18 tahun");
        }

        if (result.hasErrors()) {
            return "pendaftaran";
        }

        service.simpanData(calon); 
        return "redirect:/sukses"; 
    }

    @GetMapping("/sukses")
    public String notifSukses() {
        return "sukses"; 
    }
}