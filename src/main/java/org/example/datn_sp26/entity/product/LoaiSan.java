package org.example.datn_sp26.entity.product;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Nationalized;

@Getter
@Setter
@Entity
@Table(name = "loai_san")
public class LoaiSan {
    @Id
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(max = 7)
    @ColumnDefault("'LS'+right('00000'+CONVERT([varchar](5),[id]),5)")
    @Column(name = "ma_loai_san", length = 7)
    private String maLoaiSan;

    @Size(max = 255)
    @NotNull
    @Nationalized
    @Column(name = "ten_loai_san", nullable = false)
    private String tenLoaiSan;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "xoa_mem", nullable = false)
    private Boolean xoaMem = false;

}