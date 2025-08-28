package cn.com.zhanghai.controller;

import cn.com.zhanghai.common.RestResult;
import cn.com.zhanghai.domain.BaseDataDO;
import cn.com.zhanghai.dto.BaseDataDTO;
import cn.com.zhanghai.dto.BaseDataQueryDTO;
import cn.com.zhanghai.dto.BatchDeleteDTO;
import cn.com.zhanghai.service.BaseDataService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import javax.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * 基础数据控制器
 *
 * @author surface
 */
@RequiredArgsConstructor
@RestController
@Api("基础数据管理")
@RequestMapping("/base-data")
public class BaseDataController {

    @Autowired
    private BaseDataService baseDataService;

    /**
     * 新增基础数据
     *
     * @param baseDataDTO 基础数据信息
     * @return 结果
     */
    @PostMapping("/add")
    @ApiOperation("新增基础数据")
    public RestResult<Boolean> addBaseData(@Valid @RequestBody BaseDataDTO baseDataDTO) {
        return baseDataService.addBaseData(baseDataDTO);
    }

    /**
     * 删除基础数据
     *
     * @param queryDTO 查询条件
     * @return 结果
     */
    @GetMapping("/delete")
    @ApiOperation("删除基础数据")
    public RestResult<Boolean> deleteBaseData(@Valid BaseDataQueryDTO queryDTO) {
        return baseDataService.deleteBaseData(queryDTO);
    }

    /**
     * 更新基础数据
     *
     * @param baseDataDTO 基础数据信息
     * @return 结果
     */
    @PutMapping("/update")
    @ApiOperation("更新基础数据")
    public RestResult<Boolean> updateBaseData(@Valid @RequestBody BaseDataDTO baseDataDTO) {
        return baseDataService.updateBaseData(baseDataDTO);
    }

    /**
     * 获取基础数据详情
     *
     * @param queryDTO 查询条件
     * @return 结果
     */
    @GetMapping("/detail")
    @ApiOperation("获取基础数据详情")
    public RestResult<BaseDataDO> getBaseDataDetail(@Valid BaseDataQueryDTO queryDTO) {
        return baseDataService.getBaseDataDetail(queryDTO);
    }

    /**
     * 批量删除基础数据
     *
     * @param batchDeleteDTO 批量删除参数
     * @return 结果
     */
    @DeleteMapping("/batchDelete")
    @ApiOperation("批量删除基础数据")
    public RestResult<Boolean> batchDeleteBaseData(@Valid @RequestBody BatchDeleteDTO batchDeleteDTO) {
        return baseDataService.batchDeleteBaseData(batchDeleteDTO);
    }

    /**
     * 分页查询基础数据
     *
     * @param queryDTO 查询参数
     * @param current 当前页码
     * @param size 每页大小
     * @return 分页结果
     */
    @GetMapping("/page")
    @ApiOperation("分页查询基础数据")
    public RestResult<Page<BaseDataDO>> listPage(@Valid BaseDataQueryDTO queryDTO, @RequestParam(defaultValue = "1") Integer current, @RequestParam(defaultValue = "10") Integer size) {
        Page<BaseDataDO> page = new Page<>(current, size);
        Page<BaseDataDO> result = baseDataService.listPage(queryDTO, page);
        return new RestResult<>("000000", "调用成功", result);
    }

    /**
     * 查询基础数据列表
     *
     * @param queryDTO 查询参数
     * @return 基础数据列表
     */
    @PostMapping("/list")
    @ApiOperation("查询基础数据列表")
    public RestResult<List<BaseDataDO>> list(@Valid @RequestBody BaseDataQueryDTO queryDTO) {
        List<BaseDataDO> result = baseDataService.list(queryDTO);
        return new RestResult<>("000000", "调用成功", result);
    }
}
