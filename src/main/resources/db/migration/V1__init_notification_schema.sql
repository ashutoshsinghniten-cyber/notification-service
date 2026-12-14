CREATE TABLE IF NOT EXISTS notifications (
    id              BIGINT       NOT NULL AUTO_INCREMENT,
    customer_id     BIGINT       NOT NULL,
    recipient_email VARCHAR(180) NOT NULL,
    channel         VARCHAR(20)  NOT NULL DEFAULT 'EMAIL',
    subject         VARCHAR(200),
    body            TEXT,
    status          VARCHAR(30)  NOT NULL DEFAULT 'SENT',
    created_at      TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    KEY idx_notifications_customer_id (customer_id),
    KEY idx_notifications_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
