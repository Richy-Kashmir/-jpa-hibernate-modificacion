# Persistencia con JPA e Hibernante

El siguiente proyecto es una simple aplicación con ejemplos del uso de JPA e Hibernate




## Ejecución

Primero es importante crear los contendores. Dentro de la carpeta contenedores ejecutamos el siguiente comando

```shell
docker compose up --build -d
```

Posteriormente la aplicación ofrece el siguiente menú:
```bash
=== Gestión de Alumnos ===
1. Ingesta los datos de Alumnos
2. Borrar datos de Alumnos
3. Borrar la tabla Alumnos
=== Gestión de Módulos ===
10. Ingesta de los datos de Módulos
13. Borrar la tabla Módulos
=== Matriculación ===
20. Simulación de Matriculación (máx. 5 matrículas)
21. Listar alumnos matriculados
23. Borrar la tabla Matriculas
```

- La opciones `1` y `10`, ingestan datos de ficheros CSVs ubicados en el directorio [datos/](datos/)

- Las opciones `2`, `3`, `11` y `23`, ejecuta consultas SQL para borrar datos o la tabla

- La opción `20. Simulación de Matriculación` crea matrículas hasta que la tabla `matriculas` tenga como máximo 5 registros:
  - Cuenta las matrículas que ya existen y solo crea las que faltan hasta 5
  - Usa alumnos y módulos ya guardados en la base de datos
  - Cada matrícula usa un módulo distinto (la relación `@OneToOne` no permite repetir módulo)

- La opción `21. Listar alumnos matriculados` consulta la tabla `matriculas` con JPQL y muestra una tabla con el alumno, su correo y el módulo



## Contenedores:

La configuración de contenedores definidas en [docker-compose.yml](docker-compose/docker-compose.yml) es:
- mariadb:11.4 -> Contenedor de base de datos `MARIADB_DATABASE: hibernatebasico_db`
- phpmyadmin -> Conetenedor cliente Web para MariaDB con URL: [localhost:8080](http://localhost:8080)


## Limpieza del entorno

Parada y eliminación de los contenedores

```shell
docker compose stop
docker compose rm -f
```

Eliminado de los volumunes de datos

```shell
docker volume rm -f $(docker compose volumes -q)

```