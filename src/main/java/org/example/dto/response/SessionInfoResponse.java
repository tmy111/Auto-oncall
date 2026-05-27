package org.example.dto.response;

import lombok.Getter;
import lombok.Setter;

/**
 * 会话信息响应 DTO。
 */
@Getter
@Setter
public class SessionInfoResponse {

    /**
     * 会话 ID
     */
    private String sessionId;

    /**
     * 消息问答对数量
     */
    private int messagePairCount;

    /**
     * 会话创建时间戳
     */
    private long createTime;
}
