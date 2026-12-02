package com.generation.ajoloteygrulla.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.generation.ajoloteygrulla.dto.ArchivoSubido;
import com.generation.ajoloteygrulla.model.MediaTipo;
import org.hibernate.boot.archive.spi.ArchiveException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
public class CloudinaryService {

    private final Cloudinary cloudinary;

    public CloudinaryService(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }

    /**
     * Sube la imagen/video a cloudinary
     *
     * @param archivo
     *        Archivo imagen/video en tipo MultipartFile y se
     *        suben los bytes de este
     * @param tipo
     *        Tipo de archivo, ya sea imagen/video
     */
    public ArchivoSubido subir(MultipartFile archivo, MediaTipo tipo) throws IOException {
        try {
            Map params = ObjectUtils.asMap(
                    "resource_type", recurso(tipo));

            Map uploadResult = cloudinary.uploader().upload(archivo.getBytes(), params);

            return new ArchivoSubido((String) uploadResult.get("secure_url"), (String) uploadResult.get("public_id"));
        } catch (IOException e) {
            throw new ArchiveException("No se pudo subir el archivo", e);
        }
    }

    /**
     * Elimina la imagen/video de cloudinary
     *
     * @param publicId
     *        publicId del recurso en cloudinary para eliminarlo
     * @param tipo
     *        Tipo de archivo, ya sea imagen/video
     */
    public void eliminar(String publicId, MediaTipo tipo) throws IOException {
        try {
            Map params = ObjectUtils.asMap(
                    "resource_type", recurso(tipo));

            cloudinary.uploader().destroy(publicId, params);
        } catch (IOException e) {
            throw new ArchiveException("No se pudo eliminar el archivo", e);
        }
    }

    private String recurso(MediaTipo tipo) {
        return  tipo == MediaTipo.IMAGEN ? "image" : "video";
    }
}
