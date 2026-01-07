package org.example.datn_sp26.entity.order;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Nationalized;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "giao_dich_thanh_toan")
public class GiaoDichThanhToan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_hoa_don", nullable = false)
    private HoaDon idHoaDon;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_phuong_thuc_thanh_toan", nullable = false)
    private PhuongThucThanhToan idPhuongThucThanhToan;

    @Size(max = 9)
    @ColumnDefault("'GDTT'+right('00000'+CONVERT([varchar](5),[id]),5)")
    @Column(name = "ma_giao_dich_thanh_toan", length = 9)
    private String maGiaoDichThanhToan;

    @NotNull
    @Column(name = "so_tien", nullable = false, precision = 18, scale = 2)
    private BigDecimal soTien;

    @Size(max = 30)
    @NotNull
    @Nationalized
    @ColumnDefault("N'khoi_tao'")
    @Column(name = "trang_thai", nullable = false, length = 30)
    private String trangThai;

    @Size(max = 100)
    @Nationalized
    @Column(name = "ma_yeu_cau", length = 100)
    private String maYeuCau;

    @Size(max = 100)
    @Nationalized
    @Column(name = "ma_giao_dich_ngoai", length = 100)
    private String maGiaoDichNgoai;

    @Size(max = 100)
    @Nationalized
    @Column(name = "ma_tham_chieu", length = 100)
    private String maThamChieu;

    @Size(max = 500)
    @Nationalized
    @Column(name = "duong_dan_thanh_toan", length = 500)
    private String duongDanThanhToan;

    @Nationalized
    @Lob
    @Column(name = "du_lieu_qr")
    private String duLieuQr;

    @Column(name = "thoi_gian_het_han")
    private Instant thoiGianHetHan;

    @Nationalized
    @Lob
    @Column(name = "du_lieu_phan_hoi")
    private String duLieuPhanHoi;

    @NotNull
    @ColumnDefault("sysdatetime()")
    @Column(name = "thoi_gian_tao", nullable = false)
    private Instant thoiGianTao;

    @Column(name = "thoi_gian_cap_nhat")
    private Instant thoiGianCapNhat;

    @Size(max = 255)
    @Nationalized
    @Column(name = "ghi_chu")
    private String ghiChu;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "xoa_mem", nullable = false)
    private Boolean xoaMem = false;

}