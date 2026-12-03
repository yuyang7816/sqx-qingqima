package com.sqx.modules.information.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.information.entity.Information;


public interface InformationService extends IService<Information> {

    Result insertInformation(Information information);

    Result deleteInformationById(String ids);

    Result updateInformation(Information information);

    Result selectInformationList(Integer page, Integer limit, String phone, Long classifyId, String search, Long userId, Integer status ,String province,String city,String district);

    Result selectInformationDetails(Long id, String longitude, String latitude, Long userId);

    Result selectInformationListByHistory(Integer page, Integer limit, Long userId);

    Result updateInformationContactNum(Long id);

    Result auditInformation(String ids, String content, Integer status);

    Result updateInformationStatus(Long id);

    Result updateInformationActivityStatus(Long id,Integer status);


    Result updateInformationActiveState(Long id);
}
