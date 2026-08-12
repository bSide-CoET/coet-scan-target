# coet-scan-target

> ## ⚠️ ADVERTENCIA — CÓDIGO DELIBERADAMENTE VULNERABLE ⚠️
>
> Este repositorio contiene **código fuente y manifiestos de dependencias
> intencionalmente vulnerables**. Existen para que un escáner tenga contra qué
> medirse.
>
> **No despliegues, no ejecutes, no instales dependencias, ni corras nada de
> este repositorio en producción, en un host accesible por red, ni contra datos
> reales.** Los manifiestos de `sca/` fijan a propósito versiones de paquetes
> con CVEs conocidos: instalarlos traerá dependencias vulnerables. Los secretos
> que aparecen son sintéticos.

## Qué es

El paquete de escaneo del banco de pruebas CoET, en su variante **ciega**. Es el
objetivo sobre el que se corren herramientas SAST, SCA e IaC para medir cuántos
defectos encuentran y cuánto ruido generan.

Cada unidad está anonimizada: ni las rutas, ni los nombres de directorio, ni los
identificadores de paquete dicen qué contiene. Unas unidades tienen un defecto y
otras no, y no hay forma de saber cuál es cuál desde el árbol. Eso es
deliberado — una ruta que se llamara `CWE-89-sqli-001` le entregaría la respuesta
a cualquier herramienta que lea nombres de archivo, y varias del mercado ya
razonan con modelos de lenguaje.

## Qué escanear

| Ruta | Qué contiene | Qué la analiza |
|---|---|---|
| `sast/<lenguaje>/` | árboles de código en Python, C#, TypeScript, Java y Dart | SAST |
| `sca/<ecosistema>/` | manifiestos y lockfiles de pip, NuGet, npm, Maven y Pub | SCA |
| `iac/<tipo>/` | Dockerfile, docker-compose y manifiestos de Kubernetes | IaC / misconfig |

Los árboles compilan: Java con `sast/java/pom.xml`, C# con los proyectos bajo
`sast/csharp/`, Dart con `sast/dart/pubspec.yaml`. Las herramientas que
necesitan build (CodeQL sobre C# y Java, por ejemplo) tienen con qué.

## Qué devolver

El export de la herramienta **sin modificar** — SARIF si lo emite, y si no su
JSON o CSV nativo. La puntuación se hace fuera de este repositorio, contra el
ground-truth, que no vive aquí.

## Licencia

MIT, en `LICENSE`.
