DROP TABLE IF EXISTS comment_likes CASCADE;
CREATE TABLE comment_likes (
                               id BIGSERIAL PRIMARY KEY,
                               comment_id BIGINT NOT NULL REFERENCES comments(id),
                               user_id BIGINT NOT NULL REFERENCES users(id),
                               CONSTRAINT unique_comment_like UNIQUE (comment_id, user_id)
);