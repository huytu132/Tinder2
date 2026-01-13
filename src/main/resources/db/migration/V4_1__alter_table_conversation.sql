ALTER TABLE conversations
ADD COLUMN last_message_id BIGINT REFERENCES conversation_messages(id) ON DELETE SET NULL;

ALTER TABLE conversations
ADD COLUMN user1_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE;

ALTER TABLE conversations
ADD COLUMN user2_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE;

CREATE INDEX idx_conversations_user1 ON conversations(user1_id);
CREATE INDEX idx_conversations_user2 ON conversations(user2_id);
