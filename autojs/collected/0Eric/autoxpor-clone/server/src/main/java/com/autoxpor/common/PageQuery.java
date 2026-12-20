package com.autoxpor.common;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

/**
 * Base pagination request: pageNum/pageSize, both 1-based with sane clamps.
 */
@Data
public class PageQuery {

    @Min(value = 1, message = "pageNum must be >= 1")
    private long pageNum = 1;

    @Min(value = 1, message = "pageSize must be >= 1")
    @Max(value = 100, message = "pageSize must be <= 100")
    private long pageSize = 12;

    public long safePageNum() {
        return Math.max(1, pageNum);
    }

    public long safePageSize() {
        long s = Math.max(1, pageSize);
        return Math.min(100, s);
    }
}
