package com.jonh.mediacatalog.entity;

import com.jonh.mediacatalog.enums.TitleType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "media_titles")
public class MediaTitle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "media_title_id")
    private Long mediaTitleId;

    @NotNull
    @Size(min = 2, max = 150)
    @Column(name = "title_name", length = 150, nullable = false)
    private String titleName;

    @Enumerated(EnumType.STRING)
    @NotNull
    @Column(name = "title_type", length = 10, nullable = false)
    private TitleType titleType;

    @NotNull
    @Min(1900)
    @Max(2100)
    @Column(name = "release_year", nullable = false)
    private Integer releaseYear;

    @Size(max = 1000)
    @Column(length = 1000)
    private String synopsis;

    @DecimalMin("0.0")
    @DecimalMax("10.0")
    @Column(name = "average_rating")
    private Double averageRating;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at", updatable = false)
    private Date createdAt;

    @ManyToMany
    @JoinTable(
            name = "media_title_genres",
            joinColumns = @JoinColumn(name = "media_title_id"),
            inverseJoinColumns = @JoinColumn(name = "movie_genre_id"),
            uniqueConstraints = @UniqueConstraint(columnNames = {"media_title_id", "movie_genre_id"})
    )
    private List<MovieGenre> genres = new ArrayList<>();

    @OneToMany(mappedBy = "mediaTitle", cascade = CascadeType.ALL)
    private List<MediaFile> files = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        createdAt = new Date();
        int currentYear = LocalDate.now().getYear();
        if (releaseYear != null && releaseYear > currentYear) {
            throw new IllegalArgumentException("El año de lanzamiento no puede ser mayor al año actual (" + currentYear + ").");
        }
    }

    // Getters y Setters
    public Long getMediaTitleId() { return mediaTitleId; }
    public void setMediaTitleId(Long mediaTitleId) { this.mediaTitleId = mediaTitleId; }

    public String getTitleName() { return titleName; }
    public void setTitleName(String titleName) { this.titleName = titleName; }

    public TitleType getTitleType() { return titleType; }
    public void setTitleType(TitleType titleType) { this.titleType = titleType; }

    public Integer getReleaseYear() { return releaseYear; }
    public void setReleaseYear(Integer releaseYear) { this.releaseYear = releaseYear; }

    public String getSynopsis() { return synopsis; }
    public void setSynopsis(String synopsis) { this.synopsis = synopsis; }

    public Double getAverageRating() { return averageRating; }
    public void setAverageRating(Double averageRating) { this.averageRating = averageRating; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }

    public List<MovieGenre> getGenres() { return genres; }
    public void setGenres(List<MovieGenre> genres) { this.genres = genres; }

    public List<MediaFile> getFiles() { return files; }
    public void setFiles(List<MediaFile> files) { this.files = files; }
}
