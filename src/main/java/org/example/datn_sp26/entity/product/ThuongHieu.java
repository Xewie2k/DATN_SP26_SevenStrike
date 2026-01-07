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
@Table(name = "thuong_hieu")
public class ThuongHieu {
    @Id
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(max = 7)
    @ColumnDefault("'TH'+right('00000'+CONVERT([varchar](5),[id]),5)")
    @Column(name = "ma_thuong_hieu", length = 7)
    private String maThuongHieu;

    @Size(max = 255)
    @NotNull
    @Nationalized
    @Column(name = "ten_thuong_hieu", nullable = false)
    private String tenThuongHieu;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "xoa_mem", nullable = false)
    private Boolean xoaMem = false;

}