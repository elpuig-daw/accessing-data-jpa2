INSERT INTO customers (first_name, last_name, email)
VALUES
    ('Linus', 'Torvalds', 'lt@email.com'),
    ('Tim', 'Berners-Lee','tb@email.com'),
    ('Guido', 'van Rossum','gvr@email.com'),
    ('James', 'Gosling','jgos@email.com'),
    ('Bjarne', 'Stroustrup','bst@email.com'),
    ('Ada', 'Lovelace','alove@email.com'),
    ('Grace', 'Hopper','gho@email.com'),
    ('Radia', 'Perlman','rperl@email.com');


INSERT INTO incidents (titol, descripcio, data_obertura, estat, customer_id)
VALUES
    ('Disc dur ple', 'El servidor mostra un avís d''espai insuficient a /var/log', CURRENT_TIMESTAMP, 'OBERT', 1),
    ('Wifi lenta', 'La connexió a la sala de reunions cau constantment.', CURRENT_TIMESTAMP, 'EN_PROGRES', 1),
    ('Pantalla blava', 'L''equip s''ha reiniciat sol després d''una actualització.', '2023-12-01 09:00:00', 'TANCAT', 3);