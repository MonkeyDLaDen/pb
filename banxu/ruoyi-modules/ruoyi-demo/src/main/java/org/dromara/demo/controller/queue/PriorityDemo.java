package org.dromara.demo.controller.queue;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 瀹炰綋绫?娉ㄦ剰涓嶅厑璁镐娇鐢ㄥ唴閮ㄧ被 鍚﹀垯浼氭壘涓嶅埌绫?
 *
 * @author Lion Li
 * @version 3.6.0
 * @deprecated 本地队列仅作为示例，生产环境建议使用 MQ。
 */
@Deprecated
@Data
@NoArgsConstructor
public class PriorityDemo implements Comparable<PriorityDemo> {
    private String name;
    private Integer orderNum;

    @Override
    public int compareTo(PriorityDemo other) {
        return Integer.compare(getOrderNum(), other.getOrderNum());
    }
}
