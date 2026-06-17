CREATE TABLE challenges (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    subtitle VARCHAR(255) NOT NULL,
    mode VARCHAR(100) NOT NULL,
    data JSONB NOT NULL,
    author_id BIGINT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP NOT NULL DEFAULT NOW(),
    CONSTRAINT fk_challenges_author FOREIGN KEY (author_id) REFERENCES users(id)
);

CREATE TABLE challenge_ratings (
   id BIGSERIAL PRIMARY KEY,
   value int NOT NULL DEFAULT 0 CHECK ( value >= 1 AND value <= 5),
   challenge_id BIGINT NOT NULL,
   user_id BIGINT NOT NULL,
   created_at TIMESTAMP NOT NULL DEFAULT NOW(),
   CONSTRAINT fk_ratings_challenge FOREIGN KEY (challenge_id) REFERENCES challenges(id),
   CONSTRAINT fk_ratings_user FOREIGN KEY (user_id) REFERENCES users(id),
   CONSTRAINT uq_one_rating_per_user UNIQUE (challenge_id, user_id)
);