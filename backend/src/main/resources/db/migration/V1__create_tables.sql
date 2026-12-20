CREATE TABLE categories (
    id    BIGSERIAL PRIMARY KEY,
    name  VARCHAR(50) NOT NULL UNIQUE,
    color VARCHAR(7)  NOT NULL DEFAULT '#888888'
);

CREATE TABLE expenses (
    id          BIGSERIAL PRIMARY KEY,
    title       VARCHAR(120)   NOT NULL,
    amount      NUMERIC(10, 2) NOT NULL CHECK (amount > 0),
    category_id BIGINT REFERENCES categories (id) ON DELETE SET NULL,
    spent_on    DATE           NOT NULL DEFAULT CURRENT_DATE,
    created_at  TIMESTAMP      NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_expenses_spent_on ON expenses (spent_on);
