
# sistema_experto
Este proyecto es un sistema experto de diagnóstico médico desarrollado en Java y Prolog, que permite identificar posibles enfermedades a partir de los síntomas ingresados por el usuario. El sistema utiliza reglas de inferencia en Prolog y una base de datos MySQL para almacenar dinámicamente enfermedades, síntomas, categorías y recomendaciones.

## Creación de la base de datos (MySQL)

Ejecuta el siguiente script

```sql

CREATE DATABASE IF NOT EXISTS sistema_experto;
       
USE sistema_experto;

CREATE TABLE usuarios (
             documento VARCHAR(20) NOT NULL,   -- Documento del usuario (cédula, etc.) -> PK
             nombre    VARCHAR(100),          -- Nombre del usuario
             edad      INT,                   -- Edad del usuario
             PRIMARY KEY (documento)          -- Llave primaria ahora es el documento
);


CREATE TABLE enfermedades (
             id INT NOT NULL AUTO_INCREMENT,   -- Identificador único de la enfermedad
             nombre VARCHAR(100),              -- Nombre de la enfermedad
             sintomas VARCHAR(200),            -- Lista de síntomas separados por coma (ej: fiebre,tos)
             recomendacion VARCHAR(200),       -- Recomendación médica asociada
             categoria VARCHAR(50),            -- Categoría de la enfermedad (cronica, aguda, etc.)
             PRIMARY KEY (id)                  -- Llave primaria
);

CREATE TABLE diagnosticos (
             id                INT NOT NULL AUTO_INCREMENT,  -- ID del diagnóstico
             usuario_documento VARCHAR(20),                  -- Documento del usuario (FK a usuarios.documento)
             enfermedad        VARCHAR(100),                 -- Nombre de la enfermedad diagnosticada
             sintomas          VARCHAR(200),                 -- Síntomas reportados en el momento del diagnóstico
             PRIMARY KEY (id),
             FOREIGN KEY (usuario_documento) REFERENCES usuarios(documento)
);

CREATE TABLE sintomas (
             id INT NOT NULL AUTO_INCREMENT,     -- Identificador del síntoma
             codigo VARCHAR(50) NOT NULL,        -- Código usado en Prolog/BD (ej: fiebre, dolor_cabeza)
             descripcion VARCHAR(100) NOT NULL,  -- Texto que se muestra en la UI (ej: "Dolor de cabeza")
             PRIMARY KEY (id),
             UNIQUE (codigo)
);


INSERT INTO enfermedades (nombre, sintomas, recomendacion, categoria) VALUES

            ('gripe',
             'fiebre,tos,dolor_cabeza,dolor_muscular',
             'Descansar, hidratar, consultar médico',
             'viral'),

            ('resfriado',
             'tos,estornudos,dolor_garganta',
             'Descansar, hidratar',
             'viral'),

            ('diabetes',
             'sed,cansancio,perdida_peso',
             'Controlar dieta, consultar especialista',
             'cronica'),

            ('covid19',
             'fiebre,tos,cansancio,perdida_gusto_olfato',
             'Aislamiento, consultar médico',
             'viral'),

            ('varicela',
             'fiebre,erupcion,picazon',
             'Descansar, evitar rascar lesiones',
             'viral'),

            ('migraña',
             'dolor_cabeza,nausea,sensibilidad_luz',
             'Descansar, evitar luz intensa',
             'cronica'),

            ('alergia',
             'estornudos,picazon,ojos_lagrimosos',
             'Evitar alérgenos, antihistamínicos',
             'alergia'),

            ('hipotiroidismo',
             'cansancio,aumento_peso,piel_seca',
             'Control médico y medicación',
             'cronica'),

            ('gastroenteritis',
             'vomito,diarrea,dolor_abdominal,fiebre',
             'Hidratación, dieta ligera',
             'viral'),

            ('faringitis',
             'dolor_garganta,fiebre,tos',
             'Consultar médico',
             'viral_bacteriana');



INSERT INTO sintomas (codigo, descripcion) VALUES
            ('fiebre', 'Fiebre'),
            ('tos', 'Tos'),
            ('dolor_cabeza', 'Dolor de cabeza'),
            ('dolor_muscular', 'Dolor muscular'),
            ('estornudos', 'Estornudos'),
            ('dolor_garganta', 'Dolor de garganta'),
            ('sed', 'Sed'),
            ('cansancio', 'Cansancio'),
            ('perdida_peso', 'Pérdida de peso'),
            ('perdida_gusto_olfato', 'Pérdida de gusto/olfato'),
            ('erupcion', 'Erupción'),
            ('picazon', 'Picazón'),
            ('nausea', 'Náusea'),
            ('sensibilidad_luz', 'Sensibilidad a la luz'),
            ('ojos_lagrimosos', 'Ojos llorosos / lagrimosos'),
            ('aumento_peso', 'Aumento de peso'),
            ('piel_seca', 'Piel seca'),
            ('vomito', 'Vómito'),
            ('diarrea', 'Diarrea'),
            ('dolor_abdominal', 'Dolor abdominal');

```

## Ejemplo inserción sintoma


```sql
INSERT INTO sintomas (codigo, descripcion)
VALUES ('vision_borrosa', 'Visión borrosa');
```

## Ejemplo inserción enfermedad


```sql
INSERT INTO enfermedades (nombre, sintomas, recomendacion, categoria)
VALUES (
'bronquitis',
'tos,opresion_pecho,dificultad_respirar',
'Rep, líquidos y control médicooso, líquidos y control médico',
'viral'
);
```

## Drivers
Debemos agregar esta dependencia al pom
```bash
<dependencies>
    <dependency>
        <groupId>com.mysql</groupId>
        <artifactId>mysql-connector-j</artifactId>
        <version>9.5.0</version>
    </dependency>
</dependencies>
```
