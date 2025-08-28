package cn.com.zhanghai.service;

import cn.com.zhanghai.common.RestResult;
import cn.com.zhanghai.dto.*;
import cn.com.zhanghai.dto.IncomeExpenseSummaryDTO;
import cn.com.zhanghai.dto.LocationComparisonDTO;
import cn.com.zhanghai.dto.StatisticQueryDTO;
import cn.com.zhanghai.dto.TransportAnalysisDTO;
import java.util.List;

/**
 * 统计服务接口
 *
 * @author surface
 */
public interface StatisticsService {

    /**
     * 按时间段统计收入支出总额
     *
     * @param query 查询参数
     * @return 统计结果
     */
    RestResult<IncomeExpenseSummaryDTO> getIncomeExpenseSummary(StatisticQueryDTO query);

    /**
     * 按司机统计运输次数及费用分布
     *
     * @param query 查询参数
     * @return 统计结果
     */
    RestResult<List<TransportAnalysisDTO>> getTransportByDriver(StatisticQueryDTO query);

    /**
     * 按车牌号统计运输次数及费用分布
     *
     * @param query 查询参数
     * @return 统计结果
     */
    RestResult<List<TransportAnalysisDTO>> getTransportByLicensePlate(StatisticQueryDTO query);

    /**
     * 各地区间物流量对比分析
     *
     * @param query 查询参数
     * @return 统计结果
     */
    RestResult<LocationComparisonDTO> getLocationComparison(StatisticQueryDTO query);
}