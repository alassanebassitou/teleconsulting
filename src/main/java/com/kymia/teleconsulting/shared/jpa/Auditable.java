package com.kymia.teleconsulting.shared.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serializable;
import java.time.LocalDateTime;

@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
public abstract class Auditable<T> implements Serializable {

    @CreatedBy
    @Column(name = "create_by", nullable = false)
    private T createBy;

    @CreatedDate
    @Column(name = "create_at", nullable = false)
    private LocalDateTime createDate;

    @LastModifiedBy
    @Column(name = "update_by", nullable = false)
    private T updateBy;

    @LastModifiedDate
    @Column(name = "update_at", nullable = false)
    private LocalDateTime updateDate;
}
