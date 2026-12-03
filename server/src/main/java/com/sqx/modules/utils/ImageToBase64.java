package com.sqx.modules.utils;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Base64;
import javax.net.ssl.*;
import java.security.cert.X509Certificate;

public class ImageToBase64 {


    // 在调用getImageAsBase64前添加以下代码
    static {
        try {
            // 创建信任所有证书的信任管理器
            TrustManager[] trustAllCerts = new TrustManager[]{
                    new X509TrustManager() {
                        public X509Certificate[] getAcceptedIssuers() { return null; }
                        public void checkClientTrusted(X509Certificate[] certs, String authType) {}
                        public void checkServerTrusted(X509Certificate[] certs, String authType) {}
                    }
            };

            // 安装信任管理器
            SSLContext sc = SSLContext.getInstance("SSL");
            sc.init(null, trustAllCerts, new java.security.SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());

            // 允许所有主机名验证
            HostnameVerifier allHostsValid = (hostname, session) -> true;
            HttpsURLConnection.setDefaultHostnameVerifier(allHostsValid);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 从网络URL读取图片并转换为Base64编码
     * @param imageUrl 图片的网络URL
     * @return 包含Base64编码字符串的结果对象
     */
    public static ImageBase64Result getImageAsBase64(String imageUrl) {
        try {
            URL url = new URL(imageUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            // 检查HTTP响应码
            int responseCode = connection.getResponseCode();
            if (responseCode != HttpURLConnection.HTTP_OK) {
                return new ImageBase64Result(false, "HTTP请求失败，状态码: " + responseCode, null);
            }

            // 获取Content-Type
            String contentType = connection.getContentType();
            if (contentType == null || !contentType.startsWith("image/")) {
                return new ImageBase64Result(false, "URL不指向有效的图片资源", null);
            }

            // 读取图片数据
            try (BufferedInputStream in = new BufferedInputStream(connection.getInputStream());
                 ByteArrayOutputStream out = new ByteArrayOutputStream()) {

                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = in.read(buffer)) != -1) {
                    out.write(buffer, 0, bytesRead);
                }

                // 转换为Base64
                byte[] imageBytes = out.toByteArray();
                String base64Image = Base64.getEncoder().encodeToString(imageBytes);

                // 获取图片格式（如jpeg、png）
                String imageFormat = contentType.substring(contentType.indexOf('/') + 1);

                return new ImageBase64Result(true, "成功", base64Image, imageFormat);
            }
        } catch (IOException e) {
            return new ImageBase64Result(false, "IO异常: " + e.getMessage(), null);
        } catch (Exception e) {
            return new ImageBase64Result(false, "未知异常: " + e.getMessage(), null);
        }
    }

    /**
     * 包含Base64转换结果的内部类
     */
    public static class ImageBase64Result {
        private final boolean success;
        private final String message;
        private final String base64Image;
        private final String imageFormat;

        public ImageBase64Result(boolean success, String message, String base64Image) {
            this(success, message, base64Image, null);
        }

        public ImageBase64Result(boolean success, String message, String base64Image, String imageFormat) {
            this.success = success;
            this.message = message;
            this.base64Image = base64Image;
            this.imageFormat = imageFormat;
        }

        public boolean isSuccess() {
            return success;
        }

        public String getMessage() {
            return message;
        }

        public String getBase64Image() {
            return base64Image;
        }

        public String getImageFormat() {
            return imageFormat;
        }

        /**
         * 获取完整的Data URI格式
         * @return 如 "data:image/jpeg;base64,/9j/4AAQSkZJRgABAQEASABIAAD..."
         */
        public String toDataUri() {
            if (!success || base64Image == null || imageFormat == null) {
                return null;
            }
            return "data:image/" + imageFormat + ";base64," + base64Image;
        }
    }

    public static void main(String[] args) {
        // 示例：读取一个网络图片
        String imageUrl = "https://tu.mianyazuju.com/20250519/d099622a341046b29fd2eba0a324f6cc.jpeg";
        ImageBase64Result result = getImageAsBase64(imageUrl);

        if (result.isSuccess()) {
            System.out.println("图片格式: " + result.getImageFormat());
            System.out.println("Base64编码长度: " + result.getBase64Image().length());
            System.out.println("Base64编码长度: " + result.getBase64Image());
            System.out.println("Data URI前100个字符: " +
                    (result.toDataUri() != null ? result.toDataUri().substring(0, 100) : "null"));
        } else {
            System.err.println("错误: " + result.getMessage());
        }
    }
}
