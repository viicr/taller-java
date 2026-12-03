# Guia del proyecto `cuentas-api`

Este documento concentra la descripcion funcional y tecnica del proyecto. Se ira actualizando conforme avance el taller y se agreguen funcionalidades. La guia describe el estado actual; las ideas futuras se identifican como pendientes y no como capacidades ya disponibles.

## Objetivo

`cuentas-api` es el proyecto practico del taller de Java. Su objetivo es construir gradualmente una aplicacion web para gestionar cuentas y, en el proceso, practicar Java, Spring Boot, APIs, persistencia de datos, seguridad, pruebas y el flujo de trabajo con Git y GitHub.

El repositorio forma parte de un taller mas amplio de ejercicios. La descripcion general y la organizacion del taller estan en el [README principal](../README.md).

## Estado actual

La aplicacion esta en una etapa inicial de configuracion:

- Spring Boot inicia la aplicacion y el servidor web en el puerto `8081`.
- Al terminar el arranque, `InicioRunner` imprime `Aplicacion iniciada correctamente`.
- Todavia no hay controladores, endpoints ni logica para administrar cuentas.
- El proyecto esta preparado para empaquetarse como archivo WAR y desplegarse en un contenedor servlet.
- El POM declara dependencias para Jersey, Spring Data JPA, H2 y Spring Security. Que esten declaradas no significa que esas funciones ya esten implementadas o configuradas para usarse.
- La autoconfiguracion de seguridad y de acceso a datos/JPA esta excluida temporalmente en `application.properties`, de acuerdo con el comentario que las reserva para modulos posteriores.
- La prueba actual comprueba que el contexto de Spring puede cargar.

## Tecnologias

| Tecnologia | Uso en el proyecto |
| --- | --- |
| Java 21 | Lenguaje y version configurada para compilar. |
| Spring Boot 4.2.0 | Arranque y configuracion de la aplicacion. |
| Spring MVC | Infraestructura web declarada como dependencia. |
| Jersey | Infraestructura REST declarada como dependencia; aun no hay recursos REST implementados. |
| Spring Data JPA y H2 | Persistencia y base de datos en memoria, previstas para etapas posteriores. |
| Spring Security | Seguridad, prevista para una etapa posterior. |
| Maven | Gestion de dependencias, compilacion y pruebas. |
| Lombok | Reduccion de codigo repetitivo; se usa en `InicioRunner` para logging. |

Las versiones y dependencias se mantienen en [`pom.xml`](../pom.xml).

## Como funciona el arranque

1. Maven ejecuta la clase principal `CuentasApiApplication`.
2. `SpringApplication.run(...)` inicializa Spring Boot y crea el contexto de la aplicacion.
3. Spring detecta `InicioRunner`, que implementa `CommandLineRunner` y se ejecuta despues de iniciar el contexto.
4. El servidor web escucha en el puerto configurado (`8081`).

`ServletInitializer` permite que el WAR se configure al desplegarlo en un contenedor servlet externo. El punto de entrada usado al ejecutar desde Maven sigue siendo `CuentasApiApplication`.

Actualmente no hay una solicitud HTTP de negocio que documentar: no se han agregado rutas ni operaciones de cuentas.

## Estructura relevante

```text
src/
  main/
    java/mx/taller/cuentas_api/
      CuentasApiApplication.java       # Punto de entrada de Spring Boot
      ServletInitializer.java          # Inicializacion para contenedor servlet externo
      config/InicioRunner.java         # Accion ejecutada despues del arranque
    resources/
      application.properties           # Nombre, puerto, logging y autoconfiguracion
  test/
    java/mx/taller/cuentas_api/
      CuentasApiApplicationTests.java  # Comprueba que carga el contexto
docs/
  diagrama-arquitectura.svg            # Diagrama existente
  guia-del-proyecto.md                 # Esta guia
```

El paquete Java usa `mx.taller.cuentas_api`; el guion medio no es valido en un nombre de paquete Java.

## Configuracion

En `src/main/resources/application.properties`:

| Propiedad | Valor actual | Efecto |
| --- | --- | --- |
| `spring.application.name` | `cuentas-api` | Nombre de la aplicacion. |
| `server.port` | `8081` | Puerto HTTP local. |
| `logging.level.mx.taller.cuentas_api` | `DEBUG` | Nivel de logging para los paquetes de la aplicacion. |
| `spring.autoconfigure.exclude` | Seguridad y JPA/DataSource | Evita activar esas autoconfiguraciones antes de los modulos previstos. |

## Ejecutar y verificar

Se requiere un JDK 21. Desde la raiz del proyecto:

```bash
./mvnw spring-boot:run
```

Al iniciar, la consola debe mostrar el mensaje `Aplicacion iniciada correctamente`. La aplicacion queda escuchando en `http://localhost:8081`; por ahora no ofrece endpoints funcionales.

Para ejecutar las pruebas:

```bash
./mvnw test
```

La prueba existente es `contextLoads`, que valida el arranque del contexto de Spring; no valida operaciones de cuentas.

## Diagrama

Consulta el [diagrama de arquitectura](diagrama-arquitectura.svg). Actualizalo cuando cambien los componentes o sus relaciones.

## Evolucion de esta documentacion

Al incorporar una funcionalidad, actualizar las secciones afectadas con:

- El problema u objetivo que resuelve y las reglas de negocio relevantes.
- Los componentes nuevos y su responsabilidad.
- Las rutas HTTP, metodos, datos de entrada y respuestas, cuando aplique.
- Los cambios de configuracion, persistencia, seguridad y manejo de errores.
- Los pasos de ejecucion y las pruebas que comprueban el comportamiento.
- El estado de la funcionalidad: implementada, parcial o pendiente.

Conviene evitar registrar secretos, contrasenas o datos personales reales en esta guia.