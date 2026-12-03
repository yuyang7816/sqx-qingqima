package com.sqx.modules.chat.controller.app;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.exception.SqxException;
import com.sqx.common.utils.DateUtils;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.chat.entity.Chat;
import com.sqx.modules.chat.service.ChatContentService;
import com.sqx.modules.chat.service.ChatService;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.message.dao.MessageInfoDao;
import com.sqx.modules.utils.SenInfoCheckUtil;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import okio.BufferedSource;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.websocket.*;
import javax.websocket.server.PathParam;
import javax.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Slf4j
@Component
@ServerEndpoint("/chatSocket/{userId}")
public class AppChatSocket {//用户聊天

    /**
     * 在线人数
     */
    public static int onlineNumber = 0;
    /**
     * 以用户的id为key，WebSocket为对象保存起来
     */
    private static Map<String, AppChatSocket> clients = new ConcurrentHashMap<String, AppChatSocket>();
    private static SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    /**
     * 会话
     */
    private Session session;
    /**
     * 用户id
     */
    private String userId;

    // 这里使用静态，让 service 属于类
    private static ChatContentService chatContentService;
    private static UserService userService;
    private static CommonInfoService commonInfoService;
    private static ChatService chatService;
    private static MessageInfoDao messageInfoDao;

    // 注入的时候，给类的 service 注入
    @Autowired
    public void setWxChatContentService(ChatContentService chatContentService,UserService userService, CommonInfoService commonInfoService,
                                        ChatService chatService, MessageInfoDao messageInfoDao) {
        AppChatSocket.chatContentService = chatContentService;
        AppChatSocket.userService = userService;
        AppChatSocket.commonInfoService = commonInfoService;
        AppChatSocket.chatService = chatService;
        AppChatSocket.messageInfoDao = messageInfoDao;
    }

    /**
     * 建立连接
     *
     * @param session
     */
    @OnOpen
    public void onOpen(@PathParam("userId") String userId, Session session)
    {
        onlineNumber++;
        log.error("现在来连接的客户id："+userId);
        this.userId = userId;
        this.session = session;
        log.error("有新连接加入！ 当前在线人数" + onlineNumber);
        try {
            //把自己的信息加入到map当中去
            AppChatSocket appChatSocket = clients.get(userId);
            if(appChatSocket!=null){
                clients.remove(userId);
            }
            clients.put(userId, this);

            /*sendMessageTo("恭喜你连接成功！",wxUserId);*/
        }
        catch (Exception e){
            log.error(userId+"上线的时候通知所有人发生了错误");
        }

    }

    @OnError
    public void onError(Session session, Throwable error) {
        log.error("服务端发生了错误"+error.getMessage(),error);
        //error.printStackTrace();
    }
    /**
     * 连接关闭
     */
    @OnClose
    public void onClose()
    {
        onlineNumber--;
        //webSockets.remove(this);
        clients.remove(userId);
        log.error("有连接关闭！ 当前在线人数" + onlineNumber);
    }

    /**
     * 收到客户端的消息
     *
     * @param message 消息
     * @param session 会话
     */
    @OnMessage
    public void onMessage(String message, Session session)
    {
        try {
            JSONObject jsonObject = JSON.parseObject(message);
            String textMessage = jsonObject.getString("content");
            String messageType = jsonObject.getString("messageType");

            String model = jsonObject.getString("model");
            String userMessageType = jsonObject.getString("userMessageType");
            String sec = jsonObject.getString("sec");
            String contents = jsonObject.getString("content");
            String audioUrl = "";
            boolean flag = true;
            if (Objects.equals("0", this.userId)) {
                return;
            }

            UserEntity user = userService.getById(Long.parseLong(this.userId));
            String msg = "";
            if (Objects.isNull(user)) {
                flag = false;
                msg = "用户信息失效，请重新登录";
            } else if (user.getStatus().equals(2)) {
                flag = false;
                msg = "用户已被封禁，如有疑问，请联系客服";
            }

            // 审核文字
            String auditTextWay = commonInfoService.findOne(132).getValue();
            if (Objects.equals("1", auditTextWay)) {
                flag=wxAudit(contents);
            } else if (Objects.equals("2", auditTextWay)) {
                flag=bdAudit(contents);
            } else {
                throw new SqxException("审核配置有误");
            }

            if (flag && Objects.equals("1", messageType)) {
                // 阿里 deepseek
                String value = commonInfoService.findOne(147).getValue();
                if (Objects.equals("5", value)) {
                    sendAliDeepSeekText(model, contents, userMessageType, audioUrl, sec);
                }
            }

            /*if("1".equals(messageType)){
                if(!SenInfoCheckUtil.contentFilter(textMessage)){
                    textMessage="内容违规";
                }
            }else if("2".equals(messageType)){
                if(!SenInfoCheckUtil.imgFilter(SenInfoCheckUtil.createFileItem(textMessage,null))){
                    textMessage="图片违规";
                    messageType="1";
                }
            }*/
            //String width = jsonObject.getString("width");
            //String height = jsonObject.getString("height");
            //String voiceLength = jsonObject.getString("voiceLength");
            //String userId = jsonObject.getString("userId");
            //String chatConversationId = jsonObject.getString("chatConversationId");
            //chatContentService.updateChatContentStatusByUserIdAndChatId(Long.parseLong(this.userId), Long.parseLong(chatConversationId));
            //将聊天记录保存包数据库中
            //ChatContent wxChatContent=new ChatContent();
            //wxChatContent.setChatConversationId(Long.parseLong(chatConversationId));
            //wxChatContent.setUserId(Long.parseLong(this.userId));
            //wxChatContent.setWidth(width);
            //wxChatContent.setHeight(height);
            //wxChatContent.setVoiceLength(voiceLength);
            //wxChatContent.setContent(textMessage);
            //wxChatContent.setMessageType(messageType);
            //wxChatContent.setCreateTime(sdf.format(new Date()));
            //判断对方是否在线
            //AppChatSocket chatSocket = clients.get(userId);
            //if (chatSocket!=null) {
            //    wxChatContent.setStatus(1);
            //    chatSocket.session.getAsyncRemote().sendText(message);
            //}else{
            //    wxChatContent.setStatus(0);
            //}
            //chatContentService.save(wxChatContent);
            //UserEntity userEntity = userService.selectUserById(Long.parseLong(userId));
            //if(userEntity!=null && StringUtils.isNotBlank(userEntity.getClientid())){
            //    if("2".equals(messageType)){
            //        textMessage="[图片]";
            //    }else if("3".equals(messageType)){
            //        textMessage="[语音]";
            //    }
            //    userService.pushToSingle("新消息提醒",user.getUserName()+":"+textMessage,userEntity.getClientid());
            //}
            /*AppChatSocket chatSocket = clients.get(userId);
            if (chatSocket!=null) {
                chatSocket.session.getAsyncRemote().sendText(message);
            }*/
        }
        catch (Exception e){
            log.error("发生了错误了"+e.getMessage(),e);
        }

    }

    private boolean bdAudit(String contents) {
        String result = auditBaiDuText(contents);
        if (StringUtils.isEmpty(result)) {
            AppChatSocket chatSocket = clients.get(userId);
            if (chatSocket != null) {
                JSONObject resultJson = new JSONObject();
                resultJson.put("content", commonInfoService.findOne(94).getValue());
                resultJson.put("code", 500);
                try {
                    chatSocket.session.getBasicRemote().sendText(resultJson.toJSONString());
                } catch (IOException e) {
                    e.printStackTrace();
                    log.error("违规言论提示错误：" + e.getMessage(), e);
                }
            }
            return false;
        }
        return true;
    }

    private String auditBaiDuText(String content) {
        String apiKey = commonInfoService.findOne(90).getValue();
        String secretKey = commonInfoService.findOne(91).getValue();
        String accessToken = getAccessToken(apiKey, secretKey);
        if (StringUtils.isEmpty(accessToken)) {
            return null;
        }
        OkHttpClient HTTP_CLIENT = new OkHttpClient().newBuilder().build();
        MediaType mediaType = MediaType.parse("application/x-www-form-urlencoded");
        RequestBody body = RequestBody.create(mediaType, "text=" + content);
        Request request = new Request.Builder()
                .url("https://aip.baidubce.com/rest/2.0/solution/v1/text_censor/v2/user_defined?access_token=" + accessToken)
                .method("POST", body)
                .addHeader("Content-Type", "application/x-www-form-urlencoded")
                .addHeader("Accept", "application/json")
                .build();
        Response response = null;
        try {
            response = HTTP_CLIENT.newCall(request).execute();
            String string = response.body().string();
            JSONObject jsonObject = JSONObject.parseObject(string);
            String conclusionType = jsonObject.getString("conclusionType");
            if ("1".equals(conclusionType)) {
                return "ok";
            }
        } catch (Exception e) {
            e.printStackTrace();
            log.error("百度审核内容失败：" + e.getMessage(), e);
        }
        return null;
    }

    /**
     * 从用户的AK，SK生成鉴权签名（Access Token）
     *
     * @return 鉴权签名（Access Token）
     * @throws IOException IO异常
     */
    public String getAccessToken(String apiKey, String secretKey) {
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
            return new org.json.JSONObject(response.body().string()).getString("access_token");
        } catch (IOException e) {
            e.printStackTrace();
            log.error("获取百度token失败：" + e.getMessage(), e);
        }
        return null;
    }

    private boolean wxAudit(String contents) {
        if (!SenInfoCheckUtil.contentFilter(contents)) {
            AppChatSocket chatSocket = clients.get(userId);
            if (chatSocket != null) {
                JSONObject resultJson = new JSONObject();
                resultJson.put("content", commonInfoService.findOne(94).getValue());
                resultJson.put("code", 500);
                try {
                    chatSocket.session.getBasicRemote().sendText(resultJson.toJSONString());
                } catch (IOException e) {
                    e.printStackTrace();
                    log.error("违规言论提示错误：" + e.getMessage(), e);
                }
            }
            return false;
        }
        return true;
    }

    private void sendAliDeepSeekText(String model, String contents, String userMessageType, String audioUrl, String sec) {
        try {
            String userToken = "";
            String nickName = "管理员";
            UserEntity userEntity = userService.selectUserById(Long.parseLong(this.userId));
            boolean isNum = true;

            //StringBuffer contentBuffer = new StringBuffer();
            //JSONObject json = new JSONObject();
            JSONObject jsonBody = new JSONObject();

            JSONObject prompt = new JSONObject();
            prompt.put("prompt", contents);

            JSONObject parameters = new JSONObject();
            parameters.put("incremental_output", true);

            jsonBody.put("input", prompt);
            jsonBody.put("parameters", parameters);

            boolean isOk = true;
            String oldToken = null;
            StringBuilder sb = new StringBuilder();

            OkHttpClient client = new OkHttpClient.Builder()
                    .readTimeout(0, TimeUnit.MILLISECONDS) // 禁用读取超时，以便能够持续接收数据
                    .build();

            RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), JSONObject.toJSONString(jsonBody));

            String dashscopeApiKey = commonInfoService.findOne(910).getValue();
            String agentAppId = commonInfoService.findOne(261).getValue();
            Request request = new Request.Builder()
                    .url(String.format("https://dashscope.aliyuncs.com/api/v1/apps/%s/completion", agentAppId))
                    .post(body)
                    .addHeader("Authorization", "Bearer " + dashscopeApiKey)
                    .addHeader("Content-Type", "application/json")
                    .addHeader("X-DashScope-SSE", "enable")
                    .build();

            client.newCall(request).enqueue(new Callback() {
                @Override
                public void onFailure(Call call, IOException e) {
                    JSONObject resultJson = new JSONObject();
                    resultJson.put("content", "系统繁忙，请稍后再试！");
                    resultJson.put("code", 500);
                    AppChatSocket chatSocket = clients.get(userId);
                    if (chatSocket != null) {
                        try {
                            chatSocket.session.getBasicRemote().sendText(resultJson.toJSONString());
                        } catch (IOException ex) {
                            System.out.println("报错了");
                            throw new RuntimeException(ex);
                        }
                    }
                }

                @Override
                public void onResponse(Call call, Response response) throws IOException {
                    if (!response.isSuccessful()) throw new IOException("Unexpected code " + response);

                    BufferedSource source = response.body().source();
                    Pattern patternData = Pattern.compile("^data:(.+)$");
                    boolean flag=true;
                    try {
                        while (true) {
                            String line = source.readUtf8Line();
                            if (line == null) {
                                log.info("输出完了1");
                                flag=false;
                            }

                            Matcher matcherData = patternData.matcher(line);
                            if (matcherData.find()) {
                                JSONObject data = JSONObject.parseObject(matcherData.group(1));
                                JSONObject output = data.getJSONObject("output");
                                String text = output.getString("text");
                                String finishReason = output.getString("finish_reason");
                                String sessionId = output.getString("session_id");

                                JSONObject resultJson = new JSONObject();
                                resultJson.put("sessionId", sessionId);

                                if (StringUtils.isNotBlank(text)) {
                                    sb.append(text);
                                    resultJson.put("content", text);
                                }

                                if (!"stop".equals(finishReason)) {
                                    resultJson.put("end", 1);
                                } else {
                                    resultJson.put("end", 0);
                                    log.info("输出完了2");
                                    flag=false;
                                }

                                resultJson.put("messageType", 1);
                                resultJson.put("code", 200);
                                if ("1".equals(userMessageType)) {
                                    AppChatSocket chatSocket = clients.get(userId);
                                    if (chatSocket != null) {
                                        chatSocket.session.getBasicRemote().sendText(resultJson.toJSONString());
                                    }
                                }
                                if(!flag){
                                    Chat chat = new Chat();
                                    chat.setModel(model);
                                    if ("2".equals(userMessageType)) {
                                        chat.setPrompt(audioUrl);
                                        chat.setAudioContent(contents);
                                    } else {
                                        chat.setPrompt(contents);
                                    }
                                    chat.setNickName(userEntity.getUserName());
                                    chat.setAnswer(sb.toString());
                                    chat.setCreateTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                                    chat.setUserId(Long.parseLong(userId));
                                    chat.setMessageType(1);
                                    if (StringUtils.isNotBlank(sec)) {
                                        chat.setSec(Integer.parseInt(sec));
                                    }
                                    chat.setUserMessageType(userMessageType);

                                    chatService.save(chat);
                                    break;
                                }
                            }
                        }

                    } catch (Exception e) {
                        log.error("ai异常:"+e.getMessage(),e);
                        e.printStackTrace();
                    }


                }
            });
        } catch (Exception e) {
            log.error("发生了错误了" + e.getMessage(), e);
        }
    }


    public void sendMessageTo(String message, String ToUserName) throws IOException {
        for (AppChatSocket item : clients.values()) {
            if (item.userId.equals(ToUserName) ) {
                item.session.getAsyncRemote().sendText(message);
                System.err.println(this.userId+"发送成功："+ToUserName);
                break;
            }
        }
    }

    public void sendMessageAll(String message,String FromUserName) throws IOException {
        for (AppChatSocket item : clients.values()) {
            item.session.getAsyncRemote().sendText(message);
        }
    }

    public static synchronized int getOnlineCount() {
        return onlineNumber;
    }

}
