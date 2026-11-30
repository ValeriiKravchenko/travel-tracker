CREATE TABLE trips (
id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
place_id BIGINT NOT NULL REFERENCES places (id),
start_date DATE NOT NULL,
rating SMALLINT CHECK (rating BETWEEN 1 AND 5)
);
CREATE INDEX idx_trips_place_id ON trips (place_id);