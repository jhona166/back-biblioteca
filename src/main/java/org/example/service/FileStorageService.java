package org.example.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class FileStorageService {

    private final Path uploadDir;

    // 🔧 El constructor debe llamarse igual que la clase
    public FileStorageService(@Value("${app.files.upload-dir}") String uploadDir) {
        this.uploadDir = Paths.get(uploadDir).toAbsolutePath().normalize();

        try {
            Files.createDirectories(this.uploadDir);
        } catch (IOException e) {
            throw new RuntimeException("No se pudo crear el directorio para subir archivos", e);
        }
    }

    /**
     * Descarga un PDF desde una URL y lo guarda en disco.
     * Devuelve solo el nombre del archivo para guardar en Resource.url_archivo
     */
    public String guardarPdfDesdeUrl(String pdfUrl) {
        try {
            // Nombre único usando timestamp + nombre real del archivo
            String fileName = System.currentTimeMillis() + "_" +
                    Paths.get(new URL(pdfUrl).getPath()).getFileName().toString();

            Path destino = this.uploadDir.resolve(fileName);

            try (InputStream in = new URL(pdfUrl).openStream()) {
                Files.copy(in, destino, StandardCopyOption.REPLACE_EXISTING);
            }

            // Guardamos solo el nombre del archivo en la BD
            return fileName;

        } catch (IOException e) {
            throw new RuntimeException("Error al descargar o guardar el PDF desde: " + pdfUrl, e);
        }
    }

    /**
     * Carga un archivo PDF guardado, para devolverlo en un endpoint de descarga.
     */
    public Resource cargarPdfComoResource(String fileName) {
        try {
            Path filePath = this.uploadDir.resolve(fileName).normalize();
            Resource resource = new UrlResource(filePath.toUri());

            if (resource.exists() && resource.isReadable()) {
                return resource;
            } else {
                throw new RuntimeException("No se encontró el archivo: " + fileName);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al cargar el archivo: " + fileName, e);
        }
    }
}
