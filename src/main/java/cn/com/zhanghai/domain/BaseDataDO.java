package cn.com.zhanghai.domain;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.math.BigDecimal;
import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 基础数据实体类
 *
 * @author surface
 */
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "基础数据实体")
@TableName("base_data")
@Data
public class BaseDataDO {

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 日期
     */
    private Date date;

    /**
     * 摘要
     */
    private String summary;

    /**
     * 发货地点
     */
    private String departureLocation;

    /**
     * 收货地点
     */
    private String arrivalLocation;

    /**
     * 数量
     */
    private BigDecimal quantity;

    /**
     * 单位
     */
    private String unit;

    /**
     * 单价
     */
    private BigDecimal unitPrice;

    /**
     * 运费
     */
    private BigDecimal freight;

    /**
     * 司机姓名
     */
    private String driverName;

    /**
     * 收支类型
     */
    private String incomeType;

    /**
     * 车牌
     */
    private String licensePlate;

    /**
     * 成本单价
     */
    private BigDecimal costUnitPrice;

    /**
     * 成本
     */
    private BigDecimal cost;

    /**
     * 毛利
     */
    private BigDecimal grossProfit;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建人
     */
    private String createBy;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 修改人
     */
    private String updateBy;

    /**
     * 修改时间
     */
    private Date updateTime;
}
