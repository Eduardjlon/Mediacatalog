package com.jonh.mediacatalog.web;

import com.jonh.mediacatalog.service.DashboardService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@RequestScoped
public class HomeBean {

    @Inject
    private DashboardService dashboard;

    public long getTotalTitulos() { return dashboard.totalTitulos(); }
    public long getPeliculas() { return dashboard.totalPeliculas(); }
    public long getSeries() { return dashboard.totalSeries(); }
    public long getGeneros() { return dashboard.totalGeneros(); }
    public long getArchivos() { return dashboard.totalArchivos(); }
    public long getConPoster() { return dashboard.titulosConPoster(); }
    public long getUltimoMes() { return dashboard.titulosUltimoMes(); }
}
