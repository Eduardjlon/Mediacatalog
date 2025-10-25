package com.jonh.mediacatalog.service;

import com.jonh.mediacatalog.entity.MediaFile;
import com.jonh.mediacatalog.entity.MediaTitle;
import com.jonh.mediacatalog.enums.FileType;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class MediaFileService {

    @PersistenceContext
    private EntityManager em;

    public void guardar(MediaFile f) {
        if (f.getMediaFileId() == null)
            em.persist(f);
        else
            em.merge(f);
    }

    public List<MediaFile> listarPorTitulo(Long titleId) {
        return em.createQuery("""
            SELECT f FROM MediaFile f
            WHERE f.mediaTitle.mediaTitleId = :id
            """, MediaFile.class)
                .setParameter("id", titleId)
                .getResultList();
    }

    public boolean tienePoster(Long titleId) {
        Long count = em.createQuery("""
            SELECT COUNT(f)
            FROM MediaFile f
            WHERE f.mediaTitle.mediaTitleId = :id
              AND f.fileType = :tipo
            """, Long.class)
                .setParameter("id", titleId)
                .setParameter("tipo", FileType.POSTER)
                .getSingleResult();
        return count > 0;
    }

    public long contarTotal() {
        return em.createQuery("SELECT COUNT(f) FROM MediaFile f", Long.class)
                .getSingleResult();
    }

    // ✅ Nuevo método para usar desde FileUploadBean
    public void guardarArchivo(MediaTitle titulo, FileType tipo, String url) {
        try {
            MediaFile nuevo = new MediaFile();
            nuevo.setMediaTitle(titulo);
            nuevo.setFileType(tipo);
            nuevo.setBlobUrl(url);
            guardar(nuevo);
        } catch (Exception e) {
            throw new RuntimeException("Error guardando archivo en BD: " + e.getMessage(), e);
        }
    }
}
