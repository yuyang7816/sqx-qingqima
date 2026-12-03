package com.sqx.modules.information.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.information.entity.SignUp;
import com.sqx.modules.utils.excel.ExcelData;


public interface SignUpService  extends IService<SignUp> {

    Result insertSign(SignUp signUp);

    Result updateSignStatus(Long id);

    Result selectSignList(Integer page, Integer limit, String nickName,String phone,Long userId,Integer status,Long informationId,
                          Integer integralStatus,String startTime,String endTime);

    ExcelData excelSignList(String nickName, String phone, Long userId, Integer status, Long informationId, Integer integralStatus,
                            String startTime,String endTime);

    Result deleteInformationById(String ids);

    Result updateSign(SignUp signUp);

    Result selectSignById(Long id);

}
