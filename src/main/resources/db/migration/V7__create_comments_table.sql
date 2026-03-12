DROP TABLE IF EXISTS comments CASCADE;

CREATE TABLE comments (
                       id bigserial PRIMARY KEY,
                       content varchar(255) NOT NULL,
                       post_id bigint references posts(id)
);
