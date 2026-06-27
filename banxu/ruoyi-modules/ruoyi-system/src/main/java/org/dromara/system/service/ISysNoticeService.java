package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.SysNoticeBo;
import org.dromara.system.domain.vo.SysNoticeVo;

import java.util.List;

/**
 * 鍏憡 鏈嶅姟灞?
 *
 * @author Lion Li
 */
public interface ISysNoticeService {

    /**
     * 鍒嗛〉鏌ヨ閫氱煡鍏憡鍒楄〃
     *
     * @param notice    鏌ヨ鏉′欢
     * @param pageQuery 鍒嗛〉鍙傛暟
     * @return 閫氱煡鍏憡鍒嗛〉鍒楄〃
     */
    TableDataInfo<SysNoticeVo> selectPageNoticeList(SysNoticeBo notice, PageQuery pageQuery);

    /**
     * 鏌ヨ鍏憡淇℃伅
     *
     * @param noticeId 鍏憡ID
     * @return 鍏憡淇℃伅
     */
    SysNoticeVo selectNoticeById(Long noticeId);

    /**
     * 鏌ヨ鍏憡鍒楄〃
     *
     * @param notice 鍏憡淇℃伅
     * @return 鍏憡闆嗗悎
     */
    List<SysNoticeVo> selectNoticeList(SysNoticeBo notice);

    /**
     * 鏂板鍏憡
     *
     * @param bo 鍏憡淇℃伅
     * @return 缁撴灉
     */
    int insertNotice(SysNoticeBo bo);

    /**
     * 淇敼鍏憡
     *
     * @param bo 鍏憡淇℃伅
     * @return 缁撴灉
     */
    int updateNotice(SysNoticeBo bo);

    /**
     * 鍒犻櫎鍏憡淇℃伅
     *
     * @param noticeId 鍏憡ID
     * @return 缁撴灉
     */
    int deleteNoticeById(Long noticeId);

    /**
     * 鎵归噺鍒犻櫎鍏憡淇℃伅
     *
     * @param noticeIds 闇€瑕佸垹闄ょ殑鍏憡ID
     * @return 缁撴灉
     */
    int deleteNoticeByIds(Long[] noticeIds);
}
