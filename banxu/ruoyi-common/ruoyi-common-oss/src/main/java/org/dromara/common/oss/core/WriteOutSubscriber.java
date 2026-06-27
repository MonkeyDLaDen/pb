package org.dromara.common.oss.core;

import java.io.IOException;

/**
 * 鍐欏嚭璁㈤槄鍣?
 *
 * @author 绉嬭緸鏈瘨
 */
@FunctionalInterface
public interface WriteOutSubscriber<T> {

    void writeTo(T out) throws IOException;

}
