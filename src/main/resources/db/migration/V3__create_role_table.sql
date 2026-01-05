CREATE TABLE roles (
    role_name VARCHAR(50) PRIMARY KEY
);

INSERT INTO roles (role_name) VALUES ('USER'), ('ADMIN');

CREATE TABLE user_roles (
    user_id BIGINT NOT NULL,
    role_name VARCHAR(50) NOT NULL,
    PRIMARY KEY (user_id, role_name),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (role_name) REFERENCES roles(role_name) ON DELETE CASCADE
);

INSERT INTO user_roles VALUES (6, 'ADMIN');

CREATE INDEX idx_user_roles_user ON user_roles(user_id);
