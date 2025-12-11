package com.bnd.tracuu.repository;

import com.bnd.tracuu.model.entity.DangKy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface DangKyRepository extends JpaRepository<DangKy, Long> {

    @Query(value =
        "SELECT dk.mabn, dk.makcb, dk.ngaydk, dk.hoten, dk.ngaysinh, dk.maphai," +
        "       dk.madantoc, dk.maquoctich, dk.manghenghiep, dk.dienthoai, dk.socmnd, dk.tuoi," +
        "       dk.sonha, dk.thonpho, tt.tentinh, px.tenxa, dt.tendoituong, dk.makk, dk.maphong " +
        "FROM   dangky dk " +
        "JOIN   dmtinhthanh tt ON dk.matt = tt.matt " +
        "JOIN   dmphuongxa  px ON dk.mapx = px.mapx " +
        "JOIN   dmdoituong  dt ON dk.madoituong = dt.madoituong " +
        "WHERE  dk.makcb = :makcb " +
        "  AND (dk.dienthoai = :keyword OR dk.socmnd = :keyword OR dk.mabn = :keyword)",
        nativeQuery = true)
    Object searchRaw(@Param("makcb") Long makcb,
                   @Param("keyword") String keyword);


    @Query(value =
        "SELECT cls.mahh, dv.tendichvu, cs.tenchiso, cls.ketluan, cls.docketqua, cls.UrlPdf," +
        "       cs.daigiatri, cs.daigiatriNu, cs.ghminnam, cs.ghmaxnam, cs.ghminnu, cs.ghmaxnu " +
        "FROM   ketquacls cls " +
        "JOIN   dmdichvu dv ON cls.mahh = dv.mahh " +
        "LEFT JOIN dmchiso cs ON cls.macs = cs.machiso " +
        "WHERE  cls.makcb = :makcb ORDER by cls.mahh,cls.macs",
        nativeQuery = true)
    java.util.List<Object[]> findKetQuaCls(@org.springframework.data.repository.query.Param("makcb") Long makcb);

}
