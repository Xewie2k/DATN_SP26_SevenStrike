package org.example.datn_sp26.entity.user;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Nationalized;

@Getter
@Setter
@Entity
@Table(name = "quyen_han")
public class QuyenHan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(max = 7)
    @ColumnDefault("'QH'+right('00000'+CONVERT([varchar](5),[id]),5)")
    @Column(name = "ma_quyen_han", length = 7)
    private String maQuyenHan;

    @Size(max = 255)
    @NotNull
    @Nationalized
    @Column(name = "ten_quyen_han", nullable = false)
    private String tenQuyenHan;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "xoa_mem", nullable = false)
    private Boolean xoaMem = false;

}