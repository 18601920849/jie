package cn.com.zhanghai.service.impl;

import cn.com.zhanghai.common.RestResult;
import cn.com.zhanghai.domain.BaseDataDO;
import cn.com.zhanghai.dto.*;
import cn.com.zhanghai.dto.IncomeExpenseSummaryDTO;
import cn.com.zhanghai.dto.LocationComparisonDTO;
import cn.com.zhanghai.dto.StatisticQueryDTO;
import cn.com.zhanghai.dto.TransportAnalysisDTO;
import cn.com.zhanghai.repository.BaseDataRepository;
import cn.com.zhanghai.service.StatisticsService;
import java.math.BigDecimal;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 统计服务实现类
 *
 * @author surface
 */
@Service
public class StatisticsServiceImpl implements StatisticsService {

    @Autowired
    private BaseDataRepository baseDataRepository;

    /**
     * 按时间段统计收入支出总额
     *
     * @param query 查询参数
     * @return 统计结果
     */
    @Override
    public RestResult<IncomeExpenseSummaryDTO> getIncomeExpenseSummary(StatisticQueryDTO query) {
        try {
            // 验证日期合法性
            if (query.getStartDate().after(query.getEndDate())) {
                return new RestResult<>("000001", "开始日期不能晚于结束日期");
            }

            // 查询指定日期范围内的所有记录
            List<BaseDataDO> dataList = baseDataRepository.findByDateBetween(
                    query.getStartDate(), query.getEndDate());

            // 初始化合计金额
            BigDecimal totalIncome = BigDecimal.ZERO;
            BigDecimal totalExpense = BigDecimal.ZERO;

            // 计算收入与支出总额
            for (BaseDataDO data : dataList) {
                if ("收入".equals(data.getIncomeType())) {
                    totalIncome = totalIncome.add(data.getFreight());
                } else if ("支出".equals(data.getIncomeType())) {
                    totalExpense = totalExpense.add(data.getCost());
                }
            }

            // 构建返回对象
            IncomeExpenseSummaryDTO result = new IncomeExpenseSummaryDTO();
            result.setTotalIncome(totalIncome);
            result.setTotalExpense(totalExpense);

            return new RestResult<>("000000", "调用成功", result);
        } catch (Exception e) {
            return new RestResult<>("000001", "系统异常：" + e.getMessage());
        }
    }

    /**
     * 按司机统计运输次数及费用分布
     *
     * @param query 查询参数
     * @return 统计结果
     */
    @Override
    public RestResult<List<TransportAnalysisDTO>> getTransportByDriver(StatisticQueryDTO query) {
        try {
            // 验证日期合法性
            if (query.getStartDate().after(query.getEndDate())) {
                return new RestResult<>("000001", "开始日期不能晚于结束日期");
            }

            // 查询符合条件的基础数据
            List<BaseDataDO> dataList = baseDataRepository.findByDateAndDriver(
                    query.getStartDate(),
                    query.getEndDate(),
                    query.getDriverName()
            );

            // 使用Map进行分组统计
            Map<String, TransportAnalysisDTO> resultMap = new HashMap<>();

            for (BaseDataDO data : dataList) {
                String driverName = data.getDriverName();

                // 如果没有司机名，则跳过该条目
                if (driverName == null || driverName.trim().isEmpty()) {
                    continue;
                }

                TransportAnalysisDTO analysis = resultMap.computeIfAbsent(driverName, k -> {
                    TransportAnalysisDTO item = new TransportAnalysisDTO();
                    item.setName(k);
                    item.setTransportCount(0);
                    item.setTotalFreight(BigDecimal.ZERO);
                    item.setTotalCost(BigDecimal.ZERO);
                    item.setTotalGrossProfit(BigDecimal.ZERO);
                    return item;
                });

                analysis.setTransportCount(analysis.getTransportCount() + 1);
                analysis.setTotalFreight(analysis.getTotalFreight().add(data.getFreight()));
                analysis.setTotalCost(analysis.getTotalCost().add(data.getCost()));
                analysis.setTotalGrossProfit(analysis.getTotalGrossProfit().add(data.getGrossProfit()));
            }

            return new RestResult<>("000000", "调用成功", new ArrayList<>(resultMap.values()));
        } catch (Exception e) {
            return new RestResult<>("000001", "系统异常：" + e.getMessage());
        }
    }

    /**
     * 按车牌号统计运输次数及费用分布
     *
     * @param query 查询参数
     * @return 统计结果
     */
    @Override
    public RestResult<List<TransportAnalysisDTO>> getTransportByLicensePlate(StatisticQueryDTO query) {
        try {
            // 验证日期合法性
            if (query.getStartDate().after(query.getEndDate())) {
                return new RestResult<>("000001", "开始日期不能晚于结束日期");
            }

            // 查询符合条件的基础数据
            List<BaseDataDO> dataList = baseDataRepository.findByDateAndLicensePlate(
                    query.getStartDate(),
                    query.getEndDate(),
                    query.getLicensePlate()
            );

            // 使用Map进行分组统计
            Map<String, TransportAnalysisDTO> resultMap = new HashMap<>();

            for (BaseDataDO data : dataList) {
                String licensePlate = data.getLicensePlate();

                // 如果没有车牌号，则跳过该条目
                if (licensePlate == null || licensePlate.trim().isEmpty()) {
                    continue;
                }

                TransportAnalysisDTO analysis = resultMap.computeIfAbsent(licensePlate, k -> {
                    TransportAnalysisDTO item = new TransportAnalysisDTO();
                    item.setName(k);
                    item.setTransportCount(0);
                    item.setTotalFreight(BigDecimal.ZERO);
                    item.setTotalCost(BigDecimal.ZERO);
                    item.setTotalGrossProfit(BigDecimal.ZERO);
                    return item;
                });

                analysis.setTransportCount(analysis.getTransportCount() + 1);
                analysis.setTotalFreight(analysis.getTotalFreight().add(data.getFreight()));
                analysis.setTotalCost(analysis.getTotalCost().add(data.getCost()));
                analysis.setTotalGrossProfit(analysis.getTotalGrossProfit().add(data.getGrossProfit()));
            }

            return new RestResult<>("000000", "调用成功", new ArrayList<>(resultMap.values()));
        } catch (Exception e) {
            return new RestResult<>("000001", "系统异常：" + e.getMessage());
        }
    }

    /**
     * 各地区间物流量对比分析
     *
     * @param query 查询参数
     * @return 统计结果
     */
    @Override
    public RestResult<LocationComparisonDTO> getLocationComparison(StatisticQueryDTO query) {
        try {
            // 验证日期合法性
            if (query.getStartDate().after(query.getEndDate())) {
                return new RestResult<>("000001", "开始日期不能晚于结束日期");
            }

            // 查询指定日期范围内的所有记录
            List<BaseDataDO> dataList = baseDataRepository.findByDateBetween(
                    query.getStartDate(), query.getEndDate());

            // 统计发货地和收货地的分布情况
            Map<String, Integer> departureMap = new HashMap<>();
            Map<String, Integer> arrivalMap = new HashMap<>();

            for (BaseDataDO data : dataList) {
                String departure = data.getDepartureLocation();
                String arrival = data.getArrivalLocation();

                if (departure != null && !departure.isEmpty()) {
                    departureMap.put(departure, departureMap.getOrDefault(departure, 0) + 1);
                }

                if (arrival != null && !arrival.isEmpty()) {
                    arrivalMap.put(arrival, arrivalMap.getOrDefault(arrival, 0) + 1);
                }
            }

            // 构建返回对象
            LocationComparisonDTO result = new LocationComparisonDTO();
            result.setDepartureDistribution(departureMap);
            result.setArrivalDistribution(arrivalMap);

            return new RestResult<>("000000", "调用成功", result);
        } catch (Exception e) {
            return new RestResult<>("000001", "系统异常：" + e.getMessage());
        }
    }
}