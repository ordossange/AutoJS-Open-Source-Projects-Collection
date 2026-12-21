-- 整站权限闸门审计:记录"按规则会被拒"的后台调用(observe 模式放行但记录;strict 模式拒绝并记录)。
-- 权限管理页据此展示各账号/角色近几天缺哪些权限项,补勾后再切 strict。只记拒绝/将被拒,量不大;保留 30 天由 job 清理。
CREATE TABLE IF NOT EXISTS gateway_admin_permission_audit (
  id            BIGINT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
  admin_user_id BIGINT UNSIGNED NULL,
  username      VARCHAR(80)  NULL,
  method        VARCHAR(8)   NOT NULL,
  path          VARCHAR(255) NOT NULL,
  code          VARCHAR(80)  NULL COMMENT '缺的权限项;NULL=接口未登记到映射表',
  kind          VARCHAR(16)  NOT NULL COMMENT 'read|write|unmapped_read|unmapped_write',
  mode          VARCHAR(8)   NOT NULL COMMENT 'observe|strict',
  allowed       TINYINT      NOT NULL DEFAULT 1 COMMENT '1=observe 放行 0=strict 拒绝',
  created_at    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  KEY idx_user_time (admin_user_id, created_at),
  KEY idx_code (code),
  KEY idx_time (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='后台权限闸门审计';
