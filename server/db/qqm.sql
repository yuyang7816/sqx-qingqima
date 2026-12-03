/*
 Navicat Premium Data Transfer

 Source Server         : 服务器
 Source Server Type    : MySQL
 Source Server Version : 50744
 Source Host           : 127.0.0.1:3306
 Source Schema         : qqm

 Target Server Type    : MySQL
 Target Server Version : 50744
 File Encoding         : 65001

 Date: 26/11/2026 18:07:49
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for address
-- ----------------------------
DROP TABLE IF EXISTS `address`;
CREATE TABLE `address`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '地址id',
  `consignee` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '收货人',
  `create_at` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  `detail` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '详细地址',
  `mobile` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '电话',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `is_default` int(11) NULL DEFAULT NULL COMMENT '是否默认地址',
  `provinces` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '省市区',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 157 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of address
-- ----------------------------

-- ----------------------------
-- Table structure for adverti
-- ----------------------------
DROP TABLE IF EXISTS `adverti`;
CREATE TABLE `adverti`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '广告id',
  `create_at` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  `img_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '图片路径',
  `link_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '页面路由',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of adverti
-- ----------------------------
INSERT INTO `adverti` VALUES (1, '2023-10-25 13:32:46', 'https://ysx.xianmxkj.com/file/uploadPath/2023/10/25/27c0c47503d0b557138ec79888683d19.png', '/pages/index/mian');
INSERT INTO `adverti` VALUES (2, '2025-04-08 16:10:21', 'https://tu.mianyazuju.com/20250408/7b004562c4234ad1b3e39bed7b96a829.png', '11');

-- ----------------------------
-- Table structure for app
-- ----------------------------
DROP TABLE IF EXISTS `app`;
CREATE TABLE `app`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'app升级配置',
  `android_wgt_url` varchar(600) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL COMMENT '安卓升级地址',
  `create_at` varchar(600) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '创建时间',
  `des` varchar(600) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL COMMENT '描述',
  `ios_version` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '苹果升级版本号',
  `ios_wgt_url` varchar(600) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL COMMENT '苹果升级地址',
  `method` varchar(600) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '是否强制升级',
  `version` varchar(600) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '安卓升级版本号',
  `wgt_url` varchar(600) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL COMMENT '通用下载地址',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = big5 COLLATE = big5_chinese_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of app
-- ----------------------------
INSERT INTO `app` VALUES (5, 'https://www.pgyer.com/hb2v', '2020-07-20 18:35:00', '升级', NULL, '', 'false', '1.0', 'https://www.pgyer.com/hb2v');

-- ----------------------------
-- Table structure for article_browsing_history
-- ----------------------------
DROP TABLE IF EXISTS `article_browsing_history`;
CREATE TABLE `article_browsing_history`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '浏览记录id',
  `article_id` bigint(20) NULL DEFAULT NULL COMMENT '文章id',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 608 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of article_browsing_history
-- ----------------------------

-- ----------------------------
-- Table structure for banner
-- ----------------------------
DROP TABLE IF EXISTS `banner`;
CREATE TABLE `banner`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'bannerid',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `image_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图片地址',
  `state` int(2) NULL DEFAULT NULL COMMENT '状态1正常2隐藏',
  `classify` int(2) NULL DEFAULT NULL COMMENT '分类1banner图2金刚区分类',
  `url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '跳转地址 ',
  `sort` int(4) NULL DEFAULT NULL COMMENT '顺序',
  `describes` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 72 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of banner
-- ----------------------------
INSERT INTO `banner` VALUES (10, '2024-03-12 16:21:06', '购买团购券', 'https://qipaishi.xianmaxiong.com/file/uploadPath/2024/03/12/c2ac6d7a8fd5a4f0a35da25233e3d53a.png', 1, 2, '/my/tuangoujuan/tgj', NULL, '购买团购券');
INSERT INTO `banner` VALUES (11, '2024-03-12 15:14:27', '申请入驻', 'https://qipaishiapi.xianmxkj.com/uploads/20231026/1643596459e843dc1bc6e4eff8bf8197.png', 1, 2, '/my/setting/ruzhu', NULL, '申请入驻');
INSERT INTO `banner` VALUES (12, '2023-11-08 10:21:39', '抖音验券', 'https://qipaishiapi.xianmxkj.com/uploads/20231026/ff1c46dff818c7cc3e8c03873820456b.png', 1, 2, '/pages/index/yanjuan?classify=2', NULL, '抖音验券');
INSERT INTO `banner` VALUES (13, '2023-11-08 10:21:39', '美团验券', 'https://qipaishiapi.xianmxkj.com/uploads/20231026/0ec038b197edb060630ab43e10c6ee1c.png', 1, 2, '/pages/index/yanjuan?classify=1', NULL, '美团验券');
INSERT INTO `banner` VALUES (19, '2025-04-03 12:42:38', '邀请背景图', 'https://tu.mianyazuju.com/20250403/a62d3c8f7a114f2aa52bed85f8cc471a.jpg', 1, 5, 'https://qipaishi.xianmaxiong.com', NULL, '邀请背景图');
INSERT INTO `banner` VALUES (29, '2025-04-01 09:51:39', '互动轮播', 'https://tq.xianmxkj.com/file/uploadPath/2025/02/24/a6995abdd53e8b315c7308120055cc99.png', 1, 6, '/subpackage/payGroupBuying/payGroupBuying', NULL, '互动轮播');
INSERT INTO `banner` VALUES (35, '2023-11-06 13:44:28', '团购劵', 'https://pw.xianmxkj.com/file/uploadPath/2023/11/06/f719dd0f9994ef319e68b9ff3c36767c.png', 1, 8, '/my/tuangoujuan/tgj', NULL, '团购劵');
INSERT INTO `banner` VALUES (38, '2023-03-24 13:14:40', '我的接单', 'https://pw.xianmxkj.com/file/uploadPath/2023/03/24/a7deeee61693593142756db95c60c5ac.png', 1, 9, '/my/takeOrder/index', NULL, '我的接单');
INSERT INTO `banner` VALUES (39, '2023-03-24 13:14:40', '我的技能', 'https://pw.xianmxkj.com/file/uploadPath/2023/03/24/1adf8f9d2d0e10e371ec4f5a935f734e.png', 1, 9, '/my/publish/index', NULL, '我的技能');
INSERT INTO `banner` VALUES (40, '2025-02-24 17:56:16', '-', 'https://tq.xianmxkj.com/file/uploadPath/2025/02/24/622a9ecafe3c870760322a15558b8979.png', 1, 1, '-', NULL, '-');
INSERT INTO `banner` VALUES (52, '2025-02-24 10:03:59', '排行榜', 'https://tq.xianmxkj.com/file/uploadPath/2025/02/24/425ff55658b04f67892d310610c45301.png', 1, 7, '排行榜', NULL, '排行榜');
INSERT INTO `banner` VALUES (63, '2024-03-27 21:26:45', '1', 'https://tu.mianyazuju.com/20240325/78b49a8884e1460f9ba35c601af2a39d.png', 1, 30, NULL, NULL, NULL);
INSERT INTO `banner` VALUES (64, '2024-03-27 21:26:45', '2', 'https://tu.mianyazuju.com/20240325/8a1feb1c07f742d9abdce5bd05050c0b.png', 1, 30, NULL, NULL, NULL);
INSERT INTO `banner` VALUES (65, '2024-03-25 20:04:03', '景区', 'https://tu.mianyazuju.com/20240325/3b350c790cac474bb615c8255e92db03.png', 1, 20, NULL, NULL, NULL);
INSERT INTO `banner` VALUES (66, '2024-03-27 21:26:45', '3', 'https://tu.mianyazuju.com/20240327/68c55cf5628845ec9c76ece9ff3b047b.jpg', 1, 30, NULL, NULL, NULL);
INSERT INTO `banner` VALUES (68, '2024-03-27 21:26:45', '4', 'https://tu.mianyazuju.com/20240327/88e1bac305be47f7bd20e98562aa8d93.jpg', 1, 30, NULL, NULL, NULL);
INSERT INTO `banner` VALUES (69, '2025-04-09 10:06:40', '活动赛事', 'https://tu.mianyazuju.com/20250409/44de86b648db474188ee6f8f65abfefb.png', 1, 40, '/myActivity/index/index', NULL, '以球会友，撞击激情');
INSERT INTO `banner` VALUES (70, '2025-07-02 10:36:30', '资讯轮播图', 'https://tu.mianyazuju.com/20250702/40dd519f69b84559bd19fa94cc219a70.jpg', 1, 10, '', NULL, '');
INSERT INTO `banner` VALUES (71, '2025-07-02 10:36:30', '活动', 'https://tu.mianyazuju.com/20250702/3acc9c2657c34b84918053afed3a9bff.png', 1, 11, '', NULL, '');

-- ----------------------------
-- Table structure for chat
-- ----------------------------
DROP TABLE IF EXISTS `chat`;
CREATE TABLE `chat`  (
  `chat_id` int(10) UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '聊天记录id',
  `user_key` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'chatGpt key',
  `model` varchar(40) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '模型id',
  `prompt` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '问题',
  `answer` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '答案',
  `create_time` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `nick_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户昵称',
  `message_type` int(11) NULL DEFAULT NULL COMMENT '类型 1文字 2图片',
  `word_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'word文档地址',
  `pdf_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'pdf地址',
  `music_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '音频地址',
  `good` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否是精选 1是',
  `sort` int(11) NULL DEFAULT NULL COMMENT '排序',
  `audio_content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '百度识别 音频转文字',
  `user_message_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户消息 1文字 2语音',
  `is_end` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `jpg_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图片地址',
  `is_delete` int(11) NULL DEFAULT NULL COMMENT '用户端 是否删除  1是',
  `text` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '语音转文字储存',
  `sec` int(11) NULL DEFAULT NULL COMMENT '语音秒数',
  `free` int(11) NULL DEFAULT NULL COMMENT '本条消息是否是会员免费  1是会员免费',
  PRIMARY KEY (`chat_id`) USING BTREE,
  UNIQUE INDEX `chatid_index`(`chat_id`) USING BTREE,
  UNIQUE INDEX `create_date_index`(`create_time`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 16114 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '聊天记录表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of chat
-- ----------------------------

-- ----------------------------
-- Table structure for chat_content
-- ----------------------------
DROP TABLE IF EXISTS `chat_content`;
CREATE TABLE `chat_content`  (
  `chat_content_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '聊天内容id',
  `chat_conversation_id` int(11) NULL DEFAULT NULL COMMENT '聊天会话id',
  `content` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '内容',
  `message_type` int(11) NULL DEFAULT NULL COMMENT '类型 1文字 2图片 3语音',
  `width` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图片宽度',
  `height` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图片高度',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '发送用户id',
  `status` int(11) NULL DEFAULT NULL COMMENT '0未读 1已读',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '发送时间',
  `voice_length` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '语音时长',
  PRIMARY KEY (`chat_content_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1171 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of chat_content
-- ----------------------------
INSERT INTO `chat_content` VALUES (1146, 401, '[微笑]', 1, NULL, NULL, 746, 0, '2023-06-28 14:57:22', NULL);

-- ----------------------------
-- Table structure for chat_conversation
-- ----------------------------
DROP TABLE IF EXISTS `chat_conversation`;
CREATE TABLE `chat_conversation`  (
  `chat_conversation_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '聊天会话id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '发送用户id',
  `focused_user_id` int(11) NULL DEFAULT NULL COMMENT '接受用户id',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '状态',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `is_send_msg` int(11) NULL DEFAULT NULL COMMENT '是否推送未读短信',
  `is_wx_msg` int(11) NULL DEFAULT NULL COMMENT '是否推送未读小程序消息',
  PRIMARY KEY (`chat_conversation_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 483 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of chat_conversation
-- ----------------------------

-- ----------------------------
-- Table structure for chats
-- ----------------------------
DROP TABLE IF EXISTS `chats`;
CREATE TABLE `chats`  (
  `chat_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '会话id',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `user_count` int(20) NULL DEFAULT 0 COMMENT '用户未读条数',
  `user_count2` int(20) NULL DEFAULT 0 COMMENT '好友未读条数',
  `user_head` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户头像',
  `user_head2` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '好友头像',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `user_id2` bigint(20) NULL DEFAULT NULL COMMENT '好友id',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户昵称',
  `user_name2` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '好友昵称',
  `store_count` int(11) NULL DEFAULT 0 COMMENT '后台未读条数',
  `store_head` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '后台头像',
  `store_id` bigint(20) NULL DEFAULT NULL COMMENT '总后台id(总后台传0',
  `store_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商户昵称',
  PRIMARY KEY (`chat_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 235 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '聊天会话' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of chats
-- ----------------------------

-- ----------------------------
-- Table structure for chats_content
-- ----------------------------
DROP TABLE IF EXISTS `chats_content`;
CREATE TABLE `chats_content`  (
  `chat_content_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '会话内容id',
  `chat_id` bigint(20) NULL DEFAULT NULL COMMENT '会话Id',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '聊天内容',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `send_type` bigint(20) NULL DEFAULT NULL COMMENT '消息来源（1用户消息 2好友消息）',
  `status` int(11) NULL DEFAULT 1 COMMENT '是否已读(1未读 2已读)',
  `type` int(1) NULL DEFAULT NULL COMMENT '类型（1文字 2图片 3链接）',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `user_id2` bigint(20) NULL DEFAULT NULL COMMENT '好友id',
  `store_id` bigint(20) NULL DEFAULT NULL COMMENT '后台id（总后台传0）',
  PRIMARY KEY (`chat_content_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1329 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '聊天会话内容' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of chats_content
-- ----------------------------
INSERT INTO `chats_content` VALUES (1001, 72, '你好啊', '2021-08-27 15:43:03', 1, 2, 1, 55, NULL, 0);

-- ----------------------------
-- Table structure for common_info
-- ----------------------------
DROP TABLE IF EXISTS `common_info`;
CREATE TABLE `common_info`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '配置文件id',
  `create_at` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '创建时间',
  `max` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL,
  `min` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '配置文件名称',
  `type` int(11) NULL DEFAULT NULL COMMENT '类型',
  `value` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '值',
  `condition_from` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '分类',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1043 CHARACTER SET = big5 COLLATE = big5_chinese_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of common_info
-- ----------------------------
INSERT INTO `common_info` VALUES (1, '2025-03-31 15:36:23', NULL, '客服二维码', 1, '', 'image');
INSERT INTO `common_info` VALUES (2, '2025-03-31 15:39:06', NULL, '公众号二维码', 2, '', 'image');
INSERT INTO `common_info` VALUES (3, '2023-11-10 09:24:35', NULL, '邀请码是否必填', 3, '', 'kaiguan');
INSERT INTO `common_info` VALUES (6, '2020-07-09 17:59:45', NULL, '微信公众号APPID	', 5, '', 'weixin');
INSERT INTO `common_info` VALUES (7, '2021-03-15 21:16:30', NULL, '短信签名', 6, '', 'duanxin');
INSERT INTO `common_info` VALUES (16, '2020-02-25 20:43:38', NULL, '微信公众号秘钥	', 21, '', 'weixins');
INSERT INTO `common_info` VALUES (17, '2020-02-25 20:43:59', NULL, '公众号Token', 16, '', 'weixin');
INSERT INTO `common_info` VALUES (18, '2020-02-25 20:44:15', NULL, '公众号EncodingAESKey	', 17, '', 'weixin');
INSERT INTO `common_info` VALUES (20, '2025-02-21 18:38:07', NULL, '后台管理平台域名配置	', 20, '', 'xitong');
INSERT INTO `common_info` VALUES (21, '2025-02-21 18:38:01', NULL, 'h5服务域名配置	', 19, '', 'xitong');
INSERT INTO `common_info` VALUES (22, '2020-07-27 15:17', NULL, '短信服务商（1 腾讯云  2阿里云  3短信宝）', 79, '', 'duanxin');
INSERT INTO `common_info` VALUES (23, '2022-03-20 15:08:22', NULL, '后台服务名称	', 12, '', 'xitong');
INSERT INTO `common_info` VALUES (27, '2025-03-30 00:06:19', NULL, '通用APP下载地址	', 25, '', 'xitong');
INSERT INTO `common_info` VALUES (33, '2021-03-15 21:19:27', NULL, '腾讯云短信clientId	', 31, '', 'duanxin');
INSERT INTO `common_info` VALUES (34, '2020-03-28 00:47', NULL, '腾讯云短信clientSecret	', 32, '', 'duanxins');
INSERT INTO `common_info` VALUES (44, '2023-11-15 14:46:45', NULL, '客服微信号', 44, '', 'xitong');
INSERT INTO `common_info` VALUES (47, '2022-01-22 20:52:42', NULL, '微信小程序APPID', 45, '', 'weixin');
INSERT INTO `common_info` VALUES (48, '2022-01-22 20:52:48', NULL, '微信小程序秘钥', 46, '', 'weixins');
INSERT INTO `common_info` VALUES (51, '2025-03-30 00:06:22', NULL, '分享安卓下载地址', 49, '', 'xitong');
INSERT INTO `common_info` VALUES (52, '2025-03-30 00:06:25', NULL, '分享苹果下载地址', 50, '', 'xitong');
INSERT INTO `common_info` VALUES (58, '2020-03-29 00:21', NULL, '开启微信登录', 53, '', 'kaiguan');
INSERT INTO `common_info` VALUES (69, '2020-06-04 16:34', NULL, 'APP消息推送PushAppKey', 60, '', 'push');
INSERT INTO `common_info` VALUES (70, '2020-06-04 16:34', NULL, 'APP消息推送PushAppId', 61, '', 'push');
INSERT INTO `common_info` VALUES (71, '2020-06-04 16:34', NULL, 'APP消息推送PushMasterSecret', 62, '', 'push');
INSERT INTO `common_info` VALUES (72, '2020-06-04 16:34', NULL, '企业支付宝APPID', 63, '', 'zhifubao');
INSERT INTO `common_info` VALUES (73, '2020-06-04 16:34', NULL, '企业支付宝公钥', 64, '', 'zhifubaos');
INSERT INTO `common_info` VALUES (74, '2020-06-04 16:34', NULL, '企业支付宝商户秘钥', 65, '', 'zhifubaos');
INSERT INTO `common_info` VALUES (75, '2020-06-04 16:34', NULL, '支付宝支付方式1证书 2秘钥', 66, '', 'zhifubao');
INSERT INTO `common_info` VALUES (76, '2020-06-04 16:34', NULL, '支付宝证书地址', 67, '', 'zhifubao');
INSERT INTO `common_info` VALUES (77, '2021-03-15 21:22:30', NULL, '文件上传阿里云Endpoint', 68, '', 'oss');
INSERT INTO `common_info` VALUES (78, '2025-03-19 19:35:32', NULL, '文件上传阿里云账号accessKeyId', 69, '', 'oss');
INSERT INTO `common_info` VALUES (79, '2025-03-19 19:35:37', NULL, '文件上传阿里云账号accessKeySecret', 70, '', 'oss');
INSERT INTO `common_info` VALUES (80, '2021-03-15 21:22:53', NULL, '文件上传阿里云Bucket名称', 71, '', 'oss');
INSERT INTO `common_info` VALUES (81, '2025-03-28 14:02:02', NULL, '文件上传阿里云Bucket域名', 72, '', 'oss');
INSERT INTO `common_info` VALUES (83, '2020-07-27 15:17', NULL, '微信APPappId', 74, '', 'weixin');
INSERT INTO `common_info` VALUES (84, '2020-07-27 15:17', NULL, '微信商户key', 75, '', 'weixins');
INSERT INTO `common_info` VALUES (85, '2020-07-27 15:17', NULL, '微信商户号mchId', 76, '', 'weixin');
INSERT INTO `common_info` VALUES (90, '2023-03-18 11:05:50', NULL, '百度云apiKey', 90, '', 'xitong');
INSERT INTO `common_info` VALUES (91, '2023-03-18 11:05:50', NULL, '百度云secretKey', 91, '', 'xitong');
INSERT INTO `common_info` VALUES (96, '2020-07-27 15:17', NULL, '阿里云登陆或注册模板code（开启阿里云短信必须配置）', 80, '', 'duanxin');
INSERT INTO `common_info` VALUES (97, '2020-07-27 15:17', NULL, '阿里云找回密码模板code（开启阿里云短信必须配置）', 81, '', 'duanxin');
INSERT INTO `common_info` VALUES (98, '2020-07-27 15:17', NULL, '阿里云绑定手机号模板code（开启阿里云短信必须配置）', 82, '', 'duanxin');
INSERT INTO `common_info` VALUES (99, '2020-07-27 15:17', NULL, '阿里云短信accessKeyId', 83, '', 'duanxin');
INSERT INTO `common_info` VALUES (100, '2020-07-27 15:17', NULL, '阿里云短信accessSecret', 84, '', 'duanxins');
INSERT INTO `common_info` VALUES (101, '2022-07-06 20:53:43', NULL, '官方邀请码', 88, '', 'xitong');
INSERT INTO `common_info` VALUES (102, '2022-04-21 19:40:07', NULL, '转账方式 1支付宝证书  2支付宝秘钥 3手动', 98, '', 'zhifubao');
INSERT INTO `common_info` VALUES (108, '2021-12-22 18:17:12', NULL, '公众号是否自动登录', 108, '', 'kaiguan');
INSERT INTO `common_info` VALUES (118, '2025-02-21 23:03:53', NULL, '邀请赚钱推广内容', 101, '', 'xitong');
INSERT INTO `common_info` VALUES (120, '2020-07-27 15:17', NULL, '邀请赚钱微信分享内容', 103, '', 'xitongs');
INSERT INTO `common_info` VALUES (130, '2020-11-04 10:31:40', NULL, '提现最低额度', 112, '', 'fuwufei');
INSERT INTO `common_info` VALUES (132, '2023-05-24 15:49:12', NULL, '文本审核内容 1微信小程序 2百度文本审核', 132, '', 'xitong');
INSERT INTO `common_info` VALUES (134, '2025-02-21 22:31:33', NULL, '海报邀请语', 116, '', 'xitong');
INSERT INTO `common_info` VALUES (140, '2020-07-27 15:17', NULL, '腾讯地图key', 128, '', 'xitongs');
INSERT INTO `common_info` VALUES (146, '2023-05-19 09:56:49', NULL, '违规封禁触犯次数', 146, '', 'xitong');
INSERT INTO `common_info` VALUES (153, '2023-05-16 19:28:12', NULL, '提问请求方式  5：阿里deepseek-r1(671B)', 147, '', 'xitong');
INSERT INTO `common_info` VALUES (154, '2020-11-04 10:31:40', NULL, '是否开启APP微信分享', 136, '', 'weixins');
INSERT INTO `common_info` VALUES (159, '2021-11-02 14:53:27', NULL, 'H5推广是否分享APP下载页面', 141, '', 'xitongs');
INSERT INTO `common_info` VALUES (170, '2023-11-10 16:38:13', NULL, '提现手续费（用户提现时候的手续费，可以作为平台服务费使用，设置0.3就是百分之30，举例提现100服务费30，到账70）', 152, '', 'fuwufei');
INSERT INTO `common_info` VALUES (171, '2021-09-06 16:19:51', NULL, '最高提现金额', 153, '', 'fuwufei');
INSERT INTO `common_info` VALUES (172, '2022-06-21 15:29:05', NULL, '提现金币比例', 154, '', 'fuwufeis');
INSERT INTO `common_info` VALUES (173, '2022-01-25 14:33:48', NULL, '平台费率（0.3表示百分之30举例比如陪玩发布100用户看到价格上浮30价格就是130）', 155, '', 'xitongs');
INSERT INTO `common_info` VALUES (174, '2022-08-19 13:25:59', NULL, '用户会员折扣费率（0.9表示百分之90）', 156, '', 'fuwufeis');
INSERT INTO `common_info` VALUES (182, '2022-03-20 15:06:28', NULL, '短信宝用户名', 164, '', 'duanxin');
INSERT INTO `common_info` VALUES (183, '2022-10-08 15:18:59', NULL, '短信宝密码', 165, '', 'duanxins');
INSERT INTO `common_info` VALUES (200, '2021-07-19 11:32:12', NULL, '帮助中心', 175, '', 'xieyis');
INSERT INTO `common_info` VALUES (201, '2025-04-03 12:41:08', NULL, '隐私政策', 176, '', 'xieyi');
INSERT INTO `common_info` VALUES (202, '2025-04-02 11:40:21', NULL, '注册协议', 177, '', 'xieyi');
INSERT INTO `common_info` VALUES (203, '2025-03-30 00:19:02', NULL, '关于我们', 187, '', 'xieyi');
INSERT INTO `common_info` VALUES (204, '2021-08-14 19:09:54', NULL, '登录是否获取手机号', 188, '', 'kaiguan');
INSERT INTO `common_info` VALUES (205, '2021-12-28 16:14:17', NULL, '邀请好友奖励金额', 189, '', 'fuwufeis');
INSERT INTO `common_info` VALUES (217, '2020-07-27 15:17', NULL, '腾讯地图key', 217, '', 'xitong');
INSERT INTO `common_info` VALUES (234, '2025-03-28 14:02:06', NULL, '上传方式 1阿里云oss  2本地  3腾讯云', 234, '', 'oss');
INSERT INTO `common_info` VALUES (238, '2023-03-30 13:30:25', NULL, '是否开启我的余额', 301, '', 'kaiguan');
INSERT INTO `common_info` VALUES (239, '2025-04-03 13:20:38', NULL, '小程序是否发布（小程序上架规则处理）', 302, '', 'kaiguan');
INSERT INTO `common_info` VALUES (243, '2025-03-19 13:49:46', NULL, '是否开启微信提现', 243, '', 'kaiguan');
INSERT INTO `common_info` VALUES (244, '2021-12-22 10:11:36', NULL, '微信提现方式 1自动 2手动', 244, '', 'weixin');
INSERT INTO `common_info` VALUES (245, '2020-11-04 10:31:40', NULL, '是否开启支付宝提现', 245, '', 'zhifubao');
INSERT INTO `common_info` VALUES (246, '2020-10-28 16:57:07', NULL, '微信证书地址', 201, '', 'weixin');
INSERT INTO `common_info` VALUES (286, '2023-03-30 09:19:55', NULL, '是否开启我的余额2', 311, '', 'kaiguan');
INSERT INTO `common_info` VALUES (287, '2025-03-29 15:25:27', NULL, '小程序是否发布（小程序上架规则处理）2', 312, '', 'kaiguan');
INSERT INTO `common_info` VALUES (414, '2023-07-26 16:27:15', NULL, '地图方式 1腾讯 2天地图', 414, '', 'xitong');
INSERT INTO `common_info` VALUES (415, '2023-07-26 16:27:15', NULL, '天地图key', 415, '', 'xitong');
INSERT INTO `common_info` VALUES (615, '2022-05-16 15:40:56', NULL, '投诉配置', 615, '', 'xitong');
INSERT INTO `common_info` VALUES (616, '2022-11-07 13:49:11', NULL, '客服链接', 616, '', 'xitong');
INSERT INTO `common_info` VALUES (617, '2022-11-07 13:48:59', NULL, '客服AppId', 617, '', 'xitong');
INSERT INTO `common_info` VALUES (618, '2025-06-25 15:10:07', NULL, '客服联系方式 1手机号 2企业客服 3二维码客服', 618, '', 'xitong');
INSERT INTO `common_info` VALUES (619, '2025-03-30 00:05:50', NULL, '客服手机号', 619, '', 'xitong');
INSERT INTO `common_info` VALUES (701, '2022-11-01 11:18:00', NULL, '风险地区', 701, '', 'xitong');
INSERT INTO `common_info` VALUES (800, '2022-11-01 11:18:00', NULL, '腾讯云oss AccessKey', 800, '', 'oss');
INSERT INTO `common_info` VALUES (801, '2022-11-01 11:18:00', NULL, '腾讯云oss SecretKey', 801, '', 'oss');
INSERT INTO `common_info` VALUES (802, '2022-11-01 11:18:00', NULL, '腾讯云oss bucket', 802, '', 'oss');
INSERT INTO `common_info` VALUES (803, '2022-11-01 11:18:00', NULL, '腾讯云oss bucketName', 803, '', 'oss');
INSERT INTO `common_info` VALUES (804, '2022-11-01 11:18:00', NULL, '腾讯云oss Bucket域名', 804, '', 'oss');
INSERT INTO `common_info` VALUES (806, '2022-11-01 11:18:00', NULL, '是否开启天网中心', 806, '', 'kaiguans');
INSERT INTO `common_info` VALUES (811, '2025-04-02 13:45:33', NULL, '用户注销协议', 811, '', 'xieyi');
INSERT INTO `common_info` VALUES (812, '2022-11-01 11:18:00', NULL, '每周基础积分', 812, '', 'xitongs');
INSERT INTO `common_info` VALUES (813, '2022-11-01 11:18:00', NULL, '连续签到叠加积分', 813, '', 'xitongs');
INSERT INTO `common_info` VALUES (814, '2022-11-01 11:18:00', NULL, '是否开启新人优惠券', 814, '', 'kaiguans');
INSERT INTO `common_info` VALUES (815, '2023-11-15 13:08:03', NULL, '热搜关键字', 815, '', 'xitongs');
INSERT INTO `common_info` VALUES (816, '2023-11-15 13:36:39', NULL, '订单提前多长时间展示茶室信息（分钟）拥有权限', 816, '', 'fuwufeis');
INSERT INTO `common_info` VALUES (817, '2021-07-19 11:32:12', NULL, '兑换规则', 817, '', 'xieyi');
INSERT INTO `common_info` VALUES (818, '2025-02-24 17:49:56', NULL, '客户下单通知', 818, '', 'weixin');
INSERT INTO `common_info` VALUES (819, '2025-02-24 17:49:03', NULL, '订单状态通知', 819, '', 'weixin');
INSERT INTO `common_info` VALUES (820, '2025-02-24 17:47:48', NULL, '订单取消通知', 820, '', 'weixin');
INSERT INTO `common_info` VALUES (821, '2023-12-06 20:54:22', NULL, '订单结束多长时间后不展示茶室信息（分钟）拥有权限', 821, '', 'fuwufeis');
INSERT INTO `common_info` VALUES (822, '2021-07-19 11:32:12', NULL, '用户呼叫通知', 822, '', 'weixins');
INSERT INTO `common_info` VALUES (823, '2025-04-02 11:35:26', NULL, '充值协议', 823, '', 'xieyi');
INSERT INTO `common_info` VALUES (824, '2025-03-30 00:06:07', NULL, '充值提示', 824, '', 'xitong');
INSERT INTO `common_info` VALUES (1042, '2025-03-19 19:11:14', NULL, '企业服务类型', 1042, '', 'xitong');

-- ----------------------------
-- Table structure for company
-- ----------------------------
DROP TABLE IF EXISTS `company`;
CREATE TABLE `company`  (
  `company_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '公司id',
  `company_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '公司名称',
  `company_user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系人',
  `company_user_phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '电话',
  `company_province` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '省',
  `company_city` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '市',
  `company_district` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '区',
  `company_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '详细地址',
  `company_cover_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '封面图',
  `company_details_img` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '详情图',
  `company_details` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '公司介绍',
  `status` int(255) NULL DEFAULT NULL COMMENT '状态 1正常 2关闭',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `user_id` int(11) NULL DEFAULT NULL,
  `longitude` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `latitude` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `company_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '企业类型 1普通 2理事',
  `company_service_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '服务类型',
  PRIMARY KEY (`company_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of company
-- ----------------------------

-- ----------------------------
-- Table structure for company_people
-- ----------------------------
DROP TABLE IF EXISTS `company_people`;
CREATE TABLE `company_people`  (
  `company_position_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '公司岗位人员id',
  `company_id` int(11) NULL DEFAULT NULL COMMENT '公司id',
  `company_position_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '公司岗位名称',
  `company_position_user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '岗位用户名',
  `company_position_phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户电话',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`company_position_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 42 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of company_people
-- ----------------------------

-- ----------------------------
-- Table structure for help_classify
-- ----------------------------
DROP TABLE IF EXISTS `help_classify`;
CREATE TABLE `help_classify`  (
  `help_classify_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '帮助中心分类',
  `help_classify_name` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类名称',
  `sort` int(11) NULL DEFAULT NULL COMMENT '排序',
  `parent_id` int(11) NULL DEFAULT NULL COMMENT '上级id',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`help_classify_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 16 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of help_classify
-- ----------------------------
INSERT INTO `help_classify` VALUES (6, '如何查找台球厅?', 0, NULL, '2022-06-20 10:20:33');
INSERT INTO `help_classify` VALUES (8, '用户必须得实名认证吗?实名认证有什么用?', 1, NULL, '2022-06-20 10:20:41');
INSERT INTO `help_classify` VALUES (9, '如何预订球桌?', 2, NULL, '2022-06-20 10:21:06');
INSERT INTO `help_classify` VALUES (10, '怎么购买团购劵呢', 3, NULL, '2023-11-14 16:12:18');
INSERT INTO `help_classify` VALUES (12, '如何开通会员?会员可享受哪些权益?', 6, NULL, '2025-03-31 15:17:14');
INSERT INTO `help_classify` VALUES (13, '台球桌怎么计费?', 4, NULL, '2025-04-02 10:28:35');
INSERT INTO `help_classify` VALUES (14, '用户如何点餐?', 7, NULL, '2025-04-02 10:29:57');
INSERT INTO `help_classify` VALUES (15, '门店如何和商家合作?', 8, NULL, '2025-04-02 10:30:20');

-- ----------------------------
-- Table structure for help_word
-- ----------------------------
DROP TABLE IF EXISTS `help_word`;
CREATE TABLE `help_word`  (
  `help_word_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '帮助文档id',
  `help_word_title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '帮助标题',
  `help_word_content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '帮助文档内容',
  `help_classify_id` int(11) NULL DEFAULT NULL COMMENT '帮助分类id',
  `sort` int(11) NULL DEFAULT NULL COMMENT '排序',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`help_word_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 17 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of help_word
-- ----------------------------
INSERT INTO `help_word` VALUES (3, '已报名的活动可以取消吗', '可以，需要扣除百分之20', 3, 1, '2020-12-12 12:12:12');
INSERT INTO `help_word` VALUES (6, '规则，请查看', '<p>规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看</p>', 5, 0, '2022-06-07');
INSERT INTO `help_word` VALUES (7, '如何查找台球厅?', '<p>1.首页--定位,可展示当前位置最近的台球厅;如下图</p><p><img src=\"https://tu.mianyazuju.com/20250402/8069139d16ff4e18a2a8ab74a21435a9.jpg\"></p><p>2.也可切换门店,选择城市,即可返回选择城市的台球厅列表,选择即可切换绑定</p><p><img src=\"https://tu.mianyazuju.com/20250402/e4f83be0cc184ab9bd6aa4b9df78420e.jpg\"></p><p>3.当前只开通过了部分城市,更多城市等待开通,敬请期待</p><p><br></p>', 6, 1, '2025-04-02 10:25:40');
INSERT INTO `help_word` VALUES (9, '如何实名认证？？？', '<p>1.普通会员可不用进行实名认证;</p><p>2.如果是银卡会员,金卡会员或者黑卡会员,需要进行实名认证,因为涉及到会员权益的发放,生日礼物劵等;</p><p><br></p><p>3.实名认证不做其他用途,请放心提交.</p>', 8, 1, '2025-04-02 15:17:55');
INSERT INTO `help_word` VALUES (10, '用户如何购买及使用团购劵和优惠券呢?', '<p>购买方式1.团购优惠劵可在平台或者第三方平台进行购买后进行核销;</p><p><img src=\"https://tu.mianyazuju.com/20250402/a9279d502d5a4c8c828c310011c0d33a.jpg\"></p><p>购买方式2.可在平台直接购买</p><p><img src=\"https://tu.mianyazuju.com/20250402/4f3d77f057e647cc9bc3f7f5b2af8f5a.jpg\"></p><p>购买方式3:平台赠送,比如用户生日等时期,平台会给符合要求的用户发放一定数量的优惠劵,也会不定时发放优惠劵</p>', 10, 5, '2025-04-02 15:17:55');
INSERT INTO `help_word` VALUES (12, '门店如何和商家合作?', '<p>1.平台后在管理端添加一些谈好的商铺,台球厅可直接绑定添加;</p><p></p><p><br></p>', 15, 2, '2025-04-02 11:07:29');
INSERT INTO `help_word` VALUES (13, '如何预订球桌和开台?', '<p>1.首页选择绑定想去的台球厅;</p><p><img src=\"https://tu.mianyazuju.com/20250402/51f507aff9114a1d934ccda1df3bec2c.jpg\"></p><p>2.黑卡会员有预定的权限,可点击 预约;预约成功后,该台球桌保留15分钟,在期间可开台或者取消预约,根据配置3分钟后预约取消不退预约费用;</p><p><img src=\"https://tu.mianyazuju.com/20250402/4695b23afa26431ab699cc3da124b4de.jpg\"></p><p><img src=\"https://tu.mianyazuju.com/20250402/bd2c729a47cb4c8691eacd8d081919f2.jpg\"></p><p>3.点击立即开台,通过会员卡或者第三方支付成功后,即可开台成功;</p><p>4.当然,也可使用优惠劵进行抵扣,优惠劵抵扣逻辑参照另一文档.</p>', 9, 3, '2025-04-02 16:14:24');
INSERT INTO `help_word` VALUES (14, '台球桌如何计费?', '<p>1.台球桌的计费规格按照设置进行收费;</p><p>2,不同等级会员有不同的折扣,建议您可以先提升会员等级;</p><p>3.超时后,系统会按照分钟计算补费金额,分钟价格也是有不同折扣的哦</p>', 13, 6, '2025-04-02 16:26:29');
INSERT INTO `help_word` VALUES (15, '如何开通会员?会员可享受哪些权益?', '<p>1.用户注册后即为普通会员;</p><p>2.用户充值200即可升级为银卡会员,充值500元即为银卡会员,充值1000元可升级为黑卡会员;</p><p>3.不同等级的会员可享受不同的权益,会员等级越高,可享受的权益越多.</p><p><img src=\"https://tu.mianyazuju.com/20250403/b1cd87c83cd940a49df189d7095cdfaa.png\"></p><p>4.会员等级是按照用户最近6个月的充值金额重新统计的,比如用户去年1.1充值了100元,1,2日充值了100元,则用户升级为了银卡会员,等到明年1.2日,则会统计过去12个月的充值总金额为100,则用户的等级重新核定为普通会员,不无法享受特权,如果这时间用户又充值了100,则用户又会核定为银卡会员.</p>', 12, 7, '2025-04-03 13:16:20');
INSERT INTO `help_word` VALUES (16, '用户如何点餐?', '<p>1.用户开台后可通过小程序的扫一扫功能,扫桌球上的点餐二维码;</p><p>2.用户也可以联系工作人员帮忙点餐;</p><p><img src=\"https://tu.mianyazuju.com/20250402/430e167652474c0aac41c34b7a461fad.jpg\"></p><p>3.如果要进行增加或者减少餐食,可在下单后联系工作人员,或者扫码后加餐;</p><p><img src=\"https://tu.mianyazuju.com/20250402/9292c0084bf4401193b2a252a481ede0.jpg\"></p><p>4.餐食配送上来后,会有专门的工作人员送给您,您可线下结算.</p>', 14, 8, '2025-04-02 15:17:55');

-- ----------------------------
-- Table structure for information
-- ----------------------------
DROP TABLE IF EXISTS `information`;
CREATE TABLE `information`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '信息id',
  `classify_id` int(11) NULL DEFAULT NULL COMMENT '分类',
  `name` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `details` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '内容',
  `title_img` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '封面图',
  `img` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '详情图',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `address` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '地址',
  `longitude` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '经度',
  `latitude` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '纬度',
  `status` int(11) NULL DEFAULT NULL COMMENT '状态 1上架  2下架',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `start_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '活动的开始时间',
  `end_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '活动的截至时间',
  `contact_num` int(11) NULL DEFAULT NULL COMMENT '联系次数',
  `page_view` int(11) NULL DEFAULT NULL COMMENT '浏览量',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '审核内容',
  `active_state` int(11) NULL DEFAULT NULL COMMENT '报名状态 -1不可报名 0待开始 1报名中 2进行中  3已结束',
  `integral` int(11) NULL DEFAULT NULL COMMENT '积分',
  `province` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '省',
  `city` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '市',
  `district` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '区',
  `people_num` int(11) NULL DEFAULT NULL COMMENT '报名人数',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 65 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of information
-- ----------------------------

-- ----------------------------
-- Table structure for invite
-- ----------------------------
DROP TABLE IF EXISTS `invite`;
CREATE TABLE `invite`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '邀请者id',
  `invitee_user_id` int(11) NULL DEFAULT NULL COMMENT '被邀请者id',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '收益',
  `create_time` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `money_type` int(1) NULL DEFAULT NULL COMMENT '1会员2陪玩',
  `state` int(11) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1576 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '邀请信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of invite
-- ----------------------------
INSERT INTO `invite` VALUES (1061, 511, 518, 50.00, '2022-08-19 10:26:24', NULL, 1);

-- ----------------------------
-- Table structure for invite_money
-- ----------------------------
DROP TABLE IF EXISTS `invite_money`;
CREATE TABLE `invite_money`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '收益钱包id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `money_sum` decimal(10, 2) NULL DEFAULT NULL COMMENT '总获取收益',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '当前金额',
  `cash_out` decimal(10, 2) NULL DEFAULT NULL COMMENT '累计提现',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 135 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of invite_money
-- ----------------------------

-- ----------------------------
-- Table structure for message_info
-- ----------------------------
DROP TABLE IF EXISTS `message_info`;
CREATE TABLE `message_info`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '消息id',
  `content` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '内容',
  `create_at` varchar(600) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '创建时间',
  `image` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图片',
  `is_see` varchar(600) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '是否已读',
  `send_state` varchar(600) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '未用到',
  `send_time` varchar(600) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '未用到',
  `state` varchar(600) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '分类',
  `title` varchar(600) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL COMMENT '标题',
  `url` varchar(600) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '地址',
  `type` varchar(600) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '未用到',
  `platform` int(11) NULL DEFAULT NULL COMMENT '来源',
  `user_id` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '用户id',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户名',
  `audit_content` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审核内容',
  `status` int(11) NULL DEFAULT NULL COMMENT '状态',
  `by_user_id` int(11) NULL DEFAULT NULL COMMENT '对方id',
  `platform_id` int(11) NULL DEFAULT NULL COMMENT '来源id',
  `phone` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1968 CHARACTER SET = big5 COLLATE = big5_chinese_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of message_info
-- ----------------------------
INSERT INTO `message_info` VALUES (1005, '第一届码上台球赛', '2025-07-02 10:42:04', NULL, '0', NULL, NULL, '5', '新活动通知', NULL, NULL, NULL, '130', 'n', NULL, 0, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for msg
-- ----------------------------
DROP TABLE IF EXISTS `msg`;
CREATE TABLE `msg`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '短信验证码',
  `phone` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '电话',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `index_name`(`code`, `phone`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = big5 COLLATE = big5_chinese_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of msg
-- ----------------------------

-- ----------------------------
-- Table structure for sign_up
-- ----------------------------
DROP TABLE IF EXISTS `sign_up`;
CREATE TABLE `sign_up`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '报名主键',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '报名人的id',
  `information_id` int(11) NULL DEFAULT NULL COMMENT '活动id',
  `create_time` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `status` int(11) NULL DEFAULT NULL COMMENT '报名状态 1报名 2取消报名 3活动完成',
  `integral` int(11) NULL DEFAULT NULL COMMENT '积分',
  `integral_status` int(11) NULL DEFAULT NULL COMMENT '积分状态 1待到账 2已到账 ',
  `is_send_msg` int(11) NULL DEFAULT NULL,
  `user_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `phone` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 183 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sign_up
-- ----------------------------

-- ----------------------------
-- Table structure for sys_captcha
-- ----------------------------
DROP TABLE IF EXISTS `sys_captcha`;
CREATE TABLE `sys_captcha`  (
  `uuid` char(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'uuid',
  `code` varchar(6) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '验证码',
  `expire_time` datetime NULL DEFAULT NULL COMMENT '过期时间',
  PRIMARY KEY (`uuid`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统验证码' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_captcha
-- ----------------------------
INSERT INTO `sys_captcha` VALUES ('\'', 'c73pm', '2025-03-25 14:50:05');

-- ----------------------------
-- Table structure for sys_config
-- ----------------------------
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `param_key` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'key',
  `param_value` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'value',
  `status` tinyint(4) NULL DEFAULT 1 COMMENT '状态   0：隐藏   1：显示',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `param_key`(`param_key`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统配置信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config` VALUES (1, 'CLOUD_STORAGE_CONFIG_KEY', '{\"aliyunAccessKeyId\":\"\",\"aliyunAccessKeySecret\":\"\",\"aliyunBucketName\":\"\",\"aliyunDomain\":\"\",\"aliyunEndPoint\":\"\",\"aliyunPrefix\":\"\",\"qcloudBucketName\":\"\",\"qcloudDomain\":\"\",\"qcloudPrefix\":\"\",\"qcloudSecretId\":\"\",\"qcloudSecretKey\":\"\",\"qiniuAccessKey\":\"NrgMfABZxWLo5B-YYSjoE8-AZ1EISdi1Z3ubLOeZ\",\"qiniuBucketName\":\"ios-app\",\"qiniuDomain\":\"http://7xqbwh.dl1.z0.glb.clouddn.com\",\"qiniuPrefix\":\"upload\",\"qiniuSecretKey\":\"uIwJHevMRWU0VLxFvgy0tAcOdGqasdtVlJkdy6vV\",\"type\":1}', 0, '云存储配置信息');

-- ----------------------------
-- Table structure for sys_dict
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict`;
CREATE TABLE `sys_dict`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '字典名称',
  `type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '字典类型',
  `code` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '字典码',
  `value` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '字典值',
  `order_num` int(11) NULL DEFAULT 0 COMMENT '排序',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `del_flag` tinyint(4) NULL DEFAULT 0 COMMENT '删除标记  -1：已删除  0：正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `type`(`type`, `code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '数据字典表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict
-- ----------------------------

-- ----------------------------
-- Table structure for sys_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_log`;
CREATE TABLE `sys_log`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户名',
  `operation` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户操作',
  `method` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '请求方法',
  `params` varchar(5000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '请求参数',
  `time` bigint(20) NOT NULL COMMENT '执行时长(毫秒)',
  `ip` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'IP地址',
  `create_date` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1028 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统日志' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_log
-- ----------------------------
INSERT INTO `sys_log` VALUES (1, 'admin', '保存菜单', 'com.sqx.modules.sys.controller.SysMenuController.save()', '[{\"menuId\":32,\"parentId\":0,\"name\":\"用户中心\",\"url\":\"userList\",\"perms\":\"\",\"type\":1,\"icon\":\"geren\",\"orderNum\":0}]', 67, '192.168.1.105', '2020-09-27 14:33:26');

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `menu_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `parent_id` bigint(20) NULL DEFAULT NULL COMMENT '父菜单ID，一级菜单为0',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '菜单名称',
  `url` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '菜单URL',
  `perms` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '授权(多个用逗号分隔，如：user:list,user:create)',
  `type` int(11) NULL DEFAULT NULL COMMENT '类型   0：目录   1：菜单   2：按钮',
  `icon` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '菜单图标',
  `order_num` int(11) NULL DEFAULT NULL COMMENT '排序',
  PRIMARY KEY (`menu_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 389 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '菜单管理' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (2, 0, '管理员列表', 'sys/user', NULL, 1, 'admin', 21);
INSERT INTO `sys_menu` VALUES (3, 0, '角色管理', 'sys/role', NULL, 1, 'role', 22);
INSERT INTO `sys_menu` VALUES (4, 0, '菜单管理', 'sys/menu', NULL, 1, 'menu', 23);
INSERT INTO `sys_menu` VALUES (15, 2, '查看', NULL, 'sys:user:list,sys:user:info', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (16, 2, '新增', NULL, 'sys:user:save,sys:role:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (17, 2, '修改', NULL, 'sys:user:update,sys:role:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (18, 2, '删除', NULL, 'sys:user:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (19, 3, '查看', NULL, 'sys:role:list,sys:role:info', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (20, 3, '新增', NULL, 'sys:role:save,sys:menu:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (21, 3, '修改', NULL, 'sys:role:update,sys:menu:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (22, 3, '删除', NULL, 'sys:role:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (23, 4, '查看', NULL, 'sys:menu:list,sys:menu:info', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (24, 4, '新增', NULL, 'sys:menu:save,sys:menu:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (25, 4, '修改', NULL, 'sys:menu:update,sys:menu:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (26, 4, '删除', NULL, 'sys:menu:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (32, 0, '用户中心', 'userList', '', 1, 'yonghul', 1);
INSERT INTO `sys_menu` VALUES (33, 0, '数据中心', 'home', '', 1, 'shuju', 0);
INSERT INTO `sys_menu` VALUES (41, 0, '消息中心', 'message', '', 1, 'xiaoxi', 2);
INSERT INTO `sys_menu` VALUES (42, 41, '查看', '', 'message:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (43, 41, '消息推送', '', 'message:push', 2, '', 0);
INSERT INTO `sys_menu` VALUES (50, 0, '首页装修', 'bannerList', '', 1, 'shangpin', 5);
INSERT INTO `sys_menu` VALUES (51, 50, '查看', '', 'bannerList:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (52, 50, '添加', '', 'bannerList:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (53, 50, '修改', '', 'bannerList:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (54, 50, '删除', '', 'bannerList:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (57, 0, '系统配置', 'allocationList', '', 1, 'menu', 19);
INSERT INTO `sys_menu` VALUES (58, 57, '查看', '', 'allocationList:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (59, 57, '修改', '', 'allocationList:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (60, 32, '查看', '', 'userList:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (61, 32, '删除', '', 'userList:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (69, 41, '添加', '', 'message:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (70, 41, '修改', '', 'message:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (71, 41, '删除', '', 'message:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (90, 32, '修改积分', '', 'userList:updatejf', 2, '', 0);
INSERT INTO `sys_menu` VALUES (91, 32, '修改用户状态', '', 'userList:updateStatus', 2, '', 0);
INSERT INTO `sys_menu` VALUES (94, 126, '升级配置', 'app', '', 1, 'sql', 9);
INSERT INTO `sys_menu` VALUES (95, 94, '查看', '', 'app:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (96, 94, '添加', '', 'app:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (97, 94, '修改', '', 'app:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (98, 94, '删除', '', 'app:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (105, 32, '修改积分', '', 'userList:updatebl', 2, '', 0);
INSERT INTO `sys_menu` VALUES (144, 0, '资讯管理', 'messageTwo', '', 1, 'renwu', 6);
INSERT INTO `sys_menu` VALUES (145, 144, '查看', '', 'messageTwo:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (146, 144, '添加', '', 'messageTwo:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (147, 144, '修改', '', 'messageTwo:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (148, 144, '删除', '', 'messageTwo:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (171, 32, '修改信息', '', 'userList:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (178, 0, '企业管理', 'merchantList', '', 1, 'order', 4);
INSERT INTO `sys_menu` VALUES (179, 178, '查看', '', 'merchantList:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (180, 178, '添加', '', 'merchantList:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (181, 178, '修改', '', 'merchantList:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (182, 178, '删除', '', 'merchantList:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (206, 0, '注销信息', 'messageZx', '', 1, 'leibie', 3);
INSERT INTO `sys_menu` VALUES (207, 206, '查看', '', 'messageZx:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (208, 206, '注销', '', 'messageZx:shenhe', 2, '', 0);
INSERT INTO `sys_menu` VALUES (241, 178, '结算', '', 'userList:updatejs', 2, '', 0);
INSERT INTO `sys_menu` VALUES (273, 0, '活动管理', 'locality', '', 1, 'ordercenter', 5);
INSERT INTO `sys_menu` VALUES (274, 273, '查看', '', 'signIn:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (369, 0, '报名列表', 'aboutTheBall', '', 1, 'order', 5);
INSERT INTO `sys_menu` VALUES (373, 369, '查看', '', 'aboutTheBall:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (374, 369, '添加', '', 'aboutTheBall:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (375, 369, '修改', '', 'aboutTheBall:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (376, 369, '删除', '', 'aboutTheBall:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (377, 369, '取消', '', 'aboutTheBall:quxiao', 2, '', 0);
INSERT INTO `sys_menu` VALUES (383, 273, '添加', '', 'locality:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (384, 273, '修改', '', 'locality:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (385, 273, '删除', '', 'locality:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (386, 273, '审核', '', 'locality:shenhe', 2, '', 0);
INSERT INTO `sys_menu` VALUES (387, 0, '资讯分类', 'messageThree', '', 1, 'fenleilist', 5);
INSERT INTO `sys_menu` VALUES (388, 387, '查看', '', 'messageThree:list', 2, '', 0);

-- ----------------------------
-- Table structure for sys_oss
-- ----------------------------
DROP TABLE IF EXISTS `sys_oss`;
CREATE TABLE `sys_oss`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `url` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'URL地址',
  `create_date` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '文件上传' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_oss
-- ----------------------------

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `role_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `role_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '角色名称',
  `remark` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `create_user_id` bigint(20) NULL DEFAULT NULL COMMENT '创建者ID',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`role_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, '超级管理员', 'super', 2, '2021-06-04 17:38:28');
INSERT INTO `sys_role` VALUES (4, '普通用户', '普通用户', 14, '2021-09-10 15:33:47');

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `role_id` bigint(20) NULL DEFAULT NULL COMMENT '角色ID',
  `menu_id` bigint(20) NULL DEFAULT NULL COMMENT '菜单ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12187 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色与菜单对应关系' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu` VALUES (6436, 4, 33);
INSERT INTO `sys_role_menu` VALUES (6437, 4, 32);
INSERT INTO `sys_role_menu` VALUES (6438, 4, 60);
INSERT INTO `sys_role_menu` VALUES (6439, 4, 61);
INSERT INTO `sys_role_menu` VALUES (6440, 4, 90);
INSERT INTO `sys_role_menu` VALUES (6441, 4, 91);
INSERT INTO `sys_role_menu` VALUES (6442, 4, 105);
INSERT INTO `sys_role_menu` VALUES (6443, 4, 171);
INSERT INTO `sys_role_menu` VALUES (6450, 4, 42);
INSERT INTO `sys_role_menu` VALUES (6451, 4, 51);
INSERT INTO `sys_role_menu` VALUES (6455, 4, 179);
INSERT INTO `sys_role_menu` VALUES (6458, 4, 145);
INSERT INTO `sys_role_menu` VALUES (6459, 4, 146);
INSERT INTO `sys_role_menu` VALUES (6460, 4, 147);
INSERT INTO `sys_role_menu` VALUES (6463, 4, 58);
INSERT INTO `sys_role_menu` VALUES (6464, 4, 95);
INSERT INTO `sys_role_menu` VALUES (6465, 4, 15);
INSERT INTO `sys_role_menu` VALUES (6466, 4, 19);
INSERT INTO `sys_role_menu` VALUES (6467, 4, 23);
INSERT INTO `sys_role_menu` VALUES (6468, 4, -666666);
INSERT INTO `sys_role_menu` VALUES (6471, 4, 41);
INSERT INTO `sys_role_menu` VALUES (6472, 4, 50);
INSERT INTO `sys_role_menu` VALUES (6474, 4, 178);
INSERT INTO `sys_role_menu` VALUES (6476, 4, 144);
INSERT INTO `sys_role_menu` VALUES (6478, 4, 57);
INSERT INTO `sys_role_menu` VALUES (6479, 4, 126);
INSERT INTO `sys_role_menu` VALUES (6480, 4, 94);
INSERT INTO `sys_role_menu` VALUES (6481, 4, 2);
INSERT INTO `sys_role_menu` VALUES (6482, 4, 3);
INSERT INTO `sys_role_menu` VALUES (6483, 4, 4);
INSERT INTO `sys_role_menu` VALUES (12121, 1, 33);
INSERT INTO `sys_role_menu` VALUES (12122, 1, 32);
INSERT INTO `sys_role_menu` VALUES (12123, 1, 60);
INSERT INTO `sys_role_menu` VALUES (12124, 1, 61);
INSERT INTO `sys_role_menu` VALUES (12125, 1, 90);
INSERT INTO `sys_role_menu` VALUES (12126, 1, 91);
INSERT INTO `sys_role_menu` VALUES (12127, 1, 105);
INSERT INTO `sys_role_menu` VALUES (12128, 1, 171);
INSERT INTO `sys_role_menu` VALUES (12129, 1, 41);
INSERT INTO `sys_role_menu` VALUES (12130, 1, 42);
INSERT INTO `sys_role_menu` VALUES (12131, 1, 43);
INSERT INTO `sys_role_menu` VALUES (12132, 1, 69);
INSERT INTO `sys_role_menu` VALUES (12133, 1, 70);
INSERT INTO `sys_role_menu` VALUES (12134, 1, 71);
INSERT INTO `sys_role_menu` VALUES (12135, 1, 206);
INSERT INTO `sys_role_menu` VALUES (12136, 1, 207);
INSERT INTO `sys_role_menu` VALUES (12137, 1, 208);
INSERT INTO `sys_role_menu` VALUES (12138, 1, 178);
INSERT INTO `sys_role_menu` VALUES (12139, 1, 179);
INSERT INTO `sys_role_menu` VALUES (12140, 1, 180);
INSERT INTO `sys_role_menu` VALUES (12141, 1, 181);
INSERT INTO `sys_role_menu` VALUES (12142, 1, 182);
INSERT INTO `sys_role_menu` VALUES (12143, 1, 241);
INSERT INTO `sys_role_menu` VALUES (12144, 1, 273);
INSERT INTO `sys_role_menu` VALUES (12145, 1, 274);
INSERT INTO `sys_role_menu` VALUES (12146, 1, 383);
INSERT INTO `sys_role_menu` VALUES (12147, 1, 384);
INSERT INTO `sys_role_menu` VALUES (12148, 1, 385);
INSERT INTO `sys_role_menu` VALUES (12149, 1, 386);
INSERT INTO `sys_role_menu` VALUES (12150, 1, 50);
INSERT INTO `sys_role_menu` VALUES (12151, 1, 51);
INSERT INTO `sys_role_menu` VALUES (12152, 1, 52);
INSERT INTO `sys_role_menu` VALUES (12153, 1, 53);
INSERT INTO `sys_role_menu` VALUES (12154, 1, 54);
INSERT INTO `sys_role_menu` VALUES (12155, 1, 369);
INSERT INTO `sys_role_menu` VALUES (12156, 1, 373);
INSERT INTO `sys_role_menu` VALUES (12157, 1, 374);
INSERT INTO `sys_role_menu` VALUES (12158, 1, 375);
INSERT INTO `sys_role_menu` VALUES (12159, 1, 376);
INSERT INTO `sys_role_menu` VALUES (12160, 1, 377);
INSERT INTO `sys_role_menu` VALUES (12161, 1, 387);
INSERT INTO `sys_role_menu` VALUES (12162, 1, 388);
INSERT INTO `sys_role_menu` VALUES (12163, 1, 144);
INSERT INTO `sys_role_menu` VALUES (12164, 1, 145);
INSERT INTO `sys_role_menu` VALUES (12165, 1, 146);
INSERT INTO `sys_role_menu` VALUES (12166, 1, 147);
INSERT INTO `sys_role_menu` VALUES (12167, 1, 148);
INSERT INTO `sys_role_menu` VALUES (12168, 1, 57);
INSERT INTO `sys_role_menu` VALUES (12169, 1, 58);
INSERT INTO `sys_role_menu` VALUES (12170, 1, 59);
INSERT INTO `sys_role_menu` VALUES (12171, 1, 2);
INSERT INTO `sys_role_menu` VALUES (12172, 1, 15);
INSERT INTO `sys_role_menu` VALUES (12173, 1, 16);
INSERT INTO `sys_role_menu` VALUES (12174, 1, 17);
INSERT INTO `sys_role_menu` VALUES (12175, 1, 18);
INSERT INTO `sys_role_menu` VALUES (12176, 1, 3);
INSERT INTO `sys_role_menu` VALUES (12177, 1, 19);
INSERT INTO `sys_role_menu` VALUES (12178, 1, 20);
INSERT INTO `sys_role_menu` VALUES (12179, 1, 21);
INSERT INTO `sys_role_menu` VALUES (12180, 1, 22);
INSERT INTO `sys_role_menu` VALUES (12181, 1, 4);
INSERT INTO `sys_role_menu` VALUES (12182, 1, 23);
INSERT INTO `sys_role_menu` VALUES (12183, 1, 24);
INSERT INTO `sys_role_menu` VALUES (12184, 1, 25);
INSERT INTO `sys_role_menu` VALUES (12185, 1, 26);
INSERT INTO `sys_role_menu` VALUES (12186, 1, -666666);

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `user_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '用户名',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '密码',
  `salt` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '盐',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `mobile` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手机号',
  `status` tinyint(4) NULL DEFAULT NULL COMMENT '状态  0：禁用   1：正常',
  `create_user_id` bigint(20) NULL DEFAULT NULL COMMENT '创建者ID',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `inviter_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`user_id`) USING BTREE,
  UNIQUE INDEX `username`(`username`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 20 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统用户' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 'admin', '484613ca721ca5e1945ae50fb75e400ec09d85f5cbd1c56505ebd2771f74aa8d', 'YKJpTRPDurwTYVsIhd0P', 'root@163.com', '13612345678', 1, 2, '2016-11-11 11:11:11', NULL);

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户ID',
  `role_id` bigint(20) NULL DEFAULT NULL COMMENT '角色ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 55 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户与角色对应关系' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (2, 4, 1);
INSERT INTO `sys_user_role` VALUES (3, 5, 1);
INSERT INTO `sys_user_role` VALUES (5, 7, 1);
INSERT INTO `sys_user_role` VALUES (7, 9, 1);
INSERT INTO `sys_user_role` VALUES (8, 8, 1);
INSERT INTO `sys_user_role` VALUES (10, 11, 1);
INSERT INTO `sys_user_role` VALUES (20, 10, 1);
INSERT INTO `sys_user_role` VALUES (22, 2, 1);
INSERT INTO `sys_user_role` VALUES (33, 15, 1);
INSERT INTO `sys_user_role` VALUES (40, 1, 1);
INSERT INTO `sys_user_role` VALUES (44, 13, 1);
INSERT INTO `sys_user_role` VALUES (45, 14, 1);
INSERT INTO `sys_user_role` VALUES (47, 15, 1);
INSERT INTO `sys_user_role` VALUES (48, 16, 1);
INSERT INTO `sys_user_role` VALUES (50, 12, 1);
INSERT INTO `sys_user_role` VALUES (51, 6, 1);
INSERT INTO `sys_user_role` VALUES (52, 17, 1);
INSERT INTO `sys_user_role` VALUES (53, 18, 1);
INSERT INTO `sys_user_role` VALUES (54, 19, 1);

-- ----------------------------
-- Table structure for sys_user_token
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_token`;
CREATE TABLE `sys_user_token`  (
  `user_id` bigint(20) NOT NULL,
  `token` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'token',
  `expire_time` datetime NULL DEFAULT NULL COMMENT '过期时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`user_id`) USING BTREE,
  UNIQUE INDEX `token`(`token`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统用户Token' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_token
-- ----------------------------
INSERT INTO `sys_user_token` VALUES (1, '81b9ffddcb36c0c521e86147be757bd1', '2022-06-25 04:23:38', '2022-06-24 16:23:38');

-- ----------------------------
-- Table structure for tb_user
-- ----------------------------
DROP TABLE IF EXISTS `tb_user`;
CREATE TABLE `tb_user`  (
  `user_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '用户id',
  `user_name` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户名',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手机号',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '头像',
  `sex` int(11) NULL DEFAULT NULL COMMENT '性别 1男 2女',
  `age` int(4) NULL DEFAULT NULL COMMENT '年龄',
  `open_id` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '微信小程序openId',
  `wx_open_id` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '微信App  openId',
  `password` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '密码',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新时间',
  `apple_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '苹果id',
  `sys_phone` int(11) NULL DEFAULT NULL COMMENT '手机类型 1安卓 2ios',
  `status` int(11) NULL DEFAULT NULL COMMENT '状态 1正常 2禁用',
  `platform` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '来源 APP 小程序  公众号',
  `jifen` int(11) NULL DEFAULT NULL COMMENT '积分',
  `invitation_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邀请码',
  `inviter_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邀请人邀请码',
  `clientid` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'app推送id',
  `zhi_fu_bao_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支付宝名称',
  `zhi_fu_bao` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支付宝账号',
  `is_authentication` int(11) NULL DEFAULT NULL COMMENT '是否认证',
  `is_send_msg` int(11) NULL DEFAULT NULL COMMENT '是否推送消息',
  `wx_img` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '微信提现图片',
  `msg` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '最近一条信息内容',
  `rate` decimal(10, 2) NULL DEFAULT NULL COMMENT '佣金比例',
  `zhi_rate` decimal(10, 2) NULL DEFAULT NULL COMMENT '直属佣金',
  `fei_rate` decimal(10, 2) NULL DEFAULT NULL COMMENT '非直属佣金',
  `consortia_id` int(11) NULL DEFAULT NULL COMMENT '商家id 未用到',
  `consortia_orders_rate` decimal(10, 2) NULL DEFAULT NULL COMMENT '订单抽成 未用到',
  `consortia_gift_rate` decimal(10, 2) NULL DEFAULT NULL COMMENT '礼物抽成 未用到',
  `user_ip` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户ip',
  `ip_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'ip地址',
  `risk` int(11) NULL DEFAULT NULL COMMENT '是否风险用户',
  `recently_data` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '最近一次登录时间',
  `on_line` int(11) NULL DEFAULT NULL COMMENT '是否在线',
  `is_new_coupon` int(11) NULL DEFAULT NULL COMMENT '是否领取新人优惠券',
  `tearoom_id` int(11) NULL DEFAULT NULL COMMENT '茶室id',
  `is_shop` int(11) NULL DEFAULT NULL COMMENT '是否是商家 1是',
  `is_rate` int(11) NULL DEFAULT NULL COMMENT '是否是推送用户 1是',
  `create_count` int(11) NULL DEFAULT NULL COMMENT '发布次数',
  `vip_index` int(11) NULL DEFAULT NULL COMMENT '会员等级',
  `is_sys_vip` int(11) NULL DEFAULT NULL COMMENT '是否是系统设置会员等级 1是',
  `birthday` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '生日',
  `user_background_image` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '背景图',
  `province` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '省份',
  `city` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '城市',
  `content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '自我介绍',
  `photo` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '相册',
  `credit_score` int(11) NULL DEFAULT NULL COMMENT '信用分',
  `vip_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `member` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1174 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tb_user
-- ----------------------------

-- ----------------------------
-- Table structure for user_certification
-- ----------------------------
DROP TABLE IF EXISTS `user_certification`;
CREATE TABLE `user_certification`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '用户实名认证id',
  `name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '真实姓名',
  `id_number` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '身份证号码',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `create_time` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `front` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '正面照',
  `back` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '反面照',
  `status` int(255) NULL DEFAULT NULL COMMENT '0审核中1审核成功2拒绝',
  `remek` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '说明',
  `update_time` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改时间',
  `birthday` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '出生日期',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 160 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_certification
-- ----------------------------

-- ----------------------------
-- Table structure for user_integral
-- ----------------------------
DROP TABLE IF EXISTS `user_integral`;
CREATE TABLE `user_integral`  (
  `user_id` int(11) NOT NULL COMMENT '用户id',
  `integral_num` int(11) NULL DEFAULT NULL COMMENT '积分数量',
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_integral
-- ----------------------------

-- ----------------------------
-- Table structure for user_integral_details
-- ----------------------------
DROP TABLE IF EXISTS `user_integral_details`;
CREATE TABLE `user_integral_details`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '积分详情id',
  `content` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '内容',
  `classify` int(255) NULL DEFAULT NULL COMMENT '获取类型 1签到2报名',
  `type` int(255) NULL DEFAULT NULL COMMENT '分类 1增加 2减少',
  `num` int(11) NULL DEFAULT NULL COMMENT '数量',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `create_time` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `day` int(11) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1089 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_integral_details
-- ----------------------------
INSERT INTO `user_integral_details` VALUES (1001, '签到获得:100积分', 1, 1, 100, 317, '2023-10-24 10:14:46', 1);

-- ----------------------------
-- Table structure for user_money
-- ----------------------------
DROP TABLE IF EXISTS `user_money`;
CREATE TABLE `user_money`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '钱包id',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '钱包金额',
  `user_id` bigint(11) NULL DEFAULT NULL COMMENT '用户id',
  `shop_money` decimal(11, 2) NULL DEFAULT NULL COMMENT '商家金额',
  `sum_shop_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '商家累计结算金额',
  `invite_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '用户收益金额',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1112 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_money
-- ----------------------------
INSERT INTO `user_money` VALUES (1001, 0.00, 1063, 0.00, 0.00, 0.00);

-- ----------------------------
-- Table structure for user_money_details
-- ----------------------------
DROP TABLE IF EXISTS `user_money_details`;
CREATE TABLE `user_money_details`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '钱包详情id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `by_user_id` int(11) NULL DEFAULT NULL COMMENT '邀请用户id',
  `shop_user_id` int(11) NULL DEFAULT NULL COMMENT '商家用户id',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '标题',
  `classify` int(11) NULL DEFAULT NULL COMMENT '1注册   2购买 3提现',
  `type` int(11) NULL DEFAULT NULL COMMENT '类型（1充值 2.提现）',
  `state` int(11) NULL DEFAULT 1 COMMENT '状态 1待支付 2已到账 3取消',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '金额',
  `content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '内容',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12357 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_money_details
-- ----------------------------

SET FOREIGN_KEY_CHECKS = 1;
