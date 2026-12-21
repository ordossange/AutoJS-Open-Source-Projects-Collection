CREATE TABLE IF NOT EXISTS gpo_protocol_account_tags (
  id INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  protocol_account_id INT UNSIGNED NOT NULL,
  tag VARCHAR(50) NOT NULL,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY uq_protocol_account_tag (protocol_account_id, tag),
  KEY idx_protocol_account_tags_tag (tag),
  CONSTRAINT fk_protocol_account_tags_account
    FOREIGN KEY (protocol_account_id) REFERENCES gpo_protocol_accounts(id)
    ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
