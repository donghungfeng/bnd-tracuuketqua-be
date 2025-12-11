package com.bnd.tracuu.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "dangky")
public class DangKy {

    @Id
    @Column(name = "makcb")
    private Long makcb;          // khóa chính (giả sử dùng makcb)

    @Column(name = "mabn")
    private String mabn;

    @Column(name = "ngaydk")
    private LocalDateTime ngaydk;

    @Column(name = "hoten")
    private String hoten;

    @Column(name = "ngaysinh")
    private LocalDateTime ngaysinh;

    @Column(name = "maphai")
    private Integer maphai;

    @Column(name = "madantoc")
    private Integer madantoc;

    @Column(name = "maquoctich")
    private Integer maquoctich;

    @Column(name = "manghenghiep")
    private Integer manghenghiep;

    @Column(name = "dienthoai")
    private String dienthoai;

    @Column(name = "socmnd")
    private String socmnd;

    @Column(name = "tuoi")
    private String tuoi;

    @Column(name = "sonha")
    private String sonha;

    @Column(name = "thonpho")
    private String thonpho;

    @Column(name = "madoituong")
    private String madoituong;

    @Column(name = "makk")
    private Integer makk;

    @Column(name = "maphong")
    private Integer maphong;

    @Column(name = "matt")
    private String matt;        // để join dmtinhthanh

    @Column(name = "mapx")
    private String mapx;        // để join dmphuongxa
}
