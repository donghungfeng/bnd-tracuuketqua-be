package com.bnd.tracuu.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DangKyInfo {
    private String mabn;
    private Long   makcb;
    private LocalDateTime ngaydk;
    private String hoten;
    private LocalDateTime ngaysinh;
    private Integer maphai;
    private Integer madantoc;
    private Integer maquoctich;
    private Integer manghenghiep;
    private String  dienthoai;
    private String  socmnd;
    private String  tuoi;
    private String  sonha;
    private String  thonpho;
    private String  tentinh;
    private String  tenxa;
    private String tendoituong;
    private Integer makk;
    private Integer maphong;
}
