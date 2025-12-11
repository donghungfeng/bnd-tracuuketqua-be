package com.bnd.tracuu.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class KetQuaClsInfo {
    private Integer mahh;
    private String  tendichvu;
    private String  tenchiso;
    private String  ketluan;
    private String  docketqua;
    private String  urlPdf;
    private String  daigiatri;
    private String  daigiatriNu;
    private String  ghminnam;
    private String  ghmaxnam;
    private String  ghminnu;
    private String  ghmaxnu;
}
