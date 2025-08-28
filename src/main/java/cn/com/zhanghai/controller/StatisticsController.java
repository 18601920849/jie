package cn.com.zhanghai.controller;

import cn.com.zhanghai.common.RestResult;
import cn.com.zhanghai.dto.StatisticQueryDTO;
import cn.com.zhanghai.dto.TransportAnalysisDTO;
import cn.com.zhanghai.service.StatisticsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import java.util.List;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 统计控制器
 *
 * @author surface
 */
@Api(tags = "统计管理")
@RestController
@RequestMapping("/statistics")
public class StatisticsController {

    @Autowired
    private StatisticsService statisticsService;

    /**
     * 按时间段统计收入支出总额
     *
     * @param query 查询参数
     * @return 统计结果
     */
    @PostMapping("/income-expense-summary")
    @ApiOperation("按时间段统计收入支出总额")
    public RestResult<?> getIncomeExpenseSummary(@RequestBody @Valid StatisticQueryDTO query) {
        return statisticsService.getIncomeExpenseSummary(query);
    }

    /**
     * 按司机统计运输次数及费用分布
     *
     * @param query 查询参数
     * @return 统计结果
     */
    @PostMapping("/transport-by-driver")
    @ApiOperation("按司机统计运输次数及费用分布")
    public RestResult<List<TransportAnalysisDTO>> getTransportByDriver(@RequestBody @Valid StatisticQueryDTO query) {
        return statisticsService.getTransportByDriver(query);
    }

    /**
     * 按车牌号统计运输次数及费用分布
     *
     * @param query 查询参数
     * @return 统计结果
     */
    @PostMapping("/transport-by-license-plate")
    @ApiOperation("按车牌号统计运输次数及费用分布")
    public RestResult<List<TransportAnalysisDTO>> getTransportByLicensePlate(@RequestBody @Valid StatisticQueryDTO query) {
        return statisticsService.getTransportByLicensePlate(query);
    }

    /**
     * 各地区间物流量对比分析
     *
     * @param query 查询参数
     * @return 统计结果
     */
    @PostMapping("/location-comparison")
    @ApiOperation("各地区间物流量对比分析")
    public RestResult<?> getLocationComparison(@RequestBody @Valid StatisticQueryDTO query) {
        return statisticsService.getLocationComparison(query);
    }
}