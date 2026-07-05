```sql
-- =========================================================
-- USERS TABLE
-- =========================================================

CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,

    name VARCHAR(100) NOT NULL,

    email VARCHAR(150) NOT NULL UNIQUE,

    password VARCHAR(255) NOT NULL,

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- =========================================================
-- PAYMENT CARDS TABLE
-- =========================================================

CREATE TABLE payment_cards (
    id BIGSERIAL PRIMARY KEY,

    user_id BIGINT NOT NULL,

    card_number VARCHAR(20) NOT NULL UNIQUE,

    card_holder_name VARCHAR(100) NOT NULL,

    expiry_date DATE NOT NULL,

    cvv VARCHAR(10) NOT NULL,

    available_balance DECIMAL(15,2) NOT NULL DEFAULT 0,

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_payment_cards_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE,

    CONSTRAINT chk_available_balance
        CHECK (available_balance >= 0)
);

-- =========================================================
-- VIRTUAL CARDS TABLE
-- =========================================================

CREATE TABLE virtual_cards (
    id BIGSERIAL PRIMARY KEY,

    user_id BIGINT NOT NULL,

    payment_card_id BIGINT NOT NULL,

    virtual_card_number VARCHAR(20) NOT NULL UNIQUE,

    spending_limit DECIMAL(15,2) NOT NULL DEFAULT 0,

    spent_amount DECIMAL(15,2) NOT NULL DEFAULT 0,

    expiry_date DATE NOT NULL,

    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_virtual_cards_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_virtual_cards_payment_card
        FOREIGN KEY (payment_card_id)
        REFERENCES payment_cards(id)
        ON DELETE CASCADE,

    CONSTRAINT chk_virtual_card_status
        CHECK (status IN ('ACTIVE', 'BLOCKED', 'EXPIRED')),

    CONSTRAINT chk_spending_limit
        CHECK (spending_limit >= 0),

    CONSTRAINT chk_spent_amount
        CHECK (spent_amount >= 0),

    CONSTRAINT chk_spent_not_exceed_limit
        CHECK (spent_amount <= spending_limit)
);

-- =========================================================
-- TRANSACTIONS TABLE
-- =========================================================

CREATE TABLE transactions (
    id BIGSERIAL PRIMARY KEY,

    user_id BIGINT NOT NULL,

    virtual_card_id BIGINT NOT NULL,

    merchant_name VARCHAR(150) NOT NULL,

    amount DECIMAL(15,2) NOT NULL,

    description VARCHAR(500),

    status VARCHAR(20) NOT NULL,

    failure_reason VARCHAR(255),

    transaction_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_transactions_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_transactions_virtual_card
        FOREIGN KEY (virtual_card_id)
        REFERENCES virtual_cards(id)
        ON DELETE CASCADE,

    CONSTRAINT chk_transaction_status
        CHECK (status IN ('SUCCESS', 'FAILED')),

    CONSTRAINT chk_transaction_amount
        CHECK (amount > 0)
);

-- =========================================================
-- INDEXES
-- =========================================================

-- USERS
CREATE INDEX idx_users_email
ON users(email);

-- PAYMENT CARDS
CREATE INDEX idx_payment_cards_user_id
ON payment_cards(user_id);

CREATE INDEX idx_payment_cards_card_number
ON payment_cards(card_number);

-- VIRTUAL CARDS
CREATE INDEX idx_virtual_cards_user_id
ON virtual_cards(user_id);

CREATE INDEX idx_virtual_cards_payment_card_id
ON virtual_cards(payment_card_id);

CREATE INDEX idx_virtual_cards_status
ON virtual_cards(status);

CREATE INDEX idx_virtual_cards_number
ON virtual_cards(virtual_card_number);

CREATE INDEX idx_virtual_cards_expiry_date
ON virtual_cards(expiry_date);

-- TRANSACTIONS
CREATE INDEX idx_transactions_user_id
ON transactions(user_id);

CREATE INDEX idx_transactions_virtual_card_id
ON transactions(virtual_card_id);

CREATE INDEX idx_transactions_merchant_name
ON transactions(merchant_name);

CREATE INDEX idx_transactions_status
ON transactions(status);

CREATE INDEX idx_transactions_time
ON transactions(transaction_time);

CREATE INDEX idx_transactions_user_status
ON transactions(user_id, status);

CREATE INDEX idx_transactions_user_time
ON transactions(user_id, transaction_time);

CREATE INDEX idx_transactions_virtual_card_time
ON transactions(virtual_card_id, transaction_time);
```
