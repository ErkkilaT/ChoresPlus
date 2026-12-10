CREATE TABLE users
(
    email VARCHAR(255) NOT NULL,
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL,
    pswd_hash TEXT NOT NULL,
    active_household_id UUID,
    UNIQUE (email)
);