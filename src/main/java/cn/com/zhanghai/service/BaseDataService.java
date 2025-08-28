package cn.com.zhanghai.service;

import cn.com.zhanghai.common.RestResult;
import cn.com.zhanghai.domain.BaseDataDO;
import cn.com.zhanghai.dto.BaseDataDTO;
import cn.com.zhanghai.dto.BaseDataQueryDTO;
import cn.com.zhanghai.dto.BatchDeleteDTO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import java.util.List;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 基础数据服务接口
 *
 * @author surface
 */
public interface BaseDataService {

    /**
     * 新增基础数据
     *
     * @param baseDataDTO 基础数据信息
     * @return 结果
     */
    RestResult<Boolean> addBaseData(BaseDataDTO baseDataDTO);

    /**
     * 删除基础数据
     *
     * @param queryDTO 查询条件
     * @return 结果
     */
    RestResult<Boolean> deleteBaseData(BaseDataQueryDTO queryDTO);

    /**
     * 更新基础数据
     *
     * @param baseDataDTO 基础数据信息
     * @return 结果
     */
    RestResult<Boolean> updateBaseData(BaseDataDTO baseDataDTO);

    /**
     * 获取基础数据详情
     *
     * @param queryDTO 查询条件
     * @return 结果
     */
    RestResult<BaseDataDO> getBaseDataDetail(BaseDataQueryDTO queryDTO);

    /**
     * 批量删除基础数据
     *
     * @param batchDeleteDTO 批量删除参数
     * @return 结果
     */
    RestResult<Boolean> batchDeleteBaseData(BatchDeleteDTO batchDeleteDTO);

    /**
     * 根据条件分页查询基础数据列表
     *
     * @param queryDTO 查询参数
     * @param page 分页信息
     * @return 基础数据列表
     */
    Page<BaseDataDO> listPage(BaseDataQueryDTO queryDTO, Page<BaseDataDO> page);

    /**
     * 根据条件查询基础数据列表
     *
     * @param queryDTO 查询参数
     * @return 基础数据列表
     */
    List<BaseDataDO> list(BaseDataQueryDTO queryDTO);
}
