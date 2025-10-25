package com.jonh.mediacatalog.entity;

import com.jonh.mediacatalog.enums.FileType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.Date;

@Entity
@Table(name = "media_files")
public class MediaFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "media_file_id")
    private Long mediaFileId;

    @ManyToOne
    @JoinColumn(name = "media_title_id", nullable = false)
    private MediaTitle mediaTitle;

    @Enumerated(EnumType.STRING)
    @NotNull
    @Column(name = "file_type", nullable = false, length = 20)
    private FileType fileType;

    @NotNull
    @Size(max = 500)
    @Column(name = "blob_url", nullable = false, length = 500)
    private String blobUrl;

    @Column(length = 100)
    private String etag;

    @Column(name = "content_type", length = 50)
    private String contentType;

    @Column(name = "size_bytes")
    private Long sizeBytes;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "uploaded_at", updatable = false)
    private Date uploadedAt;

    @Column(name = "uploaded_by", length = 50)
    private String uploadedBy;

    @PrePersist
    public void prePersist() { uploadedAt = new Date(); }

    // Getters y Setters
    public Long getMediaFileId() { return mediaFileId; }
    public void setMediaFileId(Long mediaFileId) { this.mediaFileId = mediaFileId; }

    public MediaTitle getMediaTitle() { return mediaTitle; }
    public void setMediaTitle(MediaTitle mediaTitle) { this.mediaTitle = mediaTitle; }

    public FileType getFileType() { return fileType; }
    public void setFileType(FileType fileType) { this.fileType = fileType; }

    public String getBlobUrl() { return blobUrl; }
    public void setBlobUrl(String blobUrl) { this.blobUrl = blobUrl; }

    public String getEtag() { return etag; }
    public void setEtag(String etag) { this.etag = etag; }

    public String getContentType() { return contentType; }
    public void setContentType(String contentType) { this.contentType = contentType; }

    public Long getSizeBytes() { return sizeBytes; }
    public void setSizeBytes(Long sizeBytes) { this.sizeBytes = sizeBytes; }

    public Date getUploadedAt() { return uploadedAt; }
    public void setUploadedAt(Date uploadedAt) { this.uploadedAt = uploadedAt; }

    public String getUploadedBy() { return uploadedBy; }
    public void setUploadedBy(String uploadedBy) { this.uploadedBy = uploadedBy; }
}
