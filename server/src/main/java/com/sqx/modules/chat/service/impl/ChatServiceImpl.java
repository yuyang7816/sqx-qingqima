package com.sqx.modules.chat.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.chat.dao.ChatDao;
import com.sqx.modules.chat.entity.Chat;
import com.sqx.modules.chat.service.ChatService;
import com.sqx.modules.common.service.CommonInfoService;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import org.apache.commons.lang.StringUtils;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

@Slf4j
@Service
public class ChatServiceImpl extends ServiceImpl<ChatDao, Chat> implements ChatService {
    @Autowired
    private UserService userService;
    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private ChatService chatService;

    @Override
    public IPage<Chat> getChatList(Integer page, Integer limit, Chat chat, Integer type) {
        QueryWrapper<Chat> wrapper = new QueryWrapper<>();
        wrapper.lambda()
                .eq(chat.getUserId()!=null,Chat::getUserId, chat.getUserId())
                .like(StringUtils.isNotBlank(chat.getNickName()),Chat::getNickName, chat.getNickName())
                .like(StringUtils.isNotBlank(chat.getPrompt()),Chat::getPrompt, chat.getPrompt())
                .like(StringUtils.isNotBlank(chat.getAnswer()),Chat::getAnswer, chat.getAnswer())
                .eq(Chat::getMessageType, 1);

        Page<Chat> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        if (type==null || type == 1 || type ==3) {
            wrapper.orderByDesc("create_time");
        } else {
            wrapper.orderByAsc("create_time");
        }
        if(type!=null && type==3){
            wrapper.isNull("is_delete");
        }
        IPage<Chat> selectPage = this.page(pages, wrapper);
        if(type!=null && type==1){
            for (Chat record : selectPage.getRecords()) {
                record.setUserEntity(userService.getById(record.getUserId()));
            }
        }

        return selectPage;
    }

    public static byte[] byteMerger(byte[] bt1, byte[] bt2){
        byte[] bt3 = new byte[bt1.length+bt2.length];
        System.arraycopy(bt1, 0, bt3, 0, bt1.length);
        System.arraycopy(bt2, 0, bt3, bt1.length, bt2.length);
        return bt3;
    }

    @Override
    public Result translate(String content,String to) {
        content=content.replace("\"","");
        String apiKey = commonInfoService.findOne(90).getValue();
        String secretKey = commonInfoService.findOne(91).getValue();
        content=content.replace("\n","");
        String accessToken = getAccessToken(apiKey, secretKey);
        if(StringUtils.isEmpty(accessToken)){
            return Result.error("系统繁忙，请稍后再试！");
        }
        MediaType mediaType = MediaType.parse("application/json");
        RequestBody body = RequestBody.create(mediaType, "{\"from\":\"auto\",\"to\":\""+to+"\",\"q\":\""+content+"\"}");
        OkHttpClient HTTP_CLIENT = new OkHttpClient().newBuilder().build();
        Request request = new Request.Builder()
                .url("https://aip.baidubce.com/rpc/2.0/mt/texttrans/v1?access_token=" + accessToken)
                .method("POST", body)
                .addHeader("Content-Type", "application/json")
                .addHeader("Accept", "application/json")
                .build();
        Response response = null;
        try {
            response = HTTP_CLIENT.newCall(request).execute();
            String string = response.body().string();
            com.alibaba.fastjson.JSONObject jsonObject = com.alibaba.fastjson.JSONObject.parseObject(string);
            String errorMsg = jsonObject.getString("error_msg");
            if(StringUtils.isNotBlank(errorMsg)){
                return Result.error(errorMsg);
            }
            com.alibaba.fastjson.JSONObject result = jsonObject.getJSONObject("result");
            JSONArray trans_result = result.getJSONArray("trans_result");
            com.alibaba.fastjson.JSONObject jsonObject1 = trans_result.getJSONObject(0);
            String dst = jsonObject1.getString("dst");
            return Result.success().put("data",dst);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return Result.error("系统繁忙，请稍后再试！");
    }


    @Override
    public Result speechToText(String content,String chatId) {
        Chat chat = null;
        if(StringUtils.isNotBlank(chatId) && !"null".equals(chatId)){
            chat = chatService.getById(Long.parseLong(chatId));
            if(StringUtils.isNotBlank(chat.getText())){
                return Result.success().put("data",chat.getText());
            }
        }
        String apiKey = commonInfoService.findOne(90).getValue();
        String secretKey = commonInfoService.findOne(91).getValue();
        String accessToken = getAccessToken(apiKey, secretKey);

        if (StringUtils.isEmpty(accessToken)) {
            return null;
        }
        OkHttpClient HTTP_CLIENT = new OkHttpClient().newBuilder().build();

        MediaType mediaType = MediaType.parse("application/json");

        RequestBody body = RequestBody.create(mediaType, "{\"speech_url\":\""+content+"\",\"format\":\"mp3\",\"pid\":80001,\"rate\":16000}");
        Request request = new Request.Builder()
                .url("https://aip.baidubce.com/rpc/2.0/aasr/v1/create?access_token="+accessToken)
                .method("POST", body)
                .addHeader("Content-Type", "application/json")
                .addHeader("Accept", "application/json")
                .build();
        Response response = null;
        try {
            response = HTTP_CLIENT.newCall(request).execute();
            String string = response.body().string();
            com.alibaba.fastjson.JSONObject jsonObject = com.alibaba.fastjson.JSONObject.parseObject(string);
            String task_id = jsonObject.getString("task_id");
            com.alibaba.fastjson.JSONObject params = new com.alibaba.fastjson.JSONObject();
            List<String> taskList = new ArrayList<>();
            taskList.add(task_id);
            params.put("task_ids", taskList);
            body = RequestBody.create(mediaType, params.toJSONString());
            int index = 0;
            while (true) {
                if (index == 30) {
                    break;
                }
                index++;
                request = new Request.Builder()
                        .url("https://aip.baidubce.com/rpc/2.0/aasr/v1/query?access_token=" + accessToken)
                        .method("POST", body)
                        .addHeader("Content-Type", "application/json")
                        .addHeader("Accept", "application/json")
                        .build();
                response = HTTP_CLIENT.newCall(request).execute();
                string = response.body().string();
                jsonObject = com.alibaba.fastjson.JSONObject.parseObject(string);
                JSONArray tasksInfo = jsonObject.getJSONArray("tasks_info");
                com.alibaba.fastjson.JSONObject jsonObject1 = tasksInfo.getJSONObject(0);
                String taskStatus = jsonObject1.getString("task_status");
                if ("Success".equals(taskStatus)) {
                    com.alibaba.fastjson.JSONObject taskResult = jsonObject1.getJSONObject("task_result");
                    JSONArray result = taskResult.getJSONArray("result");
                    if(chat!=null){
                        chat.setText(result.getString(0));
                        chatService.updateById(chat);
                    }
                    return Result.success().put("data",result.getString(0));
                }
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }catch (Exception e){
            e.printStackTrace();
            log.error("音频转换失败");
        }
        return Result.error("转换失败");
    }


    /**
     * 获取文件base64编码
     *
     * @param path 文件路径
     * @return base64编码信息，不带文件头
     * @throws IOException IO异常
     */
    static String getFileContentAsBase64(String path) throws IOException {
        byte[] b = Files.readAllBytes(Paths.get(path));
        return Base64.getEncoder().encodeToString(b);
    }


    /**
     * 从用户的AK，SK生成鉴权签名（Access Token）
     *
     * @return 鉴权签名（Access Token）
     * @throws IOException IO异常
     */
    public String getAccessToken(String apiKey,String secretKey) {
        OkHttpClient HTTP_CLIENT = new OkHttpClient().newBuilder().build();
        MediaType mediaType = MediaType.parse("application/x-www-form-urlencoded");
        RequestBody body = RequestBody.create(mediaType, "grant_type=client_credentials&client_id=" + apiKey
                + "&client_secret=" + secretKey);
        Request request = new Request.Builder()
                .url("https://aip.baidubce.com/oauth/2.0/token")
                .method("POST", body)
                .addHeader("Content-Type", "application/x-www-form-urlencoded")
                .build();
        Response response = null;
        try {
            response = HTTP_CLIENT.newCall(request).execute();
            return new JSONObject(response.body().string()).getString("access_token");
        } catch (IOException e) {
            e.printStackTrace();
            log.error("获取百度token失败："+e.getMessage(),e);
        }
        return null;
    }

    @Override
    public void insertChat(Chat chat){
        baseMapper.insertChat(chat);
    }



}
