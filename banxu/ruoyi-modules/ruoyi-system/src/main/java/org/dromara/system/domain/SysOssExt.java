package org.dromara.system.domain;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 闄勪欢鎵╁睍瀛楁瀵硅薄锛堝瓨鍌ㄥ湪 SysOss.ext1 鐨?JSON 瀛楃涓蹭腑锛?
 *
 * @author AprilWind
 */
@Data
public class SysOssExt implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 鎵€灞炰笟鍔＄被鍨嬶紙濡?avatar銆乺eport銆乧ontract锛?
     */
    private String bizType;

    /**
     * 鏂囦欢澶у皬锛堝崟浣嶏細瀛楄妭锛?
     */
    private Long fileSize;

    /**
     * 鏂囦欢绫诲瀷锛圡IME绫诲瀷锛屽 image/png锛?
     */
    private String contentType;

    /**
     * 鏉ユ簮鏍囪瘑锛堝 userUpload銆乻ystemImport锛?
     */
    private String source;

    /**
     * 涓婁紶 IP 鍦板潃锛屼究浜庡璁″拰杩借釜
     */
    private String uploadIp;

    /**
     * 闄勪欢璇存槑鎴栧娉?
     */
    private String remark;

    /**
     * 闄勪欢鏍囩锛屽 ["鍥剧墖", "璇佷欢"]
     */
    private List<String> tags;

    /**
     * 涓氬姟缁戝畾ID锛堝鏌愪笟鍔¤褰旾D锛?
     */
    private String refId;

    /**
     * 缁戝畾涓氬姟绫诲瀷
     */
    private String refType;

    /**
     * 鏄惁涓轰复鏃舵枃浠讹紝鐢ㄤ簬鍖哄垎姝ｅ紡鎴栧緟娓呯悊
     */
    private Boolean isTemp;

    /**
     * 鏂囦欢MD5鍊硷紙鍙敤浜庡幓閲嶆垨鏍￠獙锛?
     */
    private String md5;

}
