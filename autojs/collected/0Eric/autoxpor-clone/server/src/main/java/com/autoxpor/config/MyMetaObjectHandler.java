package com.autoxpor.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

/**
 * Auto-fills createdAt/updatedAt/createdBy on insert/update with UTC wall-clock.
 * createdBy is filled lazily by controllers when a current user exists.
 */
@Component
public class MyMetaObjectHandler implements MetaObjectHandler {

    private static LocalDateTime utcNow() {
        return LocalDateTime.now(ZoneOffset.UTC);
    }

    @Override
    public void insertFill(MetaObject metaObject) {
        LocalDateTime now = utcNow();
        this.strictInsertFill(metaObject, "createdAt", LocalDateTime.class, now);
        this.strictInsertFill(metaObject, "updatedAt", LocalDateTime.class, now);
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        this.strictUpdateFill(metaObject, "updatedAt", LocalDateTime.class, utcNow());
    }
}
