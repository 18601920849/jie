package cn.com.zhanghai.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;
import javax.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 批量删除基础数据入参对象
 *
 * @author surface
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "批量删除基础数据入参对象")
public class BatchDeleteDTO {

    /**
     * ID列表
     */
    @NotEmpty(message = "ID列表不能为空")
    @ApiModelProperty(value = "ID列表")
    private List<Long> ids;
}