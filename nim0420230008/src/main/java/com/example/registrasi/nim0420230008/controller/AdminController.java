package com.example.registrasi.nim0420230008.controller;

import com.example.registrasi.nim0420230008.model.CalonMahasiswa;
import com.example.registrasi.nim0420230008.service.CalonMahasiswaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private CalonMahasiswaService service;

    @GetMapping("/login")
    public String loginAdmin() {
        return "admin-login"; 
    }

    @PostMapping("/login")
    public String prosesLogin(@RequestParam String username, @RequestParam String password) {
        if ("admin".equals(username) && "admin123".equals(password)) {
            return "redirect:/admin/dashboard"; 
        }
        return "redirect:/admin/login?error"; 
    }

    @GetMapping("/dashboard")
    public String dashboardAdmin(@RequestParam(required = false) String keyword, Model model) {
        List<CalonMahasiswa> daftarMahasiswa;
        
        if (keyword != null && !keyword.isEmpty()) {
            daftarMahasiswa = service.cariBerdasarkanKeyword(keyword);
        } else {
            daftarMahasiswa = service.cariSemua();
        }

        long total = service.hitungTotal();
        long pending = daftarMahasiswa.stream().filter(m -> "Pending".equalsIgnoreCase(m.getStatus())).count();
        long verified = daftarMahasiswa.stream().filter(m -> "Verified".equalsIgnoreCase(m.getStatus())).count();

        model.addAttribute("mahasiswaList", daftarMahasiswa);
        model.addAttribute("keyword", keyword);
        model.addAttribute("total", total);
        model.addAttribute("pending", pending);
        model.addAttribute("verified", verified);

        return "admin-dashboard"; 
    }

    @PostMapping("/verifikasi/{id}")
    public String verifikasiData(@PathVariable Long id, @RequestParam String status) {
        CalonMahasiswa mhs = service.cariBerdasarkanId(id);
        if (mhs != null) {
            mhs.setStatus(status); 
            service.simpanData(mhs);
        }
        return "redirect:/admin/dashboard";
    }
}