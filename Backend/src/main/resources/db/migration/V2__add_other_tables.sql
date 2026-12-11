CREATE TABLE households
(
    name VARCHAR(255) NOT NULL,
    id UUID PRIMARY KEY DEFAULT gen_random_uuid()
);



CREATE TABLE household_members
(
    role VARCHAR(20) NOT NULL DEFAULT 'MEMBER',
    household_id UUID NOT NULL,
    user_id UUID NOT NULL,
    PRIMARY KEY (household_id, user_id),
    FOREIGN KEY (household_id) REFERENCES households(id) ON DELETE CASCADE,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);


CREATE TABLE shopping_list_items
(
    name VARCHAR(255) NOT NULL,
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    is_purchased BOOLEAN NOT NULL DEFAULT FALSE,
    quantity INT NOT NULL DEFAULT 1,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    purchased_at TIMESTAMPTZ,
    household_id UUID NOT NULL,
    purchased_by_id UUID,
    added_by_id UUID,
    FOREIGN KEY (household_id) REFERENCES households(id) ON DELETE CASCADE,
    FOREIGN KEY (purchased_by_id) REFERENCES users(id) ON DELETE SET NULL,
    FOREIGN KEY (added_by_id) REFERENCES users(id) ON DELETE SET NULL
);

CREATE TABLE chores
(
    title VARCHAR(255) NOT NULL,
    description TEXT,
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    start_date DATE NOT NULL,
    next_due_date DATE NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    recurrence_type VARCHAR(20) NOT NULL CHECK (recurrence_type IN ('NONE', 'DAILY', 'WEEKLY', 'MONTHLY')),
    recurrence_day_of_week INT,
    recurrence_day_of_month INT,
    recurrence_interval INT NOT NULL DEFAULT 1,
    CHECK (recurrence_interval > 0),
    CHECK (recurrence_day_of_week IS NULL OR recurrence_day_of_week BETWEEN 1 AND 7),
    CHECK (recurrence_day_of_month IS NULL OR recurrence_day_of_month BETWEEN 1 AND 31),
    household_id UUID NOT NULL,
    created_by_id UUID,
    assigned_to_id UUID,
    FOREIGN KEY (household_id) REFERENCES households(id) ON DELETE CASCADE,
    FOREIGN KEY (created_by_id) REFERENCES users(id) ON DELETE SET NULL,
    FOREIGN KEY (assigned_to_id) REFERENCES users(id) ON DELETE SET NULL

);

CREATE TABLE chore_occurrences
(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    completed_at TIMESTAMPTZ,
    due_date DATE NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING' CHECK (status IN ('PENDING', 'COMPLETED', 'SKIPPED')),
    UNIQUE (chore_id, due_date),
    chore_id UUID NOT NULL,
    completed_by_id UUID,
    FOREIGN KEY (completed_by_id) REFERENCES users(id) ON DELETE SET NULL,
    FOREIGN KEY (chore_id) REFERENCES chores(id) ON DELETE CASCADE
);


ALTER TABLE users
    ADD CONSTRAINT fk_users_active_household
        FOREIGN KEY (active_household_id)
            REFERENCES households(id)
            ON DELETE SET NULL;



CREATE INDEX idx_shopping_list_items_household_id
    ON shopping_list_items(household_id);
CREATE INDEX idx_chores_household_id
    ON chores(household_id);
CREATE INDEX idx_chores_assigned_to_id
    ON chores(assigned_to_id);
CREATE INDEX idx_household_members_user_id
    ON household_members(user_id);