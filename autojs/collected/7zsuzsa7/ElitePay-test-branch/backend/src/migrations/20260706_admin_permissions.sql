ALTER TABLE gateway_admin_users
  ADD COLUMN IF NOT EXISTS display_name VARCHAR(100) NULL AFTER username,
  ADD COLUMN IF NOT EXISTS gpo_user_id VARCHAR(80) NULL AFTER id;

CREATE TABLE IF NOT EXISTS gateway_admin_roles (
  id          BIGINT       NOT NULL AUTO_INCREMENT,
  code        VARCHAR(80)  NOT NULL,
  name        VARCHAR(120) NOT NULL,
  description VARCHAR(255) NULL,
  status      ENUM('active','disabled') NOT NULL DEFAULT 'active',
  is_system   TINYINT(1) NOT NULL DEFAULT 0,
  created_at  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uq_admin_role_code (code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS gateway_admin_permissions (
  code        VARCHAR(120) NOT NULL,
  name        VARCHAR(160) NOT NULL,
  type        ENUM('menu','action','data') NOT NULL DEFAULT 'menu',
  parent_code VARCHAR(120) NULL,
  sort_order  INT NOT NULL DEFAULT 0,
  created_at  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (code),
  KEY idx_admin_perm_parent (parent_code),
  KEY idx_admin_perm_type_sort (type, sort_order)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS gateway_admin_role_permissions (
  role_id         BIGINT       NOT NULL,
  permission_code VARCHAR(120) NOT NULL,
  created_at      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (role_id, permission_code),
  KEY idx_admin_role_perm_code (permission_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS gateway_admin_user_roles (
  admin_user_id BIGINT NOT NULL,
  role_id       BIGINT NOT NULL,
  created_at    DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (admin_user_id, role_id),
  KEY idx_admin_user_role_role (role_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO gateway_admin_roles (code, name, description, is_system)
VALUES
  ('super_admin', '超级管理员', '拥有 PayGPO 全部菜单和操作权限', 1),
  ('viewer', '观察员', '默认 SSO 角色，仅可查看基础页面，需管理员进一步授权', 1)
ON DUPLICATE KEY UPDATE
  name=VALUES(name),
  description=VALUES(description),
  is_system=VALUES(is_system);
