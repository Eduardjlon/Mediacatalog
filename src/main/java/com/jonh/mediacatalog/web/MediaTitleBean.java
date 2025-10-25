package com.jonh.mediacatalog.web;

import com.jonh.mediacatalog.entity.MediaTitle;
import com.jonh.mediacatalog.entity.MovieGenre;
import com.jonh.mediacatalog.enums.TitleType;
import com.jonh.mediacatalog.service.GenreService;
import com.jonh.mediacatalog.service.MediaFileService;
import com.jonh.mediacatalog.service.MediaTitleService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
@ViewScoped
public class MediaTitleBean implements Serializable {

    @Inject
    private MediaTitleService titleService;
    @Inject
    private GenreService genreService;
    @Inject
    private MediaFileService fileService;

    private List<MediaTitle> lista;
    private MediaTitle actual;
    private List<MovieGenre> todosGeneros;

    @PostConstruct
    public void init() {
        recargar();
    }

    public void recargar() {
        try {
            lista = titleService.listar();
            if (lista == null) lista = new ArrayList<>();

            todosGeneros = genreService.listar();
            if (todosGeneros == null) todosGeneros = new ArrayList<>();

            actual = new MediaTitle();

        } catch (Exception e) {
            lista = new ArrayList<>();
            todosGeneros = new ArrayList<>();
            actual = new MediaTitle();

            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error al cargar títulos o géneros: " + e.getMessage(), null));
        }
    }

    public void nuevo() {
        actual = new MediaTitle();
    }

    public void editar(MediaTitle t) {
        actual = t;
    }

    public void guardar() {
        try {
            if (actual.getTitleName() == null || actual.getTitleName().isBlank()
                    || actual.getTitleType() == null || actual.getReleaseYear() == null) {
                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_ERROR,
                                "Campos obligatorios faltantes", null));
                return;
            }

            if (actual.getGenres() == null || actual.getGenres().isEmpty()) {
                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_WARN,
                                "Debe asignar al menos un género", null));
                return;
            }

            titleService.guardar(actual);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Título guardado correctamente"));
            recargar();

        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error: " + e.getMessage(), null));
        }
    }

    public void eliminar(MediaTitle t) {
        titleService.eliminar(t.getMediaTitleId());
        recargar();
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage("Título eliminado"));
    }

    public boolean tienePoster(MediaTitle t) {
        return fileService.tienePoster(t.getMediaTitleId());
    }

    // ✅ Método seguro para evitar null en la vista
    public List<MediaTitle> getListaSegura() {
        return lista != null ? lista : new ArrayList<>();
    }

    // --- Getters / Setters ---
    public List<MediaTitle> getLista() { return lista; }
    public MediaTitle getActual() { return actual; }
    public List<MovieGenre> getTodosGeneros() { return todosGeneros; }
    public TitleType[] getTipos() { return TitleType.values(); }
}
