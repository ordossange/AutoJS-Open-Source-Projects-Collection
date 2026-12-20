package com.autojs.strike.engine;

import com.autojs.strike.model.Finding;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 去重器:基于 ConcurrentHashMap 的签名去重。
 * putIfAbsent 返回 true 才发布,重复发现直接丢弃。
 */
public class FindingDedup {
    private final ConcurrentHashMap<String, Boolean> seen = new ConcurrentHashMap<>();

    /** 返回 true 表示首次出现(应发布),false 表示已存在 */
    public boolean putIfAbsent(Finding f) {
        return seen.putIfAbsent(f.signature(), Boolean.TRUE) == null;
    }

    public int size() {
        return seen.size();
    }

    public void clear() {
        seen.clear();
    }
}
