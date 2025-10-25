package com.jonh.mediacatalog.web;

import com.jonh.mediacatalog.entity.MediaTitle;
import com.jonh.mediacatalog.enums.FileType;
import com.jonh.mediacatalog.service.MediaFileService;
import com.jonh.mediacatalog.util.AzureBlobUtil;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.model.file.UploadedFile;

import java.io.InputStream;
import java.io.Serializable;

@Named
@RequestScoped
public class FileUploadBean implements Serializable {

    @Inject
    private MediaFileService mediaFileService;

    private MediaTitle tituloActual;
    private FileType tipoArchivo;
    private UploadedFile archivo;

    // Configuración del contenedor en Azure (ajústala según tu entorno)
    private static final String AZURE_CONTAINER = "mediacatalog-container";

    public void subirArchivo() {
        try {
            if (tituloActual == null || tipoArchivo == null || archivo == null) {
                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_WARN,
                                "Debe seleccionar título, tipo de archivo y un archivo para subir", null));
                return;
            }

            String nombreArchivo = generarNombreArchivo(tituloActual, tipoArchivo, archivo.getFileName());

            try (InputStream input = archivo.getInputStream()) {
                // Subir archivo al contenedor de Azure
                String url = AzureBlobUtil.uploadFile(nombreArchivo, input, archivo.getSize(), archivo.getContentType());

                // Guardar referencia en la base de datos
                mediaFileService.guardarArchivo(tituloActual, tipoArchivo, url);

                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_INFO,
                                "Archivo subido exitosamente a Azure Blob Storage", url));
            }

            // Reiniciar el formulario
            archivo = null;
            tipoArchivo = null;
            tituloActual = null;

        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error al subir archivo: " + e.getMessage(), null));
            e.printStackTrace();
        }
    }

    private String generarNombreArchivo(MediaTitle titulo, FileType tipo, String original) {
        String safeName = titulo.getTitleName() != null
                ? titulo.getTitleName().replaceAll("[^a-zA-Z0-9_-]", "_")
                : "titulo_sin_nombre";
        return safeName + "_" + tipo.name().toLowerCase() + "_" + original;
    }

    // --- Getters y Setters ---

    public MediaTitle getTituloActual() {
        return tituloActual;
    }

    public void setTituloActual(MediaTitle tituloActual) {
        this.tituloActual = tituloActual;
    }

    public FileType getTipoArchivo() {
        return tipoArchivo;
    }

    public void setTipoArchivo(FileType tipoArchivo) {
        this.tipoArchivo = tipoArchivo;
    }

    public UploadedFile getArchivo() {
        return archivo;
    }

    public void setArchivo(UploadedFile archivo) {
        this.archivo = archivo;
    }
}
