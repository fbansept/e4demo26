INSERT INTO app_user (email, password) VALUES
    ('a@a.com', 'root'),
    ('b@b.com', 'root'),
    ('c@c.com', 'root');

INSERT INTO history_line (search, date) VALUES
   ('Notation film', '2025-10-01 23:50:26+00'),
   ('Forum avis film', '2025-10-05 12:55:54+00'),
   ('Box office rating', '2025-10-08 12:55:54+00'),
   ('Estiam', now());

insert into web_site (history_line_id, id, description, logo_url, title, url)
values  (4, 1, 'Le parcours ÉSTIAM est un programme en 5 ans accessible à différents niveaux et qui prépare à des titres enregistrés par l''État au Répertoire national des ...', 'https://www.estiam.education/assets/images/no-img/jpo.jpg', 'Éstiam - l''école d''informatique appliquée aux métiers', 'https://www.estiam.education/'),
        (4, 2, 'L''ESTIAM est une excellente école qui offre une formation de qualité en informatique et en management. Les cours sont complets, les intervenants sont compétents ...', 'https://www.capitainestudy.fr/wp-content/uploads/listing-uploads/photo-n2-de-longlet-admissions/2025/02/DSC_9976-2.jpg', 'Avis et témoignages sur ESTIAM Paris 2025/2026 - Capitaine Study', 'https://www.capitainestudy.fr/ecoles-et-grandes-ecoles/informatique/estiam-paris/'),
        (4, 3, 'Cursus métiers et spécialisations : adaptez votre formation · Méthodologie, techniques rédactionnelles · Lean Management · Stratégie eBusiness et eCommerce.', null, 'Cursus métiers et spécialisations chez Éstiam', 'https://www.estiam.education/fr/cursus-et-specialisations'),
        (4, 4, 'Une formation complète qui développe non seulement une expertise technologique, mais aussi un comportement professionnel, managérial, leadership et sens de l'' ...', 'https://www.campus-saint-pierre.fr/medias_front/pages/014321sans_titre.png', 'Campus ESTIAM TARBES | Campus Supérieur Saint-Pierre Tarbes', 'https://www.campus-saint-pierre.fr/page/campus-estiam-tarbes'),
        (4, 5, 'Dans un souci de préserver la relation entre étudiants et équipe pédagogique, ÉSTIAM fait le choix de créer des petits campus, plutôt que de grands pôles ...', null, 'Venez découvrir les campus Éstiam', 'https://www.estiam.education/fr/nos-campus'),
        (4, 6, '20 juin 2018 ... Bonjour ! Tandis que je cherchais une école informatique, je suis tombée sur ESTIAM. Le programme me plait énormément ainsi que la pédagogie ...', 'x-raw-image:///00dea58fe8943f25da7b7136287bbb3f61e3237000d41018d5808b21a0341e15', 'ESTIAM est elle une école recommandable ? par LilianeGuelfi ...', 'https://openclassrooms.com/forum/sujet/estiam-est-elle-une-ecole-recommandable'),
        (4, 7, 'Pour les étudiants en situation de handicap, Éstiam propose une bourse spéciale : les frais de formation sont intégralement pris en charge, soit un coût de 0 €.', null, 'Tarifs - Éstiam', 'https://www.estiam.education/fr/tarifs'),
        (4, 8, 'L''école forme ainsi des experts dans les domaines suivants : Web & Mobile Development, Cybersecurity, Cloud, Systems & Network, Big Data & Business Intelligence ...', 'https://www.collegedeparis.fr/wp-content/uploads/2021/06/estiam-img.jpg', 'ESTIAM Lyon - Collège de Paris', 'https://www.collegedeparis.fr/ecole/estiam-lyon/'),
        (4, 9, 'Son siège social est domicilié au 31 RUE PAUL MEURICE 75020 PARIS. Elle possède 5 établissements dont 1 est en activité. Fiche résumé · Dirigeants · Documents.', 'https://annuaire-entreprises.data.gouv.fr/images/linkedin.jpg', 'Société ESTIAM à 75020 PARIS - SIREN 413 424 888 | L''Annuaire ...', 'https://annuaire-entreprises.data.gouv.fr/entreprise/estiam-413424888'),
        (4, 10, 'Éstiam est une école d''informatique appliquée. Elle délivre une formation innovante avec des méthodes et un enseignement professionnalisant.', 'https://media.licdn.com/dms/image/v2/C4D0BAQF-ViSCcC3rXg/company-logo_200_200/company-logo_200_200/0/1647595703570/estiam_logo?e=2147483647&v=beta&t=wX_Bq4DTFNkp-f7I36h-RWYrQ2daPRwtKEFBv69AqNc', 'Éstiam • École supérieure des technologies de l''information ...', 'https://fr.linkedin.com/school/estiam/');