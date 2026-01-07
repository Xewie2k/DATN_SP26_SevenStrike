package org.example.datn_sp26.entity.promotion;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Nationalized;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "phieu_giam_gia")
public class PhieuGiamGia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(max = 8)
    @ColumnDefault("'PGG'+right('00000'+CONVERT([varchar](5),[id]),5)")
    @Column(name = "ma_phieu_giam_gia", length = 8)
    private String maPhieuGiamGia;

    @Size(max = 255)
    @NotNull
    @Nationalized
    @Column(name = "ten_phieu_giam_gia", nullable = false)
    private String tenPhieuGiamGia;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "loai_phieu_giam_gia", nullable = false)
    private Boolean loaiPhieuGiamGia = false;

    @NotNull
    @Column(name = "gia_tri_giam_gia", nullable = false, precision = 18, scale = 2)
    private BigDecimal giaTriGiamGia;

    @Column(name = "so_tien_giam_toi_da", precision = 18, scale = 2)
    private BigDecimal soTienGiamToiDa;

    @Column(name = "hoa_don_toi_thieu", precision = 18, scale = 2)
    private BigDecimal hoaDonToiThieu;

    @NotNull
    @Column(name = "so_luong_su_dung", nullable = false)
    private Integer soLuongSuDung;

    @NotNull
    @Column(name = "ngay_bat_dau", nullable = false)
    private LocalDate ngayBatDau;

    @NotNull
    @Column(name = "ngay_ket_thuc", nullable = false)
    private LocalDate ngayKetThuc;

    @NotNull
    @ColumnDefault("1")
    @Column(name = "trang_thai", nullable = false)
    private Boolean trangThai = false;

    @Size(max = 255)
    @Nationalized
    @Column(name = "mo_ta")
    private String moTa;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "xoa_mem", nullable = false)
    private Boolean xoaMem = false;

}