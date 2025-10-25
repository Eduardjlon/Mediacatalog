package com.jonh.mediacatalog.service;

import com.jonh.mediacatalog.entity.MediaTitle;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class MediaTitleService {

    @PersistenceContext
    private EntityManager em;

    public List<MediaTitle> listar() {
        return em.createQuery("SELECT t FROM MediaTitle t ORDER BY t.titleName", MediaTitle.class)
                .getResultList();
    }

    public MediaTitle buscarPorId(Long id) {
        return em.find(MediaTitle.class, id);
    }

    public void guardar(MediaTitle t) {
        if (t.getMediaTitleId() == null)
            em.persist(t);
        else
            em.merge(t);
    }

    public void eliminar(Long id) {
        MediaTitle t = buscarPorId(id);
        if (t != null) em.remove(t);
    }
}
