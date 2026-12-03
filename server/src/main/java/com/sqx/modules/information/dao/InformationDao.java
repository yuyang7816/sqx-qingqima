package com.sqx.modules.information.dao;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.information.entity.Information;
import com.sqx.modules.information.entity.SignUp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;


/**
 * @author fang
 * @date 2020/8/3
 */
@Mapper
public interface InformationDao extends BaseMapper<Information> {

    IPage<Information> selectInformationList(Page<Information> page, @Param("phone") String phone, @Param("classifyId") Long classifyId, @Param("search") String search, @Param("userId") Long userId, @Param("status") Integer status ,@Param("province") String province,@Param("city") String city,@Param("district") String district);

    Information selectInformationById(@Param("id") Long id,@Param("userId") Long userId);

    IPage<Information> selectInformationListByHistory(Page<Information> page, @Param("userId") Long userId);

    int updateInformationPageView(@Param("id") Long id);

    int updateInformationContactNum(@Param("id") Long id);

    Information selectInformationDetails(@Param("id") Long id,@Param("longitude") String longitude,@Param("latitude")String latitude);

    List<SignUp> selectInformationByStartTime(@Param("time") Date time);

    List<Information> selectInformationByEndTimeTime();


}



