package cn.com.zhanghai.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.Map;
import lombok.Data;

/**
 * 地区对比分析 DTO
 *
 * @author surface
 */
@Data
@ApiModel(description = "地区对比分析结果")
public class LocationComparisonDTO {

    /**
     * 发货地分布
     */
    @ApiModelProperty(value = "发货地分布")
    private Map<String, Integer> departureDistribution;

    /**
     * 收货地分布
     */
    @ApiModelProperty(value = "收货地分布")
    private Map<String, Integer> arrivalDistribution;
}