package cn.dubl.llm.mentor.know.engine.business.mapper;

import cn.dubl.llm.mentor.know.engine.business.entity.CarOrder;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 车辆订单 Mapper 接口
 */
@Mapper
public interface CarOrderMapper extends BaseMapper<CarOrder> {
}
