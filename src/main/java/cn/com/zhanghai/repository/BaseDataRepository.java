package cn.com.zhanghai.repository;

import cn.com.zhanghai.domain.BaseDataDO;
import java.util.Date;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * 基础数据 Repository 接口
 *
 * @author surface
 */
@Repository
public interface BaseDataRepository extends JpaRepository<BaseDataDO, Long> {

    /**
     * 根据日期范围查找基础数据
     *
     * @param startDate 开始日期
     * @param endDate   结束日期
     * @return 基础数据列表
     */
    @Query("SELECT b FROM BaseDataDO b WHERE b.date BETWEEN :startDate AND :endDate")
    List<BaseDataDO> findByDateBetween(@Param("startDate") Date startDate, @Param("endDate") Date endDate);

    /**
     * 根据日期范围和司机姓名查找基础数据
     *
     * @param startDate   开始日期
     * @param endDate     结束日期
     * @param driverName  司机姓名
     * @return 基础数据列表
     */
    @Query("SELECT b FROM BaseDataDO b WHERE b.date BETWEEN :startDate AND :endDate AND (:driverName IS NULL OR b.driverName = :driverName)")
    List<BaseDataDO> findByDateAndDriver(@Param("startDate") Date startDate,
                                          @Param("endDate") Date endDate,
                                          @Param("driverName") String driverName);

    /**
     * 根据日期范围和车牌号查找基础数据
     *
     * @param startDate   开始日期
     * @param endDate     结束日期
     * @param licensePlate 车牌号
     * @return 基础数据列表
     */
    @Query("SELECT b FROM BaseDataDO b WHERE b.date BETWEEN :startDate AND :endDate AND (:licensePlate IS NULL OR b.licensePlate = :licensePlate)")
    List<BaseDataDO> findByDateAndLicensePlate(@Param("startDate") Date startDate,
                                               @Param("endDate") Date endDate,
                                               @Param("licensePlate") String licensePlate);
}