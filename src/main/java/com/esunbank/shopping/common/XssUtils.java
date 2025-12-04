package com.esunbank.shopping.common;

import org.springframework.web.util.HtmlUtils;

public class XssUtils {

    /**
     * 過濾 XSS 危險字元
     * 將特殊字元轉換為 HTML 實體，防止腳本執行
     */
    public static String sanitize(String input) {
        if (input == null) {
            return null;
        }
        // 使用 Spring 內建的 HTML 跳脫工具
        return HtmlUtils.htmlEscape(input);
    }
}
