package cn.com.zhanghai.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.math.BigDecimal;
import java.util.Date;
import javax.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 基础数据传输对象
 *
 * @author surface
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "基础数据传输对象")
public class BaseDataDTO {

    /**
     * 主键ID
     */
    @ApiModelProperty(value = "主键ID")
    private Long id;

    /**
     * 日期
     */
    @NotNull(message = "日期不能为空")
    @ApiModelProperty(value = "日期")
    private Date date;

    /**
     * 摘要
     */
    @ApiModelProperty(value = "摘要")
    private String summary;

    /**
     * 发货地点
     */
    @ApiModelProperty(value = "发货地点")
    private String departureLocation;

    /**
     * 收货地点
     */
    @ApiModelProperty(value = "收货地点")
    private String arrivalLocation;

    /**
     * 数量
     */
    @ApiModelProperty(value = "数量")
    private BigDecimal quantity;

    /**
     * 单位
     */
    @ApiModelProperty(value = "单位")
    private String unit;

    /**
     * 单价
     */
    @ApiModelProperty(value = "单价")
    private BigDecimal unitPrice;

    /**
     * 运费
     */
    @ApiModelProperty(value = "运费")
    private BigDecimal freight;

    /**
     * 司机姓名
     */
    @ApiModelProperty(value = "司机姓名")
    private String driverName;

    /**
     * 收支类型
     */
    @ApiModelProperty(value = "收支类型")
    private String incomeType;

    /**
     * 车牌
     */
    @ApiModelProperty(value = "车牌")
    private String licensePlate;

    /**
     * 成本单价
     */
    @ApiModelProperty(value = "成本单价")
    private BigDecimal costUnitPrice;

    /**
     * 成本
     */
    @ApiModelProperty(value = "成本")
    private BigDecimal cost;

    /**
     * 毛利
     */
    @ApiModelProperty(value = "毛利")
    private BigDecimal grossProfit;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注")
    private String remark;

    /**
     * 创建人
     */
    @ApiModelProperty(value = "创建人")
    private String createBy;

    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    /**
     * 修改人
     */
    @ApiModelProperty(value = "修改人")
    private String updateBy;

    /**
     * 修改时间
     */
    @ApiModelProperty(value = "修改时间")
    private Date updateTime;
}