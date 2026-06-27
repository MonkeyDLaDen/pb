package org.dromara.system.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.dromara.common.mybatis.annotation.DataColumn;
import org.dromara.common.mybatis.annotation.DataPermission;
import org.dromara.common.mybatis.core.mapper.BaseMapperPlus;
import org.dromara.system.domain.SysPost;
import org.dromara.system.domain.vo.SysPostVo;

import java.util.List;

/**
 * 宀椾綅淇℃伅 鏁版嵁灞?
 *
 * @author Lion Li
 */
public interface SysPostMapper extends BaseMapperPlus<SysPost, SysPostVo> {

    /**
     * 鍒嗛〉鏌ヨ宀椾綅鍒楄〃
     *
     * @param page         鍒嗛〉瀵硅薄
     * @param queryWrapper 鏌ヨ鏉′欢
     * @return 鍖呭惈宀椾綅淇℃伅鐨勫垎椤电粨鏋?
     */
    @DataPermission({
        @DataColumn(key = "deptName", value = "dept_id"),
        @DataColumn(key = "userName", value = "create_by")
    })
    default Page<SysPostVo> selectPagePostList(Page<SysPost> page, Wrapper<SysPost> queryWrapper) {
        return this.selectVoPage(page, queryWrapper);
    }

    /**
     * 鏌ヨ宀椾綅鍒楄〃
     *
     * @param queryWrapper 鏌ヨ鏉′欢
     * @return 宀椾綅淇℃伅鍒楄〃
     */
    @DataPermission({
        @DataColumn(key = "deptName", value = "dept_id"),
        @DataColumn(key = "userName", value = "create_by")
    })
    default List<SysPostVo> selectPostList(Wrapper<SysPost> queryWrapper) {
        return this.selectVoList(queryWrapper);
    }

    /**
     * 鏍规嵁宀椾綅ID闆嗗悎鏌ヨ宀椾綅鏁伴噺
     *
     * @param postIds 宀椾綅ID鍒楄〃
     * @return 鍖归厤鐨勫矖浣嶆暟閲?
     */
    @DataPermission({
        @DataColumn(key = "deptName", value = "dept_id"),
        @DataColumn(key = "userName", value = "create_by")
    })
    default long selectPostCount(List<Long> postIds) {
        return this.selectCount(new LambdaQueryWrapper<SysPost>().in(SysPost::getPostId, postIds));
    }

    /**
     * 鏍规嵁鐢ㄦ埛ID鏌ヨ鍏跺叧鑱旂殑宀椾綅鍒楄〃
     *
     * @param userId 鐢ㄦ埛ID
     * @return 宀椾綅淇℃伅鍒楄〃
     */
    default List<SysPostVo> selectPostsByUserId(Long userId) {
        return this.selectVoList(new LambdaQueryWrapper<SysPost>()
            .inSql(SysPost::getPostId, "select post_id from sys_user_post where user_id = " + userId));
    }

}
