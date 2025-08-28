package cn.com.zhanghai.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.Date;
import javax.validation.constraints.NotNull;
import lombok.Data;

/**
 * 统计查询参数 DTO
 *
 * @author surface
 */
@Data
@ApiModel(description = "统计查询参数")
public class StatisticQueryDTO {

    /**
     * 开始日期
     */
    @NotNull(message = "开始日期不能为空")
    @ApiModelProperty(value = "开始日期", required = true)
    private Date startDate;

    /**
     * 结束日期
     */
    @NotNull(message = "结束日期不能为空")
    @ApiModelProperty(value = "结束日期", required = true)
    private Date endDate;

    /**
     * 司机姓名（可选）
     */
    @ApiModelProperty(value = "司机姓名")
    private String driverName;

    /**
     * 车牌号（可选）
     */
    @ApiModelProperty(value = "车牌号")
    private String licensePlate;
}