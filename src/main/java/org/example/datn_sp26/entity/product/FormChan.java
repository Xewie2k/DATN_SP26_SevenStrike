package org.example.datn_sp26.entity.product;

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
@Table(name = "form_chan")
public class FormChan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(max = 7)
    @ColumnDefault("'FC'+right('00000'+CONVERT([varchar](5),[id]),5)")
    @Column(name = "ma_form_chan", length = 7)
    private String maFormChan;

    @Size(max = 255)
    @NotNull
    @Nationalized
    @Column(name = "ten_form_chan", nullable = false)
    private String tenFormChan;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "xoa_mem", nullable = false)
    private Boolean xoaMem = false;

}