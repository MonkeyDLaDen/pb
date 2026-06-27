package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.SysLogininforBo;
import org.dromara.system.domain.vo.SysLogininforVo;

import java.util.List;

/**
 * 绯荤粺璁块棶鏃ュ織鎯呭喌淇℃伅 鏈嶅姟灞?
 *
 * @author Lion Li
 */
public interface ISysLogininforService {

    /**
     * 鍒嗛〉鏌ヨ鐧诲綍鏃ュ織鍒楄〃
     *
     * @param logininfor 鏌ヨ鏉′欢
     * @param pageQuery  鍒嗛〉鍙傛暟
     * @return 鐧诲綍鏃ュ織鍒嗛〉鍒楄〃
     */
    TableDataInfo<SysLogininforVo> selectPageLogininforList(SysLogininforBo logininfor, PageQuery pageQuery);

    /**
     * 鏂板绯荤粺鐧诲綍鏃ュ織
     *
     * @param bo 璁块棶鏃ュ織瀵硅薄
     */
    void insertLogininfor(SysLogininforBo bo);

    /**
     * 鏌ヨ绯荤粺鐧诲綍鏃ュ織闆嗗悎
     *
     * @param logininfor 璁块棶鏃ュ織瀵硅薄
     * @return 鐧诲綍璁板綍闆嗗悎
     */
    List<SysLogininforVo> selectLogininforList(SysLogininforBo logininfor);

    /**
     * 鎵归噺鍒犻櫎绯荤粺鐧诲綍鏃ュ織
     *
     * @param infoIds 闇€瑕佸垹闄ょ殑鐧诲綍鏃ュ織ID
     * @return 缁撴灉
     */
    int deleteLogininforByIds(Long[] infoIds);

    /**
     * 娓呯┖绯荤粺鐧诲綍鏃ュ織
     */
    void cleanLogininfor();
}
