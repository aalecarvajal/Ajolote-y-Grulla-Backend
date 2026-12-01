package com.generation.ajoloteygrulla.service;

import com.generation.ajoloteygrulla.dto.ArchivoSubido;
import com.generation.ajoloteygrulla.dto.MediaResponse;
import com.generation.ajoloteygrulla.model.MediaTipo;
import jakarta.transaction.Transactional;
import org.hibernate.boot.archive.spi.ArchiveException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductoMediaService {
    private final CloudinaryService cloudinaryService;

    public ProductoMediaService(CloudinaryService cloudinaryService) {
        this.cloudinaryService = cloudinaryService;
    }

    @Transactional
    public MediaResponse agregarMedia( MultipartFile archivo) throws IOException {
        MediaTipo tipo = validarYDetectarTipo(archivo);

        ArchivoSubido subido = cloudinaryService.subir(archivo,tipo);
        return new MediaResponse(subido.publicId() ,subido.url());
    }

    @Transactional
    public void eliminarMedia (String publicId, MediaTipo tipo) throws IOException {
        cloudinaryService.eliminar(publicId,tipo);
    }

    private MediaTipo validarYDetectarTipo(MultipartFile archivo) {
        String tipo = archivo.getContentType();
        long mb = 1024 * 1024;
        if ( tipo != null && List.of("image/jpeg", "image/png", "image/webp").contains(tipo)
        && archivo.getSize() <= 5 * mb) return MediaTipo.IMAGEN;

        if ("video/mp4".equals(tipo) && archivo.getSize() <= 20 * mb) return MediaTipo.VIDEO;

        throw new ArchiveException("Solo JPG, PNG, WebP (max. 5 MB) o MP4 (max. 20 MB)");
    }
}
