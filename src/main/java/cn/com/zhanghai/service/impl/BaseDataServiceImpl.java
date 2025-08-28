package cn.com.zhanghai.service.impl;

import cn.com.zhanghai.common.RestResult;
import cn.com.zhanghai.domain.BaseDataDO;
import cn.com.zhanghai.dto.BaseDataDTO;
import cn.com.zhanghai.dto.BaseDataQueryDTO;
import cn.com.zhanghai.dto.BatchDeleteDTO;
import cn.com.zhanghai.repository.BaseDataMapper;
import cn.com.zhanghai.service.BaseDataService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

/**
 * 基础数据服务实现类
 *
 * @author surface
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class BaseDataServiceImpl implements BaseDataService {

    private final BaseDataMapper baseDataMapper;

    @Override
    public RestResult<Boolean> addBaseData(BaseDataDTO baseDataDTO) {
        try {
            BaseDataDO baseDataDO = new BaseDataDO();
            // 将DTO转换为DO并设置必要字段
            baseDataDO.setDate(baseDataDTO.getDate());
            baseDataDO.setSummary(baseDataDTO.getSummary());
            baseDataDO.setDepartureLocation(baseDataDTO.getDepartureLocation());
            baseDataDO.setArrivalLocation(baseDataDTO.getArrivalLocation());
            baseDataDO.setQuantity(baseDataDTO.getQuantity());
            baseDataDO.setUnit(baseDataDTO.getUnit());
            baseDataDO.setUnitPrice(baseDataDTO.getUnitPrice());
            baseDataDO.setFreight(baseDataDTO.getFreight());
            baseDataDO.setDriverName(baseDataDTO.getDriverName());
            baseDataDO.setIncomeType(baseDataDTO.getIncomeType());
            baseDataDO.setLicensePlate(baseDataDTO.getLicensePlate());
            baseDataDO.setCostUnitPrice(baseDataDTO.getCostUnitPrice());
            baseDataDO.setCost(baseDataDTO.getCost());
            baseDataDO.setGrossProfit(baseDataDTO.getGrossProfit());
            baseDataDO.setRemark(baseDataDTO.getRemark());
            baseDataDO.setCreateBy(baseDataDTO.getCreateBy());
            baseDataDO.setCreateTime(baseDataDTO.getCreateTime());
            baseDataDO.setUpdateBy(baseDataDTO.getUpdateBy());
            baseDataDO.setUpdateTime(baseDataDTO.getUpdateTime());
            int result = baseDataMapper.insert(baseDataDO);
            if (result > 0) {
                return new RestResult<>("000000", "调用成功", true);
            } else {
                return new RestResult<>("000001", "调用失败", false);
            }
        } catch (Exception e) {
            log.error("新增基础数据出错：{}", e.getMessage(), e);
            return new RestResult<>("000001", "调用失败", false);
        }
    }

    @Override
    public RestResult<Boolean> deleteBaseData(BaseDataQueryDTO queryDTO) {
        try {
            Long id = queryDTO.getId();
            BaseDataDO baseDataDO = baseDataMapper.selectById(id);
            if (baseDataDO == null) {
                return new RestResult<>("000001", "调用失败", false);
            }
            int result = baseDataMapper.deleteById(id);
            if (result > 0) {
                return new RestResult<>("000000", "调用成功", true);
            } else {
                return new RestResult<>("000001", "调用失败", false);
            }
        } catch (Exception e) {
            log.error("删除基础数据出错：{}", e.getMessage(), e);
            return new RestResult<>("000001", "调用失败", false);
        }
    }

    @Override
    public RestResult<Boolean> updateBaseData(BaseDataDTO baseDataDTO) {
        try {
            Long id = baseDataDTO.getId();
            BaseDataDO existingRecord = baseDataMapper.selectById(id);
            if (existingRecord == null) {
                return new RestResult<>("000001", "调用失败", false);
            }
            BaseDataDO updatedRecord = new BaseDataDO();
            updatedRecord.setId(id);
            updatedRecord.setDate(baseDataDTO.getDate());
            updatedRecord.setSummary(baseDataDTO.getSummary());
            updatedRecord.setDepartureLocation(baseDataDTO.getDepartureLocation());
            updatedRecord.setArrivalLocation(baseDataDTO.getArrivalLocation());
            updatedRecord.setQuantity(baseDataDTO.getQuantity());
            updatedRecord.setUnit(baseDataDTO.getUnit());
            updatedRecord.setUnitPrice(baseDataDTO.getUnitPrice());
            updatedRecord.setFreight(baseDataDTO.getFreight());
            updatedRecord.setDriverName(baseDataDTO.getDriverName());
            updatedRecord.setIncomeType(baseDataDTO.getIncomeType());
            updatedRecord.setLicensePlate(baseDataDTO.getLicensePlate());
            updatedRecord.setCostUnitPrice(baseDataDTO.getCostUnitPrice());
            updatedRecord.setCost(baseDataDTO.getCost());
            updatedRecord.setGrossProfit(baseDataDTO.getGrossProfit());
            updatedRecord.setRemark(baseDataDTO.getRemark());
            updatedRecord.setUpdateBy(baseDataDTO.getUpdateBy());
            updatedRecord.setUpdateTime(baseDataDTO.getUpdateTime());
            int result = baseDataMapper.updateById(updatedRecord);
            if (result > 0) {
                return new RestResult<>("000000", "调用成功", true);
            } else {
                return new RestResult<>("000001", "调用失败", false);
            }
        } catch (Exception e) {
            log.error("更新基础数据出错：{}", e.getMessage(), e);
            return new RestResult<>("000001", "调用失败", false);
        }
    }

    @Override
    public RestResult<BaseDataDO> getBaseDataDetail(BaseDataQueryDTO queryDTO) {
        try {
            Long id = queryDTO.getId();
            BaseDataDO baseDataDO = baseDataMapper.selectById(id);
            if (baseDataDO != null) {
                return new RestResult<>("000000", "调用成功", baseDataDO);
            } else {
                return new RestResult<>("000001", "调用失败", null);
            }
        } catch (Exception e) {
            log.error("获取基础数据详情出错：{}", e.getMessage(), e);
            return new RestResult<>("000001", "调用失败", null);
        }
    }

    @Override
    public RestResult<Boolean> batchDeleteBaseData(BatchDeleteDTO batchDeleteDTO) {
        try {
            List<Long> ids = batchDeleteDTO.getIds();
            QueryWrapper<BaseDataDO> wrapper = new QueryWrapper<>();
            wrapper.in("id", ids);
            int result = baseDataMapper.delete(wrapper);
            if (result >= 0) {
                return new RestResult<>("000000", "调用成功", true);
            } else {
                return new RestResult<>("000001", "调用失败", false);
            }
        } catch (Exception e) {
            log.error("批量删除基础数据出错：{}", e.getMessage(), e);
            return new RestResult<>("000001", "调用失败", false);
        }
    }

    @Override
    public Page<BaseDataDO> listPage(BaseDataQueryDTO queryDTO, Page<BaseDataDO> page) {
        QueryWrapper<BaseDataDO> wrapper = buildQueryWrapper(queryDTO);
        return this.page(page, wrapper);
    }

    @Override
    public List<BaseDataDO> list(BaseDataQueryDTO queryDTO) {
        QueryWrapper<BaseDataDO> wrapper = buildQueryWrapper(queryDTO);
        return this.list(wrapper);
    }

    /**
     * 构建查询条件包装器
     *
     * @param queryDTO 查询参数
     * @return 查询条件包装器
     */
    private QueryWrapper<BaseDataDO> buildQueryWrapper(BaseDataQueryDTO queryDTO) {
        QueryWrapper<BaseDataDO> wrapper = new QueryWrapper<>();
        // 动态构建查询条件
        if (queryDTO.getDate() != null) {
            wrapper.eq("date", queryDTO.getDate());
        }
        if (queryDTO.getSummary() != null && !queryDTO.getSummary().isEmpty()) {
            wrapper.like("summary", queryDTO.getSummary());
        }
        if (queryDTO.getDepartureLocation() != null && !queryDTO.getDepartureLocation().isEmpty()) {
            wrapper.like("departure_location", queryDTO.getDepartureLocation());
        }
        if (queryDTO.getArrivalLocation() != null && !queryDTO.getArrivalLocation().isEmpty()) {
            wrapper.like("arrival_location", queryDTO.getArrivalLocation());
        }
        if (queryDTO.getDriverName() != null && !queryDTO.getDriverName().isEmpty()) {
            wrapper.like("driver_name", queryDTO.getDriverName());
        }
        if (queryDTO.getIncomeType() != null && !queryDTO.getIncomeType().isEmpty()) {
            wrapper.eq("income_type", queryDTO.getIncomeType());
        }
        if (queryDTO.getLicensePlate() != null && !queryDTO.getLicensePlate().isEmpty()) {
            wrapper.like("license_plate", queryDTO.getLicensePlate());
        }
        return wrapper;
    }
}
