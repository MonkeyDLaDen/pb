package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.SysOperLogBo;
import org.dromara.system.domain.vo.SysOperLogVo;

import java.util.List;

/**
 * 鎿嶄綔鏃ュ織 鏈嶅姟灞?
 *
 * @author Lion Li
 */
public interface ISysOperLogService {

    /**
     * 鍒嗛〉鏌ヨ鎿嶄綔鏃ュ織鍒楄〃
     *
     * @param operLog   鏌ヨ鏉′欢
     * @param pageQuery 鍒嗛〉鍙傛暟
     * @return 鎿嶄綔鏃ュ織鍒嗛〉鍒楄〃
     */
    TableDataInfo<SysOperLogVo> selectPageOperLogList(SysOperLogBo operLog, PageQuery pageQuery);

    /**
     * 鏂板鎿嶄綔鏃ュ織
     *
     * @param bo 鎿嶄綔鏃ュ織瀵硅薄
     */
    void insertOperlog(SysOperLogBo bo);

    /**
     * 鏌ヨ绯荤粺鎿嶄綔鏃ュ織闆嗗悎
     *
     * @param operLog 鎿嶄綔鏃ュ織瀵硅薄
     * @return 鎿嶄綔鏃ュ織闆嗗悎
     */
    List<SysOperLogVo> selectOperLogList(SysOperLogBo operLog);

    /**
     * 鎵归噺鍒犻櫎绯荤粺鎿嶄綔鏃ュ織
     *
     * @param operIds 闇€瑕佸垹闄ょ殑鎿嶄綔鏃ュ織ID
     * @return 缁撴灉
     */
    int deleteOperLogByIds(Long[] operIds);

    /**
     * 鏌ヨ鎿嶄綔鏃ュ織璇︾粏
     *
     * @param operId 鎿嶄綔ID
     * @return 鎿嶄綔鏃ュ織瀵硅薄
     */
    SysOperLogVo selectOperLogById(Long operId);

    /**
     * 娓呯┖鎿嶄綔鏃ュ織
     */
    void cleanOperLog();
}
