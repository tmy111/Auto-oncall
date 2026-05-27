package org.example.dto.sse;

import lombok.Getter;
import lombok.Setter;

/**
 * 服务端事件消息 DTO。
 */
@Getter
@Setter
public class SseMessage {

    /**
     * 消息类型
     */
    private String type;

    /**
     * 消息数据
     */
    private String data;

    /**
     * 创建内容消息。
     *
     * @param data 内容数据
     * @return 内容消息
     */
    public static SseMessage content(String data) {
        SseMessage message = new SseMessage();
        message.setType("content");
        message.setData(data);
        return message;
    }

    /**
     * 创建错误消息。
     *
     * @param errorMessage 错误消息
     * @return 错误消息
     */
    public static SseMessage error(String errorMessage) {
        SseMessage message = new SseMessage();
        message.setType("error");
        message.setData(errorMessage);
        return message;
    }

    /**
     * 创建完成消息。
     *
     * @return 完成消息
     */
    public static SseMessage done() {
        SseMessage message = new SseMessage();
        message.setType("done");
        message.setData(null);
        return message;
    }
}
