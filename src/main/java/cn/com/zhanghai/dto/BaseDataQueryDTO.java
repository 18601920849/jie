package cn.com.zhanghai.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import javax.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;

/**
 * 查询基础数据入参对象
 *
 * @author surface
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@ApiModel(description = "基础数据查询参数")
public class BaseDataQueryDTO {

    /**
     * 摘要
     */
    @ApiModelProperty(value = "摘要")
    private String summary;

    /**
     * 日期
     */
    @ApiModelProperty(value = "日期")
    private Date date;

    /**
     * 车牌号
     */
    @ApiModelProperty(value = "车牌号")
    private String licensePlate;

    /**
     * 发货地点
     */
    @ApiModelProperty(value = "发货地点")
    private String departureLocation;

    /**
     * 收支类型
     */
    @ApiModelProperty(value = "收支类型")
    private String incomeType;

    /**
     * 司机姓名
     */
    @ApiModelProperty(value = "司机姓名")
    private String driverName;

    /**
     * 收货地点
     */
    @ApiModelProperty(value = "收货地点")
    private String arrivalLocation;

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空")
    @ApiModelProperty(value = "主键ID")
    private Long id;
}
