package com.bnd.tracuu.controller;

import com.bnd.tracuu.model.dto.BaseResponse;
import com.bnd.tracuu.model.dto.DangKyInfo;
import com.bnd.tracuu.model.dto.KetQuaClsInfo;
import com.bnd.tracuu.repository.DangKyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/dangky")
@RequiredArgsConstructor
public class DangKyController {

    private final DangKyRepository dangKyRepository;

    @GetMapping("/search")
    public BaseResponse<DangKyInfo> search(@RequestParam Long makcb,
                                           @RequestParam String keyword) {

        Object result = dangKyRepository.searchRaw(makcb, keyword);
        if (result == null) {
            return BaseResponse.<DangKyInfo>builder()
                    .code(1)
                    .message("Không tìm thấy dữ liệu")
                    .result(null)
                    .build();
        }

        Object[] row = (Object[]) result;

        DangKyInfo info = new DangKyInfo(
                (String) row[0],                              // mabn
                Long.valueOf(row[1].toString()),              // makcb
                (LocalDateTime) row[2],                       // ngaydk
                (String) row[3],                              // hoten
                (LocalDateTime) row[4],                           // ngaysinh
                Integer.valueOf(row[5].toString()),           // maphai
                Integer.valueOf(row[6].toString()),           // madantoc
                Integer.valueOf(row[7].toString()),           // maquoctich
                Integer.valueOf(row[8].toString()),           // manghenghiep
                (String) row[9],                              // dienthoai
                (String) row[10],                             // socmnd
                (String) row[11],                             // tuoi ("32 tuổi")
                (String) row[12],                             // sonha
                (String) row[13],                             // thonpho
                (String) row[14],                             // tentinh
                (String) row[15],                             // tenxa
                (String) row[16],                             // madoituong
                Integer.valueOf(row[17].toString()),          // makk
                Integer.valueOf(row[18].toString())           // maphong
        );

        return BaseResponse.<DangKyInfo>builder()
                .code(0)
                .message("Thành công")
                .result(info)
                .build();
    }


    @GetMapping("/cls")
    public BaseResponse<java.util.List<KetQuaClsInfo>> getKetQuaCls(
            @RequestParam Long makcb) {

        java.util.List<Object[]> rows = dangKyRepository.findKetQuaCls(makcb);
        java.util.List<KetQuaClsInfo> list = new java.util.ArrayList<>();

        for (Object[] r : rows) {
            KetQuaClsInfo kq = new KetQuaClsInfo(
                    r[0] == null ? null : Integer.valueOf(r[0].toString()),  // mahh
                    (String) r[1],                                           // tendichvu
                    (String) r[2],                                           // tenchiso
                    (String) r[3],                                           // ketluan
                    (String) r[4],                                           // docketqua
                    (String) r[5],                                           // UrlPdf
                    (String) r[6],                                           // daigiatri
                    (String) r[7],                                           // daigiatriNu
                    (String) r[8],                                           // ghminnam
                    (String) r[9],                                           // ghmaxnam
                    (String) r[10],                                          // ghminnu
                    (String) r[11]                                           // ghmaxnu
            );
            list.add(kq);
        }

        return BaseResponse.<java.util.List<KetQuaClsInfo>>builder()
                .code(0)
                .message("Thành công")
                .result(list)
                .build();
    }
}
