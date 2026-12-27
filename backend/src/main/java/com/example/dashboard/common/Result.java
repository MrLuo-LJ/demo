package com.example.dashboard.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** API 统一响应结构，data 承载业务数据，msg 提供提示信息。 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> {
    /** 业务状态码，成功时为 200。 */
    private int code;
    /** 响应提示信息。 */
    private String msg;
    /** 响应业务数据。 */
    private T data;

    /** 创建成功响应。 */
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "success", data);
    }
}
