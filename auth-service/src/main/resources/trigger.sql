CREATE EVENT delete_unverified_accounts
ON SCHEDULE EVERY 1 HOUR
DO
    DELETE FROM users
    WHERE is_verified = FALSE
    AND created_at < NOW() - INTERVAL 24 HOUR;