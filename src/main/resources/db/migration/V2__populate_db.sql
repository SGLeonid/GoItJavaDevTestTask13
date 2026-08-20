
USE space_travel;

INSERT INTO client(name) VALUES
    ('Jason'),
    ('Andrew'),
    ('Max'),
    ('Nicolas'),
    ('Paul'),
    ('John'),
    ('Mary'),
    ('George'),
    ('Antony'),
    ('ForestWizard')
;

INSERT INTO planet(id, name) VALUES
    ('K218B', 'EPIC'),
    ('K186F', 'Kepler'),
    ('GJ3378B', 'Gliese'),
    ('R508B', 'Ross'),
    ('S2398BC', 'Struve')
;

INSERT INTO ticket(created_at, client_id, from_planet_id, to_planet_id) VALUES
    ('2079-08-30T10:40:05Z', 1, 'K218B', 'GJ3378B'),
    ('2079-09-04T12:08:20Z', 3, 'K218B', 'S2398BC'),
    ('2079-09-06T13:33:30Z', 7, 'K218B', 'K186F'),
    ('2079-09-10T11:51:55Z', 1, 'GJ3378B', 'K218B'),
    ('2079-09-15T16:22:10Z', 5, 'GJ3378B', 'K186F'),
    ('2079-09-19T15:14:05Z', 2, 'R508B', 'K218B'),
    ('2079-09-23T17:40:15Z', 7, 'S2398BC', 'GJ3378B'),
    ('2079-10-03T12:04:48Z', 8, 'K218B', 'S2398BC'),
    ('2079-10-21T17:40:38Z', 7, 'GJ3378B', 'S2398BC'),
    ('2079-10-22T18:02:22Z', 10, 'S2398BC', 'GJ3378B')
;