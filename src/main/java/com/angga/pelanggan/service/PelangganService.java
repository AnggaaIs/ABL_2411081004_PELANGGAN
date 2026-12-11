package com.angga.pelanggan.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.angga.pelanggan.entity.Pelanggan;
import com.angga.pelanggan.repository.PelangganRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class PelangganService {
  @Autowired
  private PelangganRepository pelangganRepository;

  public Pelanggan getPelangganById(Long id) {
    log.info("Mencari pelanggan dengan ID: {}", id);
    return pelangganRepository.findById(id).orElse(null);
  }

  public List<Pelanggan> getAllPelanggan() {
    log.info("Mengambil semua pelanggan");
    return pelangganRepository.findAll();
  }

  public Pelanggan updatePelanggan(Long id, Pelanggan pelanggan) {
    log.info("Memperbarui pelanggan dengan ID: {}, data: {}", id, pelanggan);
    Pelanggan existing = pelangganRepository.findById(id).orElse(null);
    if (existing == null) {
      log.warn("Pelanggan dengan ID {} tidak ditemukan", id);
      return null;
    }

    existing.setNama(pelanggan.getNama());
    existing.setAlamat(pelanggan.getAlamat());
    existing.setJenis_kelamin(pelanggan.getJenis_kelamin());

    Pelanggan updated = pelangganRepository.save(existing);
    log.info("Pelanggan berhasil diperbarui: {}", updated.getNama());
    return updated;
  }
}
