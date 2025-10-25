package com.jonh.mediacatalog.service;

import com.jonh.mediacatalog.entity.MovieGenre;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class GenreService {

    @PersistenceContext
    private EntityManager em;

    public List<MovieGenre> listar() {
        return em.createQuery("SELECT g FROM MovieGenre g ORDER BY g.genreName", MovieGenre.class)
                .getResultList();
    }

    public MovieGenre buscarPorId(Long id) {
        return em.find(MovieGenre.class, id);
    }

    public void guardar(MovieGenre g) {
        if (g.getMovieGenreId() == null)
            em.persist(g);
        else
            em.merge(g);
    }

    public void eliminar(Long id) {
        MovieGenre g = buscarPorId(id);
        if (g != null) em.remove(g);
    }

    public long contar() {
        return em.createQuery("SELECT COUNT(g) FROM MovieGenre g", Long.class)
                .getSingleResult();
    }
}
