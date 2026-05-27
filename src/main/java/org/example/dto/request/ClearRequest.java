package org.example.dto.request;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * 清空会话请求 DTO。
 */
@Getter
@Setter
public class ClearRequest {

    /**
     * 会话 ID
     */
    @JsonProperty(value = "Id")
    @JsonAlias({"id", "ID"})
    private String id;
}
