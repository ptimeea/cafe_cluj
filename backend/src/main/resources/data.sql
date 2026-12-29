TRUNCATE TABLE cafe_tags, cafes, tags RESTART IDENTITY;

INSERT INTO cafes (name, address, latitude, longitude, has_wifi, has_sockets, quietness, latte_price, description)
VALUES
    ('Pisica Latte', 'Adresa test 1, Centru', 46.7694, 23.5899, true, true, 4, 14.50, 'Fotolii moi, lumină caldă și o pisică pictată pe perete.'),
    ('Moonbean', 'Adresa test 2, Centru', 46.7713, 23.5877, true, false, 2, 18.00, 'Plină de viață, bună pentru proiecte de grup.'),
    ('Fila și Cafeaua', 'Adresa test 3, Zorilor', 46.7570, 23.5900, true, true, 5, 13.00, 'Rafturi cu cărți și liniște ca la bibliotecă.'),
    ('Rosé Coffee', 'Adresa test 4, Mărăști', 46.7780, 23.6140, false, true, 3, 16.50, 'Colțuri roz, flori uscate și mese mici.'),
    ('Verde Crud', 'Adresa test 5, Gheorgheni', 46.7680, 23.6220, true, false, 4, 12.00, 'Multe plante, ferestre mari și muzică în surdină.');

INSERT INTO tags (name)
VALUES ('cozy'), ('aesthetic'), ('minimalist'), ('vintage'), ('plants'), ('dark academia');

INSERT INTO cafe_tags (cafe_id, tag_id)
VALUES (1, 1), (2, 2), (3, 1), (3, 6), (4, 2), (4, 4), (5, 3), (5, 5);