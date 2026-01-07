package org.example.datn_sp26.entity.order;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.example.datn_sp26.entity.promotion.PhieuGiamGia;
import org.example.datn_sp26.entity.promotion.PhieuGiamGiaCaNhan;
import org.example.datn_sp26.entity.user.KhachHang;
import org.example.datn_sp26.entity.user.NhanVien;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Nationalized;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "hoa_don")
public class HoaDon {
    @Id
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(max = 7)
    @ColumnDefault("'HD'+right('00000'+CONVERT([varchar](5),[id]),5)")
    @Column(name = "ma_hoa_don", length = 7)
    private String maHoaDon;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "loai_don", nullable = false)
    private Boolean loaiDon = false;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "phi_van_chuyen", nullable = false, precision = 18, scale = 2)
    private BigDecimal phiVanChuyen;

    @NotNull
    @Column(name = "tong_tien", nullable = false, precision = 18, scale = 2)
    private BigDecimal tongTien;

    @NotNull
    @Column(name = "tong_tien_sau_giam", nullable = false, precision = 18, scale = 2)
    private BigDecimal tongTienSauGiam;

    @ColumnDefault("CONVERT([decimal](18,2),[tong_tien]-[tong_tien_sau_giam])")
    @Column(name = "tong_tien_giam", precision = 18, scale = 2)
    private BigDecimal tongTienGiam;

    @Size(max = 255)
    @NotNull
    @Nationalized
    @Column(name = "ten_khach_hang", nullable = false)
    private String tenKhachHang;

    @Size(max = 255)
    @NotNull
    @Nationalized
    @Column(name = "dia_chi_khach_hang", nullable = false)
    private String diaChiKhachHang;

    @Size(max = 12)
    @NotNull
    @Column(name = "so_dien_thoai_khach_hang", nullable = false, length = 12)
    private String soDienThoaiKhachHang;

    @Size(max = 255)
    @Column(name = "email_khach_hang")
    private String emailKhachHang;

    @Size(max = 50)
    @NotNull
    @Nationalized
    @ColumnDefault("N'tao_moi'")
    @Column(name = "trang_thai_hien_tai", nullable = false, length = 50)
    private String trangThaiHienTai;

    @NotNull
    @ColumnDefault("sysdatetime()")
    @Column(name = "ngay_tao", nullable = false)
    private Instant ngayTao;

    @Column(name = "ngay_thanh_toan")
    private Instant ngayThanhToan;

    @Size(max = 255)
    @Nationalized
    @Column(name = "ghi_chu")
    private String ghiChu;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "xoa_mem", nullable = false)
    private Boolean xoaMem = false;

    @Column(name = "nguoi_tao")
    private Integer nguoiTao;

    @Column(name = "ngay_cap_nhat")
    private Instant ngayCapNhat;

    @Column(name = "nguoi_cap_nhat")
    private Integer nguoiCapNhat;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_khach_hang")
    private KhachHang idKhachHang;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_nhan_vien")
    private NhanVien idNhanVien;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_phieu_giam_gia")
    private PhieuGiamGia idPhieuGiamGia;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_phieu_giam_gia_ca_nhan")
    private PhieuGiamGiaCaNhan idPhieuGiamGiaCaNhan;

}