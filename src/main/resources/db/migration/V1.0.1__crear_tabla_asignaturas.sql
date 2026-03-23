INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre,temas_especiales)
VALUES
    (
        1,
        'S1M01',
        ARRAY[
            'Identifica los principales teoremas sobre sucesiones, límites y su aplicación en el ámbito profesional.',
            'Asocia las técnicas de derivación a funciones elementales.',
            'Realiza los cálculos para encontrar la derivada de funciones compuestas, inversas reales y de órdenes superiores.'
            ],
        'Primero',
        'Cálculo diferencial',
        ARRAY[
            'Límites',
            'Derivación',
            'Técnicas de Derivación',
            'Aplicaciones del cálculo diferencial'
        ]
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        2,
        'S1M02',
        ARRAY[
            'Describe los principales teoremas de cálculo proposicional y conjuntos numéricos.',
            'Identifica funciones multivariables y sus aplicaciones en problemas de procesos.',
            'Aplica técnicas de conteo, relaciones y cálculo matricial en la resolución de problemas matemáticos.'
            ],
        'Primero',
        'Matemática'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        3,
        'S1M03',
        ARRAY[
            'Identifica la estructura del átomo y su relación con las propiedades de la materia.',
            'Reconoce la estructura de la Tabla Periódica y las propiedades de los elementos.',
            'Establece fórmulas y nombres de compuestos inorgánicos en ambas nomenclaturas.'
            ],
        'Primero',
        'Química General 1'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        4,
        'S1M04',
        ARRAY[
            'Relaciona las magnitudes que describen el movimiento de una partícula.',
            'Identifica las leyes de Newton aplicadas a problemas de ingeniería.',
            'Resuelve ejercicios de estática, dinámica e hidrostática relacionados a la vida cotidiana.'
            ],
        'Primero',
        'Física 1'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        5,
        'S1M05',
        ARRAY[
            'Emplea la nomenclatura y simbología orgánica correctamente para hidrocarburos y compuestos funcionales.',
            'Identifica la naturaleza y comportamiento de grupos funcionales para predecir reactividad.',
            'Reconoce rutas básicas de síntesis en química orgánica.'
            ],
        'Primero',
        'Química Orgánica 1'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        6,
        'S1M06',
        ARRAY[
            'Identifica la estructura química y biológica de los componentes de la vida.',
            'Reconoce la célula como unidad básica y distingue sus orgánulos y funciones.',
            'Comprende la importancia de membranas, genética, evolución y ecosistemas en materiales.'
            ],
        'Primero',
        'Biología Aplicada'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        7,
        'S2M01',
        ARRAY[
            'Utiliza integrales múltiples en la resolución de problemas de ingeniería.',
            'Obtiene primitivas en diferentes tipos de funciones y dominios.',
            'Aplica cálculo integral en campos vectoriales y situaciones físicas reales.'
            ],
        'Segundo',
        'Cálculo Integral'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        8,
        'S2M02',
        ARRAY[
            'Utiliza técnicas, destrezas y herramientas estadísticas modernas para diseñar experimentos.',
            'Procesa e interpreta información mediante herramientas probabilísticas.',
            'Aplica regresión, correlación y distribuciones de probabilidad en problemas reales.'
            ],
        'Segundo',
        'Probabilidad y Estadística'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        9,
        'S2M03',
        ARRAY[
            'Conoce conceptos de estequiometría aplicados a balances de materia.',
            'Maneja concentraciones, preparación de soluciones y compuestos complejos.',
            'Aplica equilibrio químico, termoquímica y calorimetría en la resolución de problemas químicos.'
            ],
        'Segundo',
        'Química General 2'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        10,
        'S2M04',
        ARRAY[
            'Identifica campos eléctricos, ley de Gauss y el movimiento armónico simple.',
            'Analiza campos magnéticos y sus fuentes mediante las ecuaciones de Maxwell.',
            'Resuelve problemas relacionados con ondas, cargas y campos electromagnéticos.'
            ],
        'Segundo',
        'Física 2'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        11,
        'S2M05',
        ARRAY[
            'Comprende propiedades físicas y químicas de colorantes, tensioactivos y plaguicidas.',
            'Identifica las potencialidades de diversas materias primas para sintetizar productos.',
            'Analiza compuestos naturales, polímeros y sustancias con aplicaciones industriales.'
            ],
        'Segundo',
        'Química Orgánica 2'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        12,
        'S2M06',
        ARRAY[
            'Relaciona lenguajes formales y conceptos fundamentales de la teoría de la computación.',
            'Analiza estructuras de datos aplicando algoritmos de búsqueda y clasificación.',
            'Desarrolla habilidades en plataformas modernas como Python, TensorFlow y Keras.'
            ],
        'Segundo',
        'Programación y Estructura de Datos'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        13,
        'S3M01',
        ARRAY[
            'Aplica sistemas dinámicos, transformada de Fourier y transformada de Laplace para resolver modelos.',
            'Construye modelos físicos y matemáticos mediante ecuaciones diferenciales.',
            'Soluciona problemas relacionados con calor, ondas, mecánica y fenómenos electromagnéticos.'
            ],
        'Tercero',
        'Ecuaciones Diferenciales'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        14,
        'S3M02',
        ARRAY[
            'Identifica y formula el tratamiento estadístico adecuado para problemas de ingeniería.',
            'Diseña experimentos y aplica análisis estadísticos avanzados.',
            'Utiliza ANOVA, control estadístico de procesos y análisis multivariado.'
            ],
        'Tercero',
        'Estadística Aplicada'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        15,
        'S3M03',
        ARRAY[
            'Maneja fundamentos para realizar balances de materia en diversos sistemas químicos e industriales.',
            'Utiliza conceptos de selectividad, derivación, recirculación y fuga.',
            'Aplica balances con y sin reacción química en procesos reales.'
            ],
        'Tercero',
        'Balance de Materia'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        16,
        'S3M04',
        ARRAY[
            'Identifica y formula problemas de ingeniería relacionados con propiedades fisicoquímicas.',
            'Analiza gases, líquidos y sólidos mediante principios termodinámicos.',
            'Aplica modelos estadísticos y leyes de equilibrio para resolver problemas químicos.'
            ],
        'Tercero',
        'Fisicoquímica'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        17,
        'S3M05',
        ARRAY[
            'Utiliza herramientas y lenguajes para gestionar datos científicos y de materiales.',
            'Aplica métodos de búsqueda, clasificación, agrupamiento y minería de datos.',
            'Desarrolla visualización científica y modelos informáticos aplicados a biomateriales y metamateriales.'
            ],
        'Tercero',
        'Informática en Materiales'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        18,
        'S3M06',
        ARRAY[
            'Aplica procesos de solubilidad usando equipos e instrumentos básicos de laboratorio.',
            'Realiza análisis cualitativos y cuantitativos mediante técnicas analíticas clásicas.',
            'Elabora curvas de valoración en sistemas volumétricos y gravimétricos.'
            ],
        'Tercero',
        'Química Analítica'
    );

-- Y así sucesivamente para las demás asignaturas.
INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        19,
        'S4M01',
        ARRAY[
            'Identifica leyes físicas y químicas en materiales y las relaciona con modelos matemáticos.',
            'Aplica ecuaciones diferenciales en derivadas parciales para resolver problemas de materiales.',
            'Relaciona modelos neuronales con modelos matemáticos requeridos para análisis de materiales.'
            ],
        'Cuarto',
        'Métodos Matemáticos en Materiales'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        20,
        'S4M02',
        ARRAY[
            'Analiza propiedades eléctricas, térmicas y mecánicas de sólidos cristalinos y amorfos.',
            'Utiliza técnicas espectroscópicas en distintos rangos de radiación.',
            'Identifica aplicaciones y propiedades de metamateriales.'
            ],
        'Cuarto',
        'Estructura de Sólidos'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        21,
        'S4M03',
        ARRAY[
            'Identifica y aplica leyes de la termodinámica en materiales y biomateriales.',
            'Analiza procesos de cambio de fase, cristalización y sistemas no conservativos.',
            'Estudia fenómenos de radiación y procesos disipativos no lineales.'
            ],
        'Cuarto',
        'Termodinámica de Materiales'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        22,
        'S4M04',
        ARRAY[
            'Modela propiedades de materiales mediante conceptos de mecánica cuántica.',
            'Utiliza ecuaciones de Schrödinger para analizar átomos, moléculas y niveles de energía.',
            'Aplica teoría del funcional de la densidad y pseudopotenciales en simulaciones.'
            ],
        'Cuarto',
        'Física 3'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        23,
        'S4M05',
        ARRAY[
            'Construye redes neuronales convolucionales aplicadas a ciencia de materiales.',
            'Diseña redes generativas adversarias para generar datos de propiedades de materiales.',
            'Utiliza aprendizaje por refuerzo y técnicas avanzadas para predicción de propiedades.'
            ],
        'Cuarto',
        'Máquinas de Aprendizaje'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        24,
        'S4M06',
        ARRAY[
            'Estudia materiales orgánicos y sus propiedades mecánicas, eléctricas y funcionales.',
            'Analiza membranas, prótesis, biopolímeros y biomateriales en aplicaciones biomédicas.',
            'Aplica bioinformática y modelos neuronales al análisis de biomateriales.'
            ],
        'Cuarto',
        'Biomateriales'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        25,
        'S5M01',
        ARRAY[
            'Modela fenómenos elastoplásticos y viscoplásticos en materiales.',
            'Desarrolla técnicas para detección e identificación de fallas mediante métodos avanzados.',
            'Aplica normas de mantenimiento predictivo y estrategias de calendarización.'
            ],
        'Quinto',
        'Integridad Estructural de Materiales'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        26,
        'S5M02',
        ARRAY[
            'Determina estados y dinámicas de materiales mediante ecuaciones constitutivas.',
            'Analiza termodinámica y leyes de conservación en problemas de medios continuos.',
            'Relaciona fenómenos termomecánicos, electromecánicos y fotoquímicos en un mismo material.'
            ],
        'Quinto',
        'Mecánica de Medios Continuos'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        27,
        'S5M03',
        ARRAY[
            'Identifica las formas fundamentales de corrosión y los mecanismos electroquímicos involucrados.',
            'Analiza termodinámica y cinética de corrosión en diferentes entornos industriales.',
            'Aplica técnicas de protección y prevención en materiales estructurales.'
            ],
        'Quinto',
        'Corrosión'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        28,
        'S5M04',
        ARRAY[
            'Analiza modelos físicos y geométricos de microestructuras en materiales.',
            'Estudia escalabilidad desde nanoestructuras hasta macroestructuras.',
            'Desarrolla análisis de materiales orgánicos, inteligentes y complejos.'
            ],
        'Quinto',
        'Microestructura de Materiales'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        29,
        'S5M05',
        ARRAY[
            'Desarrolla modelos neuronales y topologías aplicadas a predicción en materiales.',
            'Implementa programas en Python, TensorFlow y Keras para modelado avanzado.',
            'Aplica técnicas de aprendizaje físico-informado en sistemas materiales complejos.'
            ],
        'Quinto',
        'Sistemas Inteligentes en Materiales'
    );


INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        30,
        'S5M06',
        ARRAY[
            'Identifica los diferentes tipos, composiciones y propiedades físicas de polímeros y biopolímeros.',
            'Desarrolla resolución de casos prácticos realizados en laboratorio y en simuladores.',
            'Aplica conocimientos sobre biopolímeros, bioresinas, bioplásticos y biodegradabilidad en el análisis de materiales.'
            ],
        'Quinto',
        'Ingeniería de Polímeros y Biopolímeros'
    );

-- =========================
-- SEXTO SEMESTRE
-- =========================

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        31,
        'S6M01',
        ARRAY[
            'Comprende los aspectos teóricos de la interacción del campo electromagnético con la materia en casos simples y complejos.',
            'Identifica propiedades eléctricas relevantes de los materiales a diferentes frecuencias.',
            'Resuelve fenómenos eléctricos no lineales en la materia y analiza modelos equivalentes (MRLC) y casos especiales.'
            ],
        'Sexto',
        'Propiedades Eléctricas de Materiales'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        32,
        'S6M02',
        ARRAY[
            'Adquiere destrezas en procesos de síntesis y transformación de materiales reciclables.',
            'Construye procesos de medición de durabilidad, degradación y ciclos de vida.',
            'Conoce normativas asociadas al reciclado, vida útil y mecanismos de sostenibilidad aplicados a materiales.'
            ],
        'Sexto',
        'Materiales Reciclables y Sostenibilidad'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        33,
        'S6M03',
        ARRAY[
            'Interpreta la teoría de cristales en procesos de difusión, solidificación y crecimiento.',
            'Identifica propiedades cristalinas complejas y su relación con grupos de transformación.',
            'Modela materiales cuasicristalinos y nuevos materiales considerando estructuras y propiedades.'
            ],
        'Sexto',
        'Materiales Cristalinos'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        34,
        'S6M04',
        ARRAY[
            'Modela propiedades de los materiales usando métricas estadísticas y enfoques bayesianos.',
            'Analiza fenómenos de transporte de energía, momentum, carga, calor, iones y fonones.',
            'Generaliza fenómenos termodinámicos aplicando teoría del transporte a sistemas materiales.'
            ],
        'Sexto',
        'Física Estadística'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        35,
        'S6M05',
        ARRAY[
            'Desarrolla modelos físico-matemáticos para comprender el comportamiento del estado sólido.',
            'Modela estructuras cristalinas y amorfas para estudiar propiedades físicas de los sólidos.',
            'Aplica técnicas para el análisis de propiedades electrónicas y dieléctricas en sólidos.'
            ],
        'Sexto',
        'Estado Sólido'
    );

-- =========================
-- SÉPTIMO SEMESTRE
-- =========================

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        36,
        'S7M01',
        ARRAY[
            'Identifica normas requeridas para seleccionar materiales en diseño y en distintos procesos.',
            'Aplica métodos y procesos para el diseño y selección de materiales según propiedades, usos y economía.',
            'Utiliza criterios de sustitución, mantenimiento y apoyo de aprendizaje automático en decisiones de diseño.'
            ],
        'Septimo',
        'Diseño y Selección de Materiales'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        37,
        'S7M02',
        ARRAY[
            'Comprende el uso y diseño de materiales cerámicos según necesidades y propiedades de aplicación.',
            'Analiza propiedades físicas, químicas y térmicas de cerámicos en condiciones normales y extremas.',
            'Desarrolla competencias en procesos de manufactura de materiales cerámicos y aplicaciones tecnológicas.'
            ],
        'Septimo',
        'Ingeniería de Materiales Cerámicos'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        38,
        'S7M03',
        ARRAY[
            'Aplica técnicas de aprendizaje automático para analizar propiedades eléctricas, ópticas, magnéticas, térmicas y mecánicas.',
            'Desarrolla habilidades para predicción de propiedades en materiales complejos e híbridos usando modelos informados por física.',
            'Integra enfoques generativos y aprendizaje de parámetros a partir de matrices y modelos de materiales.'
            ],
        'Septimo',
        'Predicción Inteligente de Propiedades de los Materiales'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        39,
        'S7M04',
        ARRAY[
            'Reconoce y analiza propiedades en aleaciones metálicas, polímeros y semiconductores especiales.',
            'Desarrolla destrezas en materiales con memoria, inteligentes, piezoeléctricos, autogenerativos y autoreparables.',
            'Evalúa aplicaciones en celdas de combustión, electrolitos y sistemas avanzados, incluyendo metamateriales.'
            ],
        'Septimo',
        'Materiales Nuevos y sus Aplicaciones'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        40,
        'S7M05',
        ARRAY[
            'Analiza el entorno cultural, social, económico y político del país en relación con problemas comunitarios.',
            'Aplica metodologías y liderazgo para proponer soluciones desde la Ingeniería de Materiales.',
            'Elabora evidencias e informe del proyecto de servicio comunitario con impacto social.'
            ],
        'Septimo',
        'Prácticas de Servicio Comunitario'
    );

-- =========================
-- OCTAVO SEMESTRE
-- =========================

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        41,
        'S8M01',
        ARRAY[
            'Adquiere destrezas en procesos de construcción, ensamblado, fundición y procesamiento de materiales.',
            'Relaciona procesos de construcción con conceptos de ciberproducción física.',
            'Analiza posibilidades de escalamiento desde laboratorio hasta industrialización.'
            ],
        'Octavo',
        'Procesos de Construcción de Materiales y Escalamiento'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        42,
        'S8M02',
        ARRAY[
            'Desarrolla tecnologías de aprendizaje automático para predecir propiedades difíciles en materiales naturales y artificiales.',
            'Analiza y mejora propiedades de materiales nuevos, híbridos, inteligentes o topológicos.',
            'Aplica enfoques de descubrimiento de propiedades en electrodos, electrolitos y materiales avanzados.'
            ],
        'Octavo',
        'Materiales Artificiales'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        43,
        'S8M03',
        ARRAY[
            'Identifica y reconoce materiales a nivel nanométrico y sus estructuras según propiedades mecánico-cuánticas y fisicoquímicas.',
            'Analiza fabricación, caracterización y propiedades mecánicas, eléctricas, térmicas y químicas de nanoestructuras.',
            'Evalúa aplicaciones de nanomateriales en superficies, tribología, medicina y escalabilidad.'
            ],
        'Octavo',
        'Nanomateriales y Nanoestructuras'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        44,
        'S8M04',
        ARRAY[
            'Identifica modelos de procesos productivos aplicados en las industrias.',
            'Analiza productividad e indicadores para medir la gestión de procesos.',
            'Formula criterios de evaluación y gestión de proyectos para la toma de decisiones.'
            ],
        'Octavo',
        'Proyectos Industriales'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        45,
        'S8M05',
        ARRAY[
            'Aplica conocimientos adquiridos en la carrera dentro de una empresa pública o privada.',
            'Adquiere experiencia laboral y comprensión de entornos sociales en un contexto profesional real.',
            'Elabora un informe de pasantía como evidencia formal de la práctica laboral.'
            ],
        'Octavo',
        'Prácticas Laborales'
    );

-- =========================
-- NOVENO SEMESTRE
-- =========================

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        46,
        'S9M01',
        ARRAY[
            'Aplica diagramas de fases binarios y ternarios en el diseño y análisis de metales y aleaciones.',
            'Predice propiedades de materiales mediante modificación de aleaciones y condiciones de construcción.',
            'Analiza superaleaciones y metales ultraligeros considerando estructura y propiedades.'
            ],
        'Noveno',
        'Ingeniería de Metales y Aleaciones'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        47,
        'S9M02',
        ARRAY[
            'Desarrolla competencias para combinar materiales y matrices según propiedades y aplicaciones específicas.',
            'Diseña materiales compuestos considerando matrices, refuerzos y criterios de desempeño.',
            'Propone diseño de aleaciones y compuestos con propiedades eléctricas, magnéticas, térmicas y mecánicas para nuevas aplicaciones.'
            ],
        'Noveno',
        'Materiales Compuestos y Avanzados'
    );

INSERT INTO asignaturas (asig_id, asig_codigo, asig_descripcion, asig_nivel, asig_nombre)
VALUES
    (
        48,
        'S9M03',
        ARRAY[
            'Integra los conocimientos adquiridos para desarrollar un trabajo de investigación o propuesta tecnológica.',
            'Elabora un documento formal con título, justificación, objetivos, marco teórico, metodología y cronograma.',
            'Sustenta resultados y bibliografía como parte del proceso de titulación o examen complexivo.'
            ],
        'Noveno',
        'Trabajo de Titulación'
    );

