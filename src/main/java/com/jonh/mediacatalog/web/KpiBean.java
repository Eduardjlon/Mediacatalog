package com.jonh.mediacatalog.web;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named("kpiBean")
@RequestScoped
public class KpiBean {

    private long totalTitulos;
    private long totalPeliculas;
    private long totalSeries;
    private long totalGeneros;
    private long totalArchivos;
    private long titulosMes;

    @PostConstruct
    public void init() {
        // 🔹 Por ahora valores fijos o simulados
        // (luego los puedes reemplazar con consultas reales)
        totalTitulos = 0;
        totalPeliculas = 0;
        totalSeries = 0;
        totalGeneros = 0;
        totalArchivos = 0;
        titulosMes = 0;
    }

    // --- Getters y Setters ---
    public long getTotalTitulos() { return totalTitulos; }
    public void setTotalTitulos(long totalTitulos) { this.totalTitulos = totalTitulos; }

    public long getTotalPeliculas() { return totalPeliculas; }
    public void setTotalPeliculas(long totalPeliculas) { this.totalPeliculas = totalPeliculas; }

    public long getTotalSeries() { return totalSeries; }
    public void setTotalSeries(long totalSeries) { this.totalSeries = totalSeries; }

    public long getTotalGeneros() { return totalGeneros; }
    public void setTotalGeneros(long totalGeneros) { this.totalGeneros = totalGeneros; }

    public long getTotalArchivos() { return totalArchivos; }
    public void setTotalArchivos(long totalArchivos) { this.totalArchivos = totalArchivos; }

    public long getTitulosMes() { return titulosMes; }
    public void setTitulosMes(long titulosMes) { this.titulosMes = titulosMes; }
}
