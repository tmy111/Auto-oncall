package org.example.dto.request;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * 聊天请求 DTO。
 */
@Getter
@Setter
public class ChatRequest {

    /**
     * 会话 ID
     */
    @JsonProperty(value = "Id")
    @JsonAlias({"id", "ID"})
    private String id;

    /**
     * 用户问题
     */
    @JsonProperty(value = "Question")
    @JsonAlias({"question", "QUESTION"})
    private String question;
}
