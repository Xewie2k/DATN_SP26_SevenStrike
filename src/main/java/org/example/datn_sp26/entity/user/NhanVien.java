package org.example.datn_sp26.entity.user;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Nationalized;

import java.time.Instant;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "nhan_vien")
public class NhanVien {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_quyen_han", nullable = false)
    private QuyenHan idQuyenHan;

    @Size(max = 7)
    @ColumnDefault("'NV'+right('00000'+CONVERT([varchar](5),[id]),5)")
    @Column(name = "ma_nhan_vien", length = 7)
    private String maNhanVien;

    @Size(max = 255)
    @NotNull
    @Nationalized
    @Column(name = "ten_nhan_vien", nullable = false)
    private String tenNhanVien;

    @Size(max = 255)
    @NotNull
    @Column(name = "ten_tai_khoan", nullable = false)
    private String tenTaiKhoan;

    @Size(max = 255)
    @NotNull
    @Column(name = "mat_khau", nullable = false)
    private String matKhau;

    @Size(max = 255)
    @Column(name = "email")
    private String email;

    @Size(max = 12)
    @Column(name = "so_dien_thoai", length = 12)
    private String soDienThoai;

    @Size(max = 255)
    @Column(name = "anh_nhan_vien")
    private String anhNhanVien;

    @Column(name = "ngay_sinh")
    private LocalDate ngaySinh;

    @Size(max = 255)
    @Nationalized
    @Column(name = "ghi_chu")
    private String ghiChu;

    @Size(max = 255)
    @Nationalized
    @Column(name = "thanh_pho")
    private String thanhPho;

    @Size(max = 255)
    @Nationalized
    @Column(name = "quan")
    private String quan;

    @Size(max = 255)
    @Nationalized
    @Column(name = "phuong")
    private String phuong;

    @Size(max = 255)
    @Column(name = "dia_chi_cu_the")
    private String diaChiCuThe;

    @Size(max = 20)
    @Column(name = "cccd", length = 20)
    private String cccd;

    @NotNull
    @ColumnDefault("1")
    @Column(name = "trang_thai", nullable = false)
    private Boolean trangThai = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "xoa_mem", nullable = false)
    private Boolean xoaMem = false;

    @NotNull
    @ColumnDefault("sysdatetime()")
    @Column(name = "ngay_tao", nullable = false)
    private Instant ngayTao;

    @Column(name = "nguoi_tao")
    private Integer nguoiTao;

    @Column(name = "ngay_cap_nhat")
    private Instant ngayCapNhat;

    @Column(name = "nguoi_cap_nhat")
    private Integer nguoiCapNhat;

}