package org.example.datn_sp26.entity.order;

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
@Table(name = "phuong_thuc_thanh_toan")
public class PhuongThucThanhToan {
    @Id
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(max = 9)
    @ColumnDefault("'PTTT'+right('00000'+CONVERT([varchar](5),[id]),5)")
    @Column(name = "ma_phuong_thuc_thanh_toan", length = 9)
    private String maPhuongThucThanhToan;

    @Size(max = 255)
    @NotNull
    @Nationalized
    @Column(name = "ten_phuong_thuc_thanh_toan", nullable = false)
    private String tenPhuongThucThanhToan;

    @Size(max = 50)
    @Nationalized
    @Column(name = "nha_cung_cap", length = 50)
    private String nhaCungCap;

    @NotNull
    @ColumnDefault("1")
    @Column(name = "trang_thai", nullable = false)
    private Boolean trangThai = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "xoa_mem", nullable = false)
    private Boolean xoaMem = false;

}