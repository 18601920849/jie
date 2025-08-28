package cn.com.zhanghai.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.math.BigDecimal;
import lombok.Data;

/**
 * 运输分析 DTO
 *
 * @author surface
 */
@Data
@ApiModel(description = "运输分析结果")
public class TransportAnalysisDTO {

    /**
     * 司机名称或车牌号
     */
    @ApiModelProperty(value = "司机名称或车牌号")
    private String name;

    /**
     * 运输次数
     */
    @ApiModelProperty(value = "运输次数")
    private Integer transportCount;

    /**
     * 运费总额
     */
    @ApiModelProperty(value = "运费总额")
    private BigDecimal totalFreight;

    /**
     * 成本总额
     */
    @ApiModelProperty(value = "成本总额")
    private BigDecimal totalCost;

    /**
     * 毛利总额
     */
    @ApiModelProperty(value = "毛利总额")
    private BigDecimal totalGrossProfit;
}