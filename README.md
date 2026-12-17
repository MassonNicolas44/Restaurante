# 🍽️ Restaurante e Ingredientes
### Arquitectura de Microservicios con Java y Spring Boot

![Java](https://img.shields.io/badge/Java-25-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.0-brightgreen)
![Spring MVC](https://img.shields.io/badge/Spring%20MVC-REST-blue)
![MySQL](https://img.shields.io/badge/MySQL-8-blue)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36)

Aplicación Backend basada en una arquitectura de microservicios para la gestión de platos e ingredientes de un restaurante, desarrollada con Java y Spring Boot.

---

## 📌 Descripción del proyecto

**Restaurante e Ingredientes** es una aplicación backend que simula la gestión del menú de un restaurante mediante una arquitectura de microservicios independientes que se comunican entre sí para administrar los platos y sus respectivos ingredientes.

El proyecto fue desarrollado como ejercicio práctico de integración de microservicios, con el objetivo de aplicar conceptos de arquitectura distribuida, desarrollo de APIs REST, comunicación entre servicios, persistencia de datos y despliegue mediante contenedores.

El sistema permite registrar platos y asociar automáticamente los ingredientes que los conforman, consultando la información almacenada en un servicio independiente.

## 🎯 Funcionalidades principales

El sistema está compuesto por dos microservicios:

- **Servicio Platos:** Gestiona el menú del restaurante, permitiendo registrar y consultar platos con su número, nombre, precio, descripción y lista de ingredientes.
- **Servicio Ingredientes:** Administra los ingredientes disponibles, almacenando su identificador, nombre y lista de platos en los que se utilizan.

### Asignación automática de ingredientes

Al registrar un nuevo plato, el Servicio Platos realiza una consulta al Servicio Ingredientes para identificar aquellos ingredientes que tienen asociado el nombre del plato solicitado.

El proceso contempla los siguientes escenarios:

1. Se registra un nuevo plato en el Servicio Platos.
2. El servicio consulta al Servicio Ingredientes mediante una solicitud HTTP.
3. Se recorren los ingredientes disponibles y se identifican aquellos que contienen el nombre del plato en su lista de platos asociados.
4. Los ingredientes encontrados se asignan automáticamente a la lista de ingredientes del nuevo plato.
5. Si ningún ingrediente tiene asociado el plato, la lista de ingredientes queda en `null`.

**Ejemplo:** Al registrar una *Milanesa a la napolitana*, el sistema busca ese nombre entre los platos asociados a cada ingrediente. Si encuentra carne, tomate, queso u otros ingredientes vinculados, los incorpora a la lista del plato.

## 🏗️ Arquitectura

La aplicación utiliza una arquitectura de microservicios donde cada servicio posee responsabilidades independientes y su propia base de datos.

La comunicación entre ambos servicios se realiza mediante solicitudes HTTP utilizando `RestTemplate`.

La infraestructura incorpora los siguientes componentes:

- **Servicio Platos:** Responsable de la gestión de los platos y de la integración con el servicio de ingredientes.
- **Servicio Ingredientes:** Responsable de administrar los ingredientes y sus asociaciones con los platos.
- **RestTemplate:** Cliente HTTP utilizado para realizar las consultas entre microservicios.
- **MySQL:** Sistema de gestión de bases de datos relacional para la persistencia de la información.
- **Docker Compose:** Orquestación de los contenedores y configuración de la red de comunicación.

### Diagrama de arquitectura

El siguiente diagrama representa la comunicación entre los microservicios, las bases de datos y los componentes de infraestructura.

```mermaid
flowchart TB
    CLIENT["Cliente / Postman"]

    subgraph DOCKER["Entorno Docker Compose"]
        subgraph SERVICES["Microservicios"]
            PLATOS["Servicio Platos<br/>:9001"]
            INGREDIENTES["Servicio Ingredientes<br/>:9002"]
        end

        subgraph DATABASES["MySQL 8"]
            DBP[("servicio_plato")]
            DBI[("servicio_ingrediente")]
        end

        PLATOS --> DBP
        INGREDIENTES --> DBI

        PLATOS -->|RestTemplate / HTTP| INGREDIENTES
    end

    CLIENT -->|HTTP| PLATOS
    CLIENT -->|HTTP| INGREDIENTES

    classDef microservice fill:#dcfce7,stroke:#16a34a,color:#14532d
    classDef database fill:#fef3c7,stroke:#d97706,color:#78350f

    class PLATOS,INGREDIENTES microservice
    class DBP,DBI database
```

### Comunicación entre microservicios

Los servicios interactúan entre sí para completar las operaciones del negocio:

| Servicio origen | Servicio destino | Responsabilidad |
|---|---|---|
| Servicio Platos | Servicio Ingredientes | Consultar los ingredientes disponibles y recuperar aquellos asociados al plato que se está registrando. |
| Cliente / Postman | Servicio Platos | Registrar y consultar los platos del restaurante. |
| Cliente / Postman | Servicio Ingredientes | Consultar los ingredientes registrados. |

### Flujo de registro de un plato

1. El cliente envía una solicitud para registrar un nuevo plato.
2. Servicio Platos recibe la solicitud.
3. Se consulta Servicio Ingredientes mediante `RestTemplate`.
4. Se recuperan los ingredientes registrados y sus respectivas listas de platos.
5. Se identifican los ingredientes asociados al nombre del nuevo plato.
6. Se asignan los ingredientes encontrados al plato.
7. Si no existen coincidencias, la lista de ingredientes queda en `null`.
8. Finalmente, el plato se almacena en su correspondiente base de datos.

## ⚙️ Stack tecnológico

### Backend

- **Java 25:** Lenguaje de programación.
- **Spring Boot 4.1.0:** Desarrollo de microservicios.
- **Spring MVC:** Desarrollo de APIs REST.
- **Spring Web / RestTemplate:** Comunicación HTTP entre microservicios.
- **Spring Data JPA / Hibernate:** Persistencia y mapeo objeto-relacional.
- **Maven:** Gestión de dependencias y construcción de proyectos.

### Base de datos

- **MySQL 8:** Sistema de gestión de bases de datos relacional.
- **Hibernate:** Gestión de entidades y persistencia de datos.

### Infraestructura y herramientas

- **Docker:** Contenerización de aplicaciones.
- **Docker Compose:** Orquestación de servicios y configuración de redes.
- **Postman:** Pruebas de endpoints e integración entre microservicios.
- **Git / GitHub:** Control de versiones y gestión del repositorio.
- **IntelliJ IDEA:** Entorno de desarrollo.

## 🚀 Características técnicas

- Arquitectura de microservicios con separación de responsabilidades.
- Desarrollo de APIs REST independientes.
- Comunicación entre servicios mediante `RestTemplate`.
- Integración entre microservicios mediante solicitudes HTTP.
- Asignación automática de ingredientes durante el registro de platos.
- Validación de ingredientes asociados al nombre del plato.
- Manejo de listas de ingredientes sin coincidencias mediante valores `null`.
- Persistencia independiente para cada microservicio.
- Integración con MySQL mediante Spring Data JPA.
- Configuración mediante variables de entorno.
- Contenerización de aplicaciones mediante Docker.
- Orquestación y comunicación entre contenedores mediante Docker Compose.
- Configuración de volúmenes persistentes para MySQL.
- Verificación de disponibilidad de la base de datos mediante Healthcheck.

## 📂 Estructura del proyecto

```text
MICROSERVICIOS-Restaurante/
│
├── database/
│   ├── servicio_ingrediente.sql
│   └── servicio_plato.sql
│
├── postman/
│   ├── Collection
│   └── Environment
│
├── screenshots/
│   ├── Platos.png
│   ├── Ingredientes.png
│   └── BuscarPlatoPorIngrediente.png
│
├── servicioIngredientes/
│   ├── src/
│   ├── Dockerfile
│   └── pom.xml
│
├── servicioPlatos/
│   ├── src/
│   ├── Dockerfile
│   └── pom.xml
│
├── .env
├── .gitignore
├── docker-compose.yml
└── README.md
```

## 📋 Requisitos

Para ejecutar el proyecto se necesitan las siguientes herramientas:

- Java 25 y Maven, si se desea ejecutar los servicios fuera de Docker.
- Docker Desktop y Docker Compose.
- MySQL 8 o una versión compatible.
- Postman para probar los endpoints.

## 🗄️ Configuración de la base de datos

El proyecto utiliza dos bases de datos independientes:

| Base de datos | Microservicio |
|---|---|
| `servicio_plato` | Servicio Platos |
| `servicio_ingrediente` | Servicio Ingredientes |

Los scripts SQL se encuentran disponibles en la carpeta `database/`.

Para la configuración:

1. Instalar e iniciar MySQL si se desea trabajar fuera de Docker.
2. Crear las bases de datos correspondientes.
3. Ejecutar los scripts SQL disponibles en la carpeta `database/`.
4. Configurar las credenciales de acceso mediante las variables de entorno correspondientes.

Al utilizar Docker Compose, los scripts SQL se montan automáticamente en el directorio `/docker-entrypoint-initdb.d` del contenedor MySQL para su inicialización.

**Nota:** Los scripts de inicialización de MySQL se ejecutan al crear el volumen de datos por primera vez. Si el volumen ya contiene una base de datos inicializada, los scripts no se vuelven a ejecutar automáticamente.

## 🐳 Ejecución con Docker Compose

El proyecto permite levantar ambos microservicios y MySQL mediante Docker Compose.

### Configuración de variables de entorno

Crear un archivo `.env` en la raíz del proyecto con las siguientes variables:

```properties
DB_USERNAME=root
DB_PASSWORD=tu_contraseña
```

Las credenciales deben coincidir con la configuración de acceso a MySQL.

### Iniciar los servicios

Desde la raíz del proyecto, ejecutar:

```bash
docker compose up -d --build
```

Este comando construye las imágenes de ambos microservicios e inicia los contenedores junto con la base de datos.

### Verificar el estado de los contenedores

```bash
docker compose ps
```

### Consultar los logs de un servicio

```bash
docker compose logs -f servicio-platos
```

Para consultar los logs del servicio de ingredientes:

```bash
docker compose logs -f servicio-ingredientes
```

### Detener los servicios

```bash
docker compose down
```

Para detener los servicios y eliminar también el volumen persistente de MySQL:

```bash
docker compose down -v
```

**Nota:** El último comando elimina los datos almacenados en el volumen de MySQL.

## 🌐 Servicios y puertos

El proyecto utiliza diferentes puertos para acceder a los microservicios desde el entorno local y desde Docker.

| Componente | Puerto interno | Puerto local / host |
|---|---:|---:|
| Servicio Platos | 9001 | 9001 (local) / 9091 (Docker) |
| Servicio Ingredientes | 9002 | 9002 (local) / 9092 (Docker) |
| MySQL | 3306 | 3308 (Docker) |

### Direcciones de acceso

| Servicio | Ejecución local | Ejecución con Docker |
|---|---|---|
| Servicio Platos | http://localhost:9001 | http://localhost:9091 |
| Servicio Ingredientes | http://localhost:9002 | http://localhost:9092 |
| MySQL | localhost:3306 | localhost:3308 |

**Nota:** Los puertos `9001` y `9002` son los utilizados internamente por los microservicios. Al ejecutar Docker Compose, se publican mediante los puertos externos `9091` y `9092`, permitiendo utilizar los puertos originales para la ejecución local.

La comunicación interna entre contenedores utiliza los nombres de los servicios definidos en Docker Compose.

## 🧪 Pruebas con Postman

El proyecto permite realizar pruebas de los endpoints de ambos microservicios mediante Postman.

Se pueden verificar las operaciones de consulta y la integración entre los servicios.

### Variables de entorno

La colección de Postman utiliza variables independientes para facilitar las pruebas en los distintos entornos de ejecución.

| Variable | Descripción |
|---|---|
| `localPlatoUrl` | URL del Servicio Platos en ejecución local. |
| `localIngredienteUrl` | URL del Servicio Ingredientes en ejecución local. |
| `dockerPlatoUrl` | URL del Servicio Platos mediante Docker. |
| `dockerIngredienteUrl` | URL del Servicio Ingredientes mediante Docker. |

**Configuración local:**

```text
localPlatoUrl      = http://localhost:9001/plato
localIngredienteUrl = http://localhost:9002/ingrediente
```

**Configuración Docker:**

```text
dockerPlatoUrl       = http://localhost:9091/plato
dockerIngredienteUrl = http://localhost:9092/ingrediente
```

De esta manera, es posible alternar entre la ejecución local y Docker seleccionando las variables correspondientes en el entorno de Postman, sin necesidad de modificar manualmente las direcciones de las solicitudes.

### Validaciones

Las pruebas permiten comprobar:

- Consulta de todos los platos registrados.
- Consulta de todos los ingredientes disponibles.
- Búsqueda de platos asociados a determinados ingredientes.
- Comunicación entre Servicio Platos y Servicio Ingredientes.
- Recuperación de los ingredientes asociados a un plato.
- Asignación automática de ingredientes durante el registro de un nuevo plato.
- Comportamiento cuando un plato no posee ingredientes asociados.

## 📸 Demostración del funcionamiento

A continuación se presentan algunas pruebas realizadas mediante Postman para demostrar el funcionamiento de los microservicios y sus operaciones principales.

### Servicio Platos

Consulta de todos los platos registrados en el sistema.

![Servicio Platos](/screenshots/Platos.png)
![Servicio Platos](/screenshots/Platos(2).png)
![Servicio Platos](/screenshots/Platos(3).png)
![Servicio Platos](/screenshots/Platos(4).png)

### Servicio Ingredientes

Consulta de todos los ingredientes disponibles en el sistema.

![Servicio Ingredientes](/screenshots/Ingredientes.png)
![Servicio Ingredientes](/screenshots/Ingredientes(2).png)

### Búsqueda de platos por ingredientes

Consulta de los platos asociados a los ingredientes, permitiendo comprobar la información almacenada y la relación entre ambos microservicios.

![Búsqueda de platos por ingredientes](/screenshots/BuscarPlatoPorIngrediente.png)
![Búsqueda de platos por ingredientes](/screenshots/BuscarPlatoPorIngrediente(2).png)

## 👨‍💻 Autor

**Nicolás Masson**

Desarrollador Backend enfocado en Java, Spring Boot y arquitecturas de microservicios.

- **GitHub:** [MassonNicolas44](https://github.com/MassonNicolas44)
- **LinkedIn:** [Nicolas Masson](https://www.linkedin.com/in/masson-nicolas/)

---
