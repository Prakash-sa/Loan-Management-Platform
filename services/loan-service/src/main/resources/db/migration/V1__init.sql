
CREATE TABLE IF NOT EXISTS loan (
    id BIGSERIAL PRIMARY KEY,
    borrower_id BIGINT NOT NULL,
    principal NUMERIC(14,2) NOT NULL,
    credit_score INT NOT NULL,
    credit_grade VARCHAR(4) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);
