package com.jonh.mediacatalog.web;

import com.jonh.mediacatalog.entity.MovieGenre;
import com.jonh.mediacatalog.service.GenreService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class GenreBean implements Serializable {

    @Inject
    private GenreService genreService;

    private List<MovieGenre> lista;
    private MovieGenre actual;

    @PostConstruct
    public void init() {
        recargar();
    }

    public void recargar() {
        lista = genreService.listar();
        actual = new MovieGenre();
    }

    public void guardar() {
        try {
            if (actual.getGenreName() == null || actual.getGenreName().isBlank()) {
                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_WARN, "Debe ingresar un nombre de género", null));
                return;
            }

            genreService.guardar(actual);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Género guardado correctamente"));
            recargar();

        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error: " + e.getMessage(), null));
        }
    }

    public void eliminar(MovieGenre g) {
        genreService.eliminar(g.getMovieGenreId());
        recargar();
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage("Género eliminado"));
    }

    // Getters / Setters
    public List<MovieGenre> getLista() { return lista; }
    public MovieGenre getActual() { return actual; }
}
