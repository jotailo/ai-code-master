package com.liuxuanhui.aicodemaster.common;

import lombok.Data;

import java.io.Serializable;

/**
 * @Author:Liu Xuanhui
 * @Description: 删除请求包装类
 * @DateTime: 2026/4/9 17:35
 * @Component:
 */

@Data
public class DeleteRequest implements Serializable {

    /**
     * id
     */
    private Long id;

    private static final long serialVersionUID = 1L;
}
