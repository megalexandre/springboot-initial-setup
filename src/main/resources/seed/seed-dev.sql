INSERT INTO person (name, email) VALUES
  ('John Doe', 'john.doe@example.com'),
  ('Maria Silva', 'maria.silva@example.com');

INSERT INTO person (name, email)
SELECT f || ' ' || l, lower(f || '.' || l) || '@example.com'
FROM unnest(ARRAY['Ana','Bruno','Carla','Daniel','Elisa','Fabio','Gabriela','Hugo','Isabela','Jorge',
                  'Karina','Lucas','Marina','Nelson','Olivia','Paulo','Renata','Sergio','Tatiana','Vitor']) AS f
CROSS JOIN unnest(ARRAY['Almeida','Barbosa','Cardoso','Dias','Ferreira','Gomes','Lima','Moreira','Ribeiro','Souza']) AS l;

INSERT INTO phone (number, is_primary, person_id)
SELECT '119' || lpad(id::text, 8, '0'), true, id FROM person WHERE id > 2;

INSERT INTO phone (number, is_primary, person_id)
SELECT '213' || lpad(id::text, 8, '0'), false, id FROM person WHERE id > 2 AND id % 2 = 0;
