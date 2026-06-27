package org.dromara.demo.service;

import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * 瀵煎嚭涓嬫媺妗咵xcel绀轰緥
 *
 * @author Emil.Zhang
 */
public interface IExportExcelService {

    /**
     * 瀵煎嚭涓嬫媺妗?
     *
     * @param response /
     */
    void exportWithOptions(HttpServletResponse response);

    /**
     * 鑷畾涔夊鍑?
     *
     * @param response /
     */
    void customExport(HttpServletResponse response) throws IOException;
}
