package cn.com.zhanghai.repository;

import cn.com.zhanghai.domain.BaseDataDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 基础数据Mapper接口
 *
 * @author surface
 */
@Mapper
public interface BaseDataMapper extends BaseMapper<BaseDataDO> {
}
