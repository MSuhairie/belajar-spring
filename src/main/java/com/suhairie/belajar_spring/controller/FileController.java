package com.suhairie.belajar_spring.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.suhairie.belajar_spring.exception.ResourceNotFoundException;
import com.suhairie.belajar_spring.model.ApiResponse;
import com.suhairie.belajar_spring.model.Mahasiswa;
import com.suhairie.belajar_spring.repository.MahasiswaRepository;

@RestController
@RequestMapping("/mahasiswa")
public class FileController {

    @Value("${file.upload-dir}")
    private String uploadDir;

    private final MahasiswaRepository mahasiswaRepository;

    public FileController(MahasiswaRepository mahasiswaRepository) {
        this.mahasiswaRepository = mahasiswaRepository;
    }

    @PostMapping("/{id}/upload-foto")
    public ApiResponse uploadFoto(@PathVariable Integer id, @RequestParam("foto") MultipartFile file) throws IOException {

        // Cari mahasiswa
        Mahasiswa mahasiswa = mahasiswaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Mahasiswa tidak ditemukan"));

        // Tambahkan validasi di sini!
        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            return new ApiResponse("error", "File harus berupa gambar!", null);
        }

        // Buat folder kalau belum ada
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // Generate nama file unik
        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

        // Simpan file
        Path filePath = uploadPath.resolve(fileName);
        Files.copy(file.getInputStream(), filePath);

        // Update foto mahasiswa
        mahasiswa.setFoto(fileName);
        mahasiswaRepository.save(mahasiswa);

        return new ApiResponse("success", "Foto berhasil diupload", fileName);
    }

    @PutMapping("/{id}/update-foto")
    public ApiResponse updateFoto(
            @PathVariable Integer id,
            @RequestParam("foto") MultipartFile file) throws IOException {

        // Cari mahasiswa
        Mahasiswa mahasiswa = mahasiswaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Mahasiswa tidak ditemukan"));

        // Hapus foto lama kalau ada
        if (mahasiswa.getFoto() != null) {
            Path fotoLama = Paths.get(uploadDir).resolve(mahasiswa.getFoto());
            Files.deleteIfExists(fotoLama);
        }

        // Buat folder kalau belum ada
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // Generate nama file baru
        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

        // Simpan file baru
        Path filePath = uploadPath.resolve(fileName);
        Files.copy(file.getInputStream(), filePath);

        // Update foto di database
        mahasiswa.setFoto(fileName);
        mahasiswaRepository.save(mahasiswa);

        return new ApiResponse("success", "Foto berhasil diupdate", fileName);
    }

    @DeleteMapping("/{id}/hapus-foto")
    public ApiResponse hapusFoto(@PathVariable Integer id) throws IOException {

        // Cari mahasiswa
        Mahasiswa mahasiswa = mahasiswaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Mahasiswa tidak ditemukan"));

        // Cek apakah punya foto
        if (mahasiswa.getFoto() == null) {
            return new ApiResponse("error", "Mahasiswa tidak punya foto", null);
        }

        // Hapus file dari folder uploads/
        Path fotoPath = Paths.get(uploadDir).resolve(mahasiswa.getFoto());
        Files.deleteIfExists(fotoPath);

        // Set foto jadi null di database
        mahasiswa.setFoto(null);
        mahasiswaRepository.save(mahasiswa);

        return new ApiResponse("success", "Foto berhasil dihapus", null);
    }
}