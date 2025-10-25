package com.jonh.mediacatalog.service;

import com.jonh.mediacatalog.enums.FileType;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

@Stateless
public class DashboardService {

    @PersistenceContext
    private EntityManager em;

    public long totalTitulos() {
        return em.createQuery("SELECT COUNT(t) FROM MediaTitle t", Long.class)
                .getSingleResult();
    }

    public long totalPeliculas() {
        return em.createQuery("SELECT COUNT(t) FROM MediaTitle t WHERE t.titleType = 'MOVIE'", Long.class)
                .getSingleResult();
    }

    public long totalSeries() {
        return em.createQuery("SELECT COUNT(t) FROM MediaTitle t WHERE t.titleType = 'SERIES'", Long.class)
                .getSingleResult();
    }

    public long totalGeneros() {
        return em.createQuery("SELECT COUNT(g) FROM MovieGenre g", Long.class)
                .getSingleResult();
    }

    public long totalArchivos() {
        return em.createQuery("SELECT COUNT(f) FROM MediaFile f", Long.class)
                .getSingleResult();
    }

    public long titulosConPoster() {
        return em.createQuery("""
            SELECT COUNT(DISTINCT f.mediaTitle)
            FROM MediaFile f
            WHERE f.fileType = :tipo
            """, Long.class)
                .setParameter("tipo", FileType.POSTER)
                .getSingleResult();
    }

    public long titulosUltimoMes() {
        Date desde = Date.from(
                LocalDate.now().minusMonths(1)
                        .atStartOfDay(ZoneId.systemDefault()).toInstant()
        );
        return em.createQuery("""
            SELECT COUNT(t)
            FROM MediaTitle t
            WHERE t.createdAt >= :fecha
            """, Long.class)
                .setParameter("fecha", desde)
                .getSingleResult();
    }
}
