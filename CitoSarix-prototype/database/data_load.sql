SET search_path TO project;

-- TRUNCATE TABLE izvestuvanja, recenzii_kursevi, prisustvo, prijavi_kursevi, sesii_kursevi, kursevi, recenzii_uslugi,
--                rezervacii, rabotni_rasporedi, ponudi_uslugi, tipovi_uslugi, kategorii_uslugi,
--                instruktori, majstori, klienti, korisnici RESTART IDENTITY CASCADE;

INSERT INTO korisnici (korisnik_id, ime, prezime, email, lozinka, telefon, datum_registracija, profilna_slika) VALUES
(1, 'Marko',      'Petrovski',    'marko.petrovski@example.com',      'hash_m1', '070111222', '2025-01-15', 'marko.jpg'),
(2, 'Aleksandar', 'Trajkovski',   'aleksandar.trajkovski@example.com','hash_m2', '070222333', '2025-02-10', 'aleksandar.jpg'),
(3, 'Stefan',     'Dimitrievski', 'stefan.dimitrievski@example.com',  'hash_m3', '070333444', '2025-06-01', NULL),
(4, 'Ana',        'Stojanovska',  'ana.stojanovska@example.com',      'hash_k4', '071444555', '2025-03-01', NULL),
(5, 'Elena',      'Ilievska',     'elena.ilievska@example.com',       'hash_k5', '071555666', '2025-03-05', 'elena.jpg'),
(6, 'Nikola',     'Jovanovski',   'nikola.jovanovski@example.com',    'hash_k6', NULL,        '2025-03-12', NULL),
(7, 'Marija',     'Georgievska',  'marija.georgievska@example.com',   'hash_k7', '072777888', '2025-03-20', NULL),
(8, 'Sasho',      'Mitrevski',    'sasho.mitrevski@example.com',      'hash_m8', '072888999', '2026-05-02', NULL),
(9, 'Bojan',      'Kostovski',    'bojan.kostovski@example.com',      'hash_k9', '075999000', '2026-11-20', NULL),
(10,'Simona',     'Trajanovska',  'simona.trajanovska@example.com',   'hash_k10','075101010', '2026-11-22', NULL);

INSERT INTO klienti (korisnik_id) VALUES (4), (5), (6), (7), (9), (10);

INSERT INTO majstori (korisnik_id, opis, godini_iskustvo, lokacija_rabotenje) VALUES
(1, 'Licenciran elektricar so iskustvo vo rezidencijalni i komercijalni instalacii.', 12, 'Skopje'),
(2, 'Vodoinstalater, brza intervencija i popravki na curenje.',                          8, 'Skopje'),
(3, 'Stolar, izrabotka na mebel po merka i popravka na vrati.',                          15, 'Skopje'),
(8, 'Keramicar, polaganje na plocki i hidroizolacija.',                                   6, 'Skopje');
INSERT INTO instruktori (korisnik_id, datum_steknuvanje_status) VALUES (1, '2026-03-01');

INSERT INTO kategorii_uslugi (kategorija_id, naziv, opis) VALUES
(1, 'Elektricarski uslugi',     'Instalacii, popravki i montaza na elektricni uredi.'),
(2, 'Vodoinstalaterski uslugi', 'Popravki i montaza na vodovodni i kanalizacioni instalacii.'),
(3, 'Stolarski uslugi',         'Izrabotka i popravka na drvena stolarija i mebel.'),
(4, 'Keramicarski uslugi',      'Polaganje na keramicki i drugi oblogi.');

INSERT INTO tipovi_uslugi (tip_usluga_id, kategorija_id, naziv, opis) VALUES
(1, 1, 'Popravka na elektricna instalacija', 'Dijagnostika i popravka na kratok spoj ili neispravna instalacija.'),
(2, 1, 'Montaza na osvetluvanje',            'Montaza na lusteri, spotovi i LED osvetluvanje.'),
(3, 2, 'Popravka na curenje na voda',        'Otstranuvanje na curenje na cevki i slavini.'),
(4, 2, 'Zamena na sifon i slavina',          'Zamena na dotraeni sanitarni delovi.'),
(5, 3, 'Popravka na vrati',                  'Popravka i podesuvanje na vrati i prozorci.'),
(6, 3, 'Izrabotka na plakar po merka',       'Izrabotka i montaza na plakar po merka.'),
(7, 4, 'Polaganje na keramicki plocki',      'Polaganje na plocki na pod ili yid.');

INSERT INTO ponudi_uslugi (ponuda_id, majstor_id, tip_usluga_id, orientaciona_cena, proceneto_vremetraenje, opis_ponuda, aktivna) VALUES
(1, 1, 1,  1500.00,  90, 'Dijagnostika i popravka na instalacija.', TRUE),
(2, 1, 2,   800.00,  60, 'Montaza na do 3 svetilki.',              TRUE),
(3, 2, 3,  1200.00,  60, 'Brza intervencija za curenje.',          TRUE),
(4, 2, 4,  1000.00,  45, NULL,                                      TRUE),
(5, 3, 5,   900.00,  60, 'Podesuvanje i popravka na vrati.',       TRUE),
(6, 3, 6, 15000.00, 480, 'Cenata zavisi od dimenziite.',           TRUE),
(7, 8, 7,   600.00, 240, 'Cena po kvadraten metar.',               TRUE);

INSERT INTO rabotni_rasporedi (raspored_id, majstor_id, dostapen, datum_pochetok, vreme_pochetok, datum_kraj, vreme_kraj) VALUES
(1,  1, TRUE,  '2026-11-05', '08:00', '2026-11-05', '16:00'),
(2,  2, TRUE,  '2026-11-12', '09:00', '2026-11-12', '17:00'),
(3,  3, TRUE,  '2026-11-25', '08:00', '2026-11-25', '14:00'),
(4,  8, TRUE,  '2027-06-18', '08:00', '2027-06-18', '16:00'),
(5,  1, TRUE,  '2027-06-15', '08:00', '2027-06-15', '16:00'),
(6,  2, TRUE,  '2026-12-08', '09:00', '2026-12-08', '17:00'),
(7,  1, FALSE, '2026-12-24', '08:00', '2026-12-26', '16:00'),
(8,  2, FALSE, '2026-12-15', '09:00', '2026-12-15', '13:00'),
(9,  3, FALSE, '2026-12-30', '08:00', '2027-01-04', '14:00'),
(10, 1, TRUE,  '2027-06-16', '08:00', '2027-06-16', '16:00'),
(11, 2, TRUE,  '2026-12-17', '09:00', '2026-12-17', '17:00'),
(12, 3, TRUE,  '2027-06-18', '08:00', '2027-06-18', '14:00'),
(13, 1, TRUE,  '2027-06-22', '08:00', '2027-06-22', '16:00'),
(14, 8, TRUE,  '2026-12-10', '08:00', '2026-12-10', '16:00');
INSERT INTO rabotni_rasporedi (raspored_id, majstor_id, dostapen, datum_pochetok, vreme_pochetok, datum_kraj, vreme_kraj)
SELECT 100 + n, 1, TRUE, DATE '2025-04-02' + 7 * (n - 1), '08:00', DATE '2025-04-02' + 7 * (n - 1), '16:00'
FROM generate_series(1, 31) AS n;

INSERT INTO rezervacii (rezervacija_id, klient_id, ponuda_id, raspored_id, datum_kreiranje, status,
                         proceneta_cena, konecna_cena, opis_problem, ulica, broj, grad,
                         proceneto_vremetraenje, datum_pochetok, vreme_pochetok) VALUES
(1, 4, 1, 1,  '2026-11-02 18:15', 'REALIZIRANA',            1500.00, 1600.00, 'Kratok spoj vo dnevna soba',   'Partizanska',     '12', 'Skopje',  90, '2026-11-05', '09:00'),
(2, 5, 3, 2,  '2026-11-10 08:30', 'REALIZIRANA',            1200.00, 1200.00, 'Curi cevka pod sudoper',       'Ilindenska',      '5',  'Skopje',  60, '2026-11-12', '10:00'),
(3, 6, 5, 3,  '2026-11-20 19:40', 'REALIZIRANA',             900.00,  900.00, 'Vratata ne se zatvora',        'Vodnjanska',      '23', 'Skopje',  60, '2026-11-25', '09:00'),
(4, 7, 7, 4,  '2026-12-01 09:30', 'POTVRDENA',               600.00,    NULL, 'Polaganje plocki vo bania',    'Bulevar Ilinden', '40', 'Skopje', 240, '2027-06-18', '08:00'),
(5, 4, 2, 5,  '2026-12-05 17:20', 'CEKA_POTVRDA_OD_KLIENT',  800.00,    NULL, 'Montaza na tri svetilki',      'Partizanska',     '12', 'Skopje',  60, '2027-06-15', '10:00'),
(6, 5, 4, 6,  '2026-12-03 13:10', 'ODBIENA',                 NULL,    NULL, NULL,                           'Ilindenska',      '5',  'Skopje',  45, '2026-12-08', '11:00'),
(7, 6, 5, 12, '2026-12-12 20:05', 'VO_ISCEKUVANJE',            NULL,    NULL, 'Vratata na terasata skripi',   'Vodnjanska',      '23', 'Skopje',  60, '2027-06-18', '09:00'),
(8, 7, 4, 11, '2026-12-09 10:00', 'ODBIENA',               1100.00,    NULL, 'Zamena na slavina vo kujna',   'Bulevar Ilinden', '40', 'Skopje',  60, '2026-12-17', '10:00'),
(9, 5, 1, 10, '2026-12-08 16:45', 'OTKAZANA',               1500.00,    NULL, 'Iskluchuva osiguruvac',        'Ilindenska',      '5',  'Skopje',  90, '2027-06-16', '09:00'),
(10, 6, 7, 4, '2026-11-30 21:10', 'TERMIN_NEDOSTAPEN',      600.00,    NULL, 'Plocki vo hodnik',             'Vodnjanska',      '23', 'Skopje', 240, '2027-06-18', '09:00'),
(11, 6, 1, 13, '2026-12-14 11:00', 'POTVRDENA',             1500.00,    NULL, 'Zamena na razvodna tabla',     'Vodnjanska',      '23', 'Skopje',  90, '2027-06-22', '10:00'),
(12, 7, 7, 14, '2026-12-05 10:00', 'POTVRDENA',              600.00,    NULL, 'Polaganje plocki vo kujna',    'Bulevar Ilinden', '40', 'Skopje', 240, '2026-12-10', '08:00');
INSERT INTO rezervacii (rezervacija_id, klient_id, ponuda_id, raspored_id, datum_kreiranje, status,
                         proceneta_cena, konecna_cena, opis_problem, ulica, broj, grad,
                         proceneto_vremetraenje, datum_pochetok, vreme_pochetok)
SELECT 100 + n,
       a.klient_id,
       CASE WHEN n % 2 = 0 THEN 2 ELSE 1 END,
       100 + n,
       (DATE '2025-04-02' + 7 * (n - 1) - 3) + TIME '18:00',
       'REALIZIRANA',
       CASE WHEN n % 2 = 0 THEN 800.00 ELSE 1500.00 END,
       CASE WHEN n % 2 = 0 THEN 800.00 ELSE 1500.00 + (n % 3) * 100 END,
       CASE WHEN n % 2 = 0 THEN 'Montaza na svetilki' ELSE 'Problem so elektricnata instalacija' END,
       a.ulica, a.broj, 'Skopje',
       CASE WHEN n % 2 = 0 THEN 60 ELSE 90 END,
       DATE '2025-04-02' + 7 * (n - 1),
       '09:00'
FROM generate_series(1, 31) AS n
JOIN (VALUES (4, 'Partizanska', '12'), (5, 'Ilindenska', '5'),
             (6, 'Vodnjanska', '23'),  (7, 'Bulevar Ilinden', '40')) AS a(klient_id, ulica, broj)
  ON a.klient_id = 4 + (n % 4);

INSERT INTO recenzii_uslugi (recenzija_id, rezervacija_id, avtor_id, ocenet_id, ocena, komentar, datum_recenzija) VALUES
(1, 1, 4, 1, 10, 'Brz i profesionalen.',                '2026-11-06 10:20'),
(2, 1, 1, 4,  9, 'Uredna i tocna klientka.',            '2026-11-06 17:05'),
(3, 2, 5, 2,  9, 'Problemot e reshen za kratko vreme.', '2026-11-13 09:15'),
(4, 3, 6, 3,  8, NULL,                                   '2026-11-26 21:30');
INSERT INTO recenzii_uslugi (recenzija_id, rezervacija_id, avtor_id, ocenet_id, ocena, komentar, datum_recenzija)
SELECT 100 + n, r.rezervacija_id, r.klient_id, 1,
       CASE WHEN n % 5 = 0 THEN 9 ELSE 10 END,
       NULL,
       r.datum_pochetok + TIME '20:00'
FROM generate_series(1, 31, 2) AS n
JOIN rezervacii r ON r.rezervacija_id = 100 + n;

INSERT INTO kursevi (kurs_id, instruktor_id, kategorija_id, naziv, opis, cena, maks_broj_ucesnici, min_broj_uchesnici,
                  nivo_slozenost, status_kurs, ulica, broj, grad) VALUES
(1, 1, 1, 'Osnovi na elektricni instalacii',     'Prakticen kurs za osnovni elektricni instalacii.',  4500.00, 10, 2, 'POCETNO',  'ZAVRSEN',        'Vasil Gjorgov', '15', 'Skopje'),
(2, 1, 1, 'Pametni domovi i napredno povrzuvanje','Napreden kurs za pametni instalacii.',              7000.00,  8, 3, 'NAPREDNO', 'ZAKAZAN',        'Vasil Gjorgov', '15', 'Skopje'),
(3, 1, 1, 'LED osvetluvanje vo praksa',          'Kurs za planiranje i montaza na LED osvetluvanje.', 3000.00, 12, 4, 'SREDNO',   'SOBIRA_PRIJAVI', 'Vasil Gjorgov', '15', 'Skopje');
INSERT INTO sesii_kursevi (sesija_id, kurs_id, datum_pochetok, vreme_pochetok, vremetraenje) VALUES
(1, 1, '2026-11-14', '17:00', 180),
(2, 1, '2026-11-15', '17:00', 180),
(3, 1, '2026-11-21', '17:00', 180),
(4, 2, '2027-01-16', '10:00', 240),
(5, 2, '2027-01-23', '10:00', 240);

INSERT INTO prijavi_kursevi (prijava_id, klient_id, kurs_id, datum_prijava, status) VALUES
(1, 4, 1, '2026-11-01 11:00', 'PRIFATENA'),
(2, 5, 1, '2026-11-01 14:30', 'PRIFATENA'),
(3, 6, 2, '2026-12-06 16:45', 'VO_ISCEKUVANJE'),
(4, 7, 1, '2026-11-02 08:10', 'ODBIENA'),
(5, 4, 2, '2026-12-01 12:00', 'PRIFATENA'),
(6, 5, 2, '2026-12-02 09:20', 'PRIFATENA'),
(7, 7, 2, '2026-12-03 18:40', 'PRIFATENA'),
(8, 6, 1, '2026-11-03 10:00', 'OTKAZANA'),
(9, 5, 3, '2026-12-11 19:30', 'VO_ISCEKUVANJE');
INSERT INTO prijavi_kursevi (prijava_id, klient_id, kurs_id, datum_prijava, status) VALUES
(101, 6,  3, '2026-12-09 10:15', 'PRIFATENA'),
(102, 7,  3, '2026-12-09 18:20', 'PRIFATENA'),
(103, 9,  3, '2026-12-10 12:00', 'PRIFATENA'),
(104, 10, 3, '2026-12-10 16:40', 'PRIFATENA');
INSERT INTO prisustvo (prijava_id, sesija_id, prisuten) VALUES
(1, 1, TRUE), (1, 2, TRUE), (1, 3, TRUE),
(2, 1, TRUE), (2, 2, TRUE), (2, 3, TRUE);

INSERT INTO recenzii_kursevi (recenzija_kurs_id, prijava_id, ocena, komentar, datum_recenzija) VALUES
(1, 2, 10, 'Odlicen kurs, mnogu praktichna rabota.', '2026-11-22 12:00');

INSERT INTO izvestuvanja (izvestuvanje_id, primac_id, rezervacija_id, prijava_id, naslov, poraka, tip, datum_isprakjanje, procitano) VALUES
(1,  1, 1,    NULL, 'Novo baranje za rezervacija', 'Imate novo baranje za rezervacija.',                     'NOVA_REZERVACIJA',   '2026-11-02 18:15', TRUE),
(2,  4, 1,    NULL, 'Ponuda za rezervacija',       'Majstorot predlozi cena i vremetraenje za vasata rezervacija.', 'PONUDA_REZERVACIJA', '2026-11-02 19:00', TRUE),
(3,  4, 1,    NULL, 'Rezervacijata e potvrdena',   'Vasata rezervacija e potvrdena.',                        'ODLUKA_REZERVACIJA', '2026-11-02 20:10', TRUE),
(4,  8, 4,    NULL, 'Novo baranje za rezervacija', 'Imate novo baranje za rezervacija.',                     'NOVA_REZERVACIJA',   '2026-12-01 09:30', TRUE),
(5,  7, 4,    NULL, 'Ponuda za rezervacija',       'Majstorot predlozi cena i vremetraenje za vasata rezervacija.', 'PONUDA_REZERVACIJA', '2026-12-01 12:00', TRUE),
(6,  7, 4,    NULL, 'Rezervacijata e potvrdena',   'Vasata rezervacija e potvrdena.',                        'ODLUKA_REZERVACIJA', '2026-12-02 08:40', FALSE),
(7,  1, 5,    NULL, 'Novo baranje za rezervacija', 'Imate novo baranje za rezervacija.',                     'NOVA_REZERVACIJA',   '2026-12-05 17:20', TRUE),
(8,  4, 5,    NULL, 'Ponuda za rezervacija',       'Majstorot predlozi cena i vremetraenje za vasata rezervacija.', 'PONUDA_REZERVACIJA', '2026-12-06 10:05', FALSE),
(9,  5, 6,    NULL, 'Rezervacijata e odbiena',     'Majstorot ja odbi vasata rezervacija.',                  'ODLUKA_REZERVACIJA', '2026-12-04 11:00', TRUE),
(10, 2, 8,    NULL, 'Ponudata e odbiena',          'Klientot ja odbi predlozenata cena.',                    'ODLUKA_REZERVACIJA', '2026-12-11 09:15', FALSE),
(11, 3, 7,    NULL, 'Novo baranje za rezervacija', 'Imate novo baranje za rezervacija.',                     'NOVA_REZERVACIJA',   '2026-12-12 20:05', FALSE),
(12, 1, NULL, 3,    'Nova prijava za kurs',        'Imate nova prijava za kursot.',                          'NOVA_PRIJAVA',       '2026-12-06 16:45', FALSE),
(13, 4, NULL, 1,    'Prijavata e prifatena',       'Vasata prijava za kursot e prifatena.',                  'ODLUKA_PRIJAVA',     '2026-11-02 09:00', TRUE),
(14, 7, NULL, 4,    'Prijavata e odbiena',         'Vasata prijava za kursot e odbiena.',                    'ODLUKA_PRIJAVA',     '2026-11-02 12:30', TRUE),
(15, 1, NULL, 9,    'Nova prijava za kurs',        'Imate nova prijava za kursot.',                          'NOVA_PRIJAVA',       '2026-12-11 19:30', FALSE),
(16, 8, 10,   NULL, 'Novo baranje za rezervacija', 'Imate novo baranje za rezervacija.',                     'NOVA_REZERVACIJA',   '2026-11-30 21:10', TRUE),
(17, 6, 10,   NULL, 'Ponuda za rezervacija',       'Majstorot predlozi cena i vremetraenje za vasata rezervacija.', 'PONUDA_REZERVACIJA', '2026-12-01 12:30', TRUE),
(18, 6, 10,   NULL, 'Terminot ne e dostapen',      'Izbraniot termin vo megjuvreme e zafaten. Izberete nov termin.', 'ODLUKA_REZERVACIJA', '2026-12-03 10:15', FALSE);

SELECT setval(pg_get_serial_sequence('korisnici','korisnik_id'),             (SELECT MAX(korisnik_id) FROM korisnici));
SELECT setval(pg_get_serial_sequence('kategorii_uslugi','kategorija_id'),  (SELECT MAX(kategorija_id) FROM kategorii_uslugi));
SELECT setval(pg_get_serial_sequence('tipovi_uslugi','tip_usluga_id'),         (SELECT MAX(tip_usluga_id) FROM tipovi_uslugi));
SELECT setval(pg_get_serial_sequence('ponudi_uslugi','ponuda_id'),        (SELECT MAX(ponuda_id) FROM ponudi_uslugi));
SELECT setval(pg_get_serial_sequence('rabotni_rasporedi','raspored_id'),     (SELECT MAX(raspored_id) FROM rabotni_rasporedi));
SELECT setval(pg_get_serial_sequence('rezervacii','rezervacija_id'),       (SELECT MAX(rezervacija_id) FROM rezervacii));
SELECT setval(pg_get_serial_sequence('recenzii_uslugi','recenzija_id'),    (SELECT MAX(recenzija_id) FROM recenzii_uslugi));
SELECT setval(pg_get_serial_sequence('kursevi','kurs_id'),                     (SELECT MAX(kurs_id) FROM kursevi));
SELECT setval(pg_get_serial_sequence('sesii_kursevi','sesija_id'),            (SELECT MAX(sesija_id) FROM sesii_kursevi));
SELECT setval(pg_get_serial_sequence('prijavi_kursevi','prijava_id'),          (SELECT MAX(prijava_id) FROM prijavi_kursevi WHERE prijava_id < 100));
SELECT setval(pg_get_serial_sequence('recenzii_kursevi','recenzija_kurs_id'), (SELECT MAX(recenzija_kurs_id) FROM recenzii_kursevi));
SELECT setval(pg_get_serial_sequence('izvestuvanja','izvestuvanje_id'),     (SELECT MAX(izvestuvanje_id) FROM izvestuvanja));
