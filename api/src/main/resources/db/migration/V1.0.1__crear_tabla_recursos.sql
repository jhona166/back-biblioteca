INSERT INTO recursos (rec_id, rec_subject_id, rec_topic_id, rec_titulo, rec_tipo, rec_nivel,
                      rec_autores, rec_anio, rec_resumen, rec_url_archivo, rec_idioma,
                      rec_creado_por, rec_created_at)
VALUES
    (1,
     1,  -- Programación y Estructura de Datos
     1,  -- Algoritmos de búsqueda y clasificación
     'Introducción a los algoritmos de búsqueda en estructuras de datos',
     'PAPER',
     'SEGUNDO',
     'García J., López M.',
     2024,
     'Artículo introductorio donde se revisan búsqueda secuencial, binaria y algoritmos de ordenamiento usando ejemplos de bases de datos de materiales.',
     'https://ejemplo.org/algoritmos-busqueda-materiales',
     'ES',
     1,
     NOW());

INSERT INTO recursos (rec_id, rec_subject_id, rec_topic_id, rec_titulo, rec_tipo, rec_nivel,
                      rec_autores, rec_anio, rec_resumen, rec_url_archivo, rec_idioma,
                      rec_creado_por, rec_created_at)
VALUES
    (2,
     2,  -- Informática en Materiales
     3,  -- Minería de datos aplicada a materiales
     'Minería de datos aplicada a propiedades mecánicas de aceros',
     'PAPER',
     'TERCERO',
     'Pérez L., Andrade C.',
     2023,
     'Estudio que utiliza técnicas de minería de datos para analizar resultados de ensayos de tracción y dureza en aceros de baja aleación.',
     'https://ejemplo.org/mineria-datos-aceros',
     'ES',
     1,
     NOW());

INSERT INTO recursos (rec_id, rec_subject_id, rec_topic_id, rec_titulo, rec_tipo, rec_nivel,
                      rec_autores, rec_anio, rec_resumen, rec_url_archivo, rec_idioma,
                      rec_creado_por, rec_created_at)
VALUES
    (3,
     4,  -- Caracterización de Materiales
     5,  -- Difracción de rayos X
     'Caracterización de materiales mediante difracción de rayos X',
     'PAPER',
     'CUARTO',
     'López R., Torres S.',
     2022,
     'Revisión de técnicas de difracción de rayos X para identificar fases cristalinas en materiales cerámicos y metálicos utilizados en ingeniería.',
     'https://ejemplo.org/drx-caracterizacion-materiales',
     'ES',
     1,
     NOW());
