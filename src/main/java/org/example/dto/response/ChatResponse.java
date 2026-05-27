package org.example.dto.response;

import lombok.Getter;
import lombok.Setter;

/**
 * 聊天响应 DTO。
 */
@Getter
@Setter
public class ChatResponse {

    /**
     * 请求是否处理成功
     */
    private boolean success;

    /**
     * 回答内容
     */
    private String answer;

    /**
     * 错误消息
     */
    private String errorMessage;

    /**
     * 创建成功响应。
     *
     * @param answer 回答内容
     * @return 成功的聊天响应
     */
    public static ChatResponse success(String answer) {
        ChatResponse response = new ChatResponse();
        response.setSuccess(true);
        response.setAnswer(answer);
        return response;
    }

    /**
     * 创建错误响应。
     *
     * @param errorMessage 错误消息
     * @return 失败的聊天响应
     */
    public static ChatResponse error(String errorMessage) {
        ChatResponse response = new ChatResponse();
        response.setSuccess(false);
        response.setErrorMessage(errorMessage);
        return response;
    }
}
