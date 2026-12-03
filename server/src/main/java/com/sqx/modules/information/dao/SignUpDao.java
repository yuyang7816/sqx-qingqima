package com.sqx.modules.information.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.information.entity.SignUp;
import com.sqx.modules.information.vo.SignVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface SignUpDao extends BaseMapper<SignUp> {

    IPage<Map<String,Object>> selectSignList(Page<Map<String,Object>> pages, @Param("nickName") String nickName,@Param("phone") String phone,
                                             @Param("userId") Long userId,@Param("status") Integer status,@Param("informationId") Long informationId,
                                             @Param("integralStatus") Integer integralStatus,@Param("startTime")String startTime,@Param("endTime") String endTime);

    Integer deleteInformationById(String[] ids);

    SignVo selectSignById(Long id);

    SignUp selectByUserId(@Param("userId") Long userId,@Param("informationId") Long informationId );

    Integer updateSignIntegralById(Map<String, Object> map);

    List<SignUp> selectUserIdByids(Map<String, Object> map1);

    Integer selectSignUpCountByInformationId(@Param("informationId") Long informationId );

    int updateStatusByInformationId(@Param("informationId") Long informationId);

}
