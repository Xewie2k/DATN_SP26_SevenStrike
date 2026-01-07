package org.example.datn_sp26.entity.promotion;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.example.datn_sp26.entity.user.KhachHang;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "phieu_giam_gia_ca_nhan")
public class PhieuGiamGiaCaNhan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_phieu_giam_gia", nullable = false)
    private PhieuGiamGia idPhieuGiamGia;

    @Size(max = 10)
    @ColumnDefault("'PGGCN'+right('00000'+CONVERT([varchar](5),[id]),5)")
    @Column(name = "ma_phieu_giam_gia_ca_nhan", length = 10)
    private String maPhieuGiamGiaCaNhan;

    @NotNull
    @ColumnDefault("CONVERT([date],getdate())")
    @Column(name = "ngay_nhan", nullable = false)
    private LocalDate ngayNhan;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "da_su_dung", nullable = false)
    private Boolean daSuDung = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "xoa_mem", nullable = false)
    private Boolean xoaMem = false;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_khach_hang", nullable = false)
    private KhachHang idKhachHang;

}