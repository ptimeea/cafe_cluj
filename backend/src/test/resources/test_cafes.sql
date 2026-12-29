TRUNCATE TABLE cafe_tags, cafes, tags RESTART IDENTITY;

INSERT INTO cafes (name, address, latitude, longitude, has_wifi, has_sockets, quietness, latte_price, description)
VALUES
    ('Quiet Cozy', 'Test', 46.77, 23.59, true, true, 5, 12.00, 'Test'),
    ('Loud Cozy', 'Test', 46.77, 23.59, true, false, 2, 18.00, 'Test'),
    ('No Wifi Vintage', 'Test', 46.77, 23.59, false, true, 4, 15.00, 'Test'),
    ('Plain', 'Test', 46.77, 23.59, true, false, 3, 20.00, 'Test');

INSERT INTO tags (name) VALUES ('cozy'), ('vintage'), ('plants');

INSERT INTO cafe_tags (cafe_id, tag_id)
VALUES (1, 1), (1, 2), (2, 1), (3, 2), (4, 3);