CREATE TABLE audit_entries(
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    source varchar(25) NOT NULL,
    event_type varchar(25) NOT NULL,
    payload jsonb NOT NULL,
    creation_time timestamptz NOT NULL,
    chain_position bigint UNIQUE NOT NULL,
    hash_before char(64) NOT NULL,
    hash char(64) UNIQUE NOT NULL
);
