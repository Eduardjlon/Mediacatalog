package com.jonh.mediacatalog.util;

import com.azure.storage.blob.*;
import com.azure.storage.blob.models.BlobHttpHeaders;
import java.io.InputStream;
import java.util.Properties;

/**
 * Utilidad para subir archivos a Azure Blob Storage.
 * Lee la configuración desde azure.properties
 */
public class AzureBlobUtil {

    private static String connectionString;
    private static String containerName;

    // Cargar configuración desde azure.properties al iniciar la clase
    static {
        try {
            Properties props = new Properties();
            props.load(AzureBlobUtil.class.getClassLoader()
                    .getResourceAsStream("azure.properties"));
            connectionString = props.getProperty("AZURE_STORAGE_CONNECTION_STRING");
            containerName = props.getProperty("AZURE_CONTAINER_NAME");
        } catch (Exception e) {
            throw new RuntimeException("Error cargando configuración Azure", e);
        }
    }

    /**
     * 📤 Sube un archivo a Azure Blob Storage y devuelve su URL pública.
     *
     * @param ruta nombre/ruta del archivo dentro del contenedor
     * @param data flujo de datos del archivo
     * @param size tamaño en bytes
     * @param contentType tipo MIME (image/png, text/plain, etc.)
     * @return URL pública del blob subido
     * @throws Exception si ocurre un error durante la subida
     */
    public static String subirArchivo(String ruta, InputStream data, long size, String contentType)
            throws Exception {

        BlobServiceClient serviceClient = new BlobServiceClientBuilder()
                .connectionString(connectionString)
                .buildClient();

        BlobContainerClient container = serviceClient.getBlobContainerClient(containerName);
        if (!container.exists()) {
            container.create();
        }

        BlobClient blob = container.getBlobClient(ruta);

        // Subir el contenido
        blob.upload(data, size, true);

        // Configurar tipo MIME
        BlobHttpHeaders headers = new BlobHttpHeaders().setContentType(contentType);
        blob.setHttpHeaders(headers);

        return blob.getBlobUrl();


    }

    // Alias en inglés para compatibilidad con FileUploadBean
    public static String uploadFile(String ruta, InputStream data, long size, String contentType)
            throws Exception {
        return subirArchivo(ruta, data, size, contentType);
    }

}
