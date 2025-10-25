package com.jonh.mediacatalog.test;

import com.jonh.mediacatalog.util.AzureBlobUtil;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

public class TestAzureUpload {
    public static void main(String[] args) throws Exception {
        // Texto que vamos a subir como archivo de prueba
        String texto = "Prueba de conexión con Azure Blob desde IntelliJ";

        // Convertir texto a bytes para simular un archivo
        byte[] bytes = texto.getBytes(StandardCharsets.UTF_8);
        ByteArrayInputStream data = new ByteArrayInputStream(bytes);

        // Subir el archivo usando la clase AzureBlobUtil
        String url = AzureBlobUtil.subirArchivo(
                "test/prueba.txt", // ruta dentro del contenedor
                data,              // contenido del archivo
                (long) bytes.length, // 👈 convertir int → long
                "text/plain"       // tipo MIME
        );

        System.out.println("Archivo subido correctamente a Azure Blob:");
        System.out.println(url);
    }
}
