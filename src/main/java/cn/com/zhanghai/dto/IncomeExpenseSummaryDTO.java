package cn.com.zhanghai.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.math.BigDecimal;
import lombok.Data;

/**
 * 收入支出汇总 DTO
 *
 * @author surface
 */
@Data
@ApiModel(description = "收入支出汇总")
public class IncomeExpenseSummaryDTO {

    /**
     * 总收入
     */
    @ApiModelProperty(value = "总收入")
    private BigDecimal totalIncome;

    /**
     * 总支出
     */
    @ApiModelProperty(value = "总支出")
    private BigDecimal totalExpense;
}