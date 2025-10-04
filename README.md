# Framework de Automatización con Serenity BDD y Screenplay

Este proyecto es un ejemplo funcional de automatización del proceso de registro en **uTest** utilizando **Java**, **Serenity BDD**, **Selenium WebDriver**, **Cucumber** y el patrón **Screenplay** construido con **Gradle**.

## Flujo automatizado
El escenario cubre el registro completo:
- Ingreso al portal principal y aceptación de cookies.
- Inicio del proceso "Join Now".
- Diligenciamiento de los formularios de información personal, ubicación, dispositivos y credenciales.
- Envío del formulario y validación del mensaje de confirmación de registro.

## Estructura principal
- src/test/resources/features/signup: escenarios Cucumber en Gherkin.
- src/test/java/com/company/automation/tasks: tareas Screenplay reutilizables para cada paso del flujo.
- src/test/java/com/company/automation/models: modelos de datos para alimentar la prueba.
- src/test/java/com/company/automation/interactions: interacciones auxiliares orientadas a reutilización.
- src/test/java/com/company/automation/questions: preguntas que permiten validar el resultado.
- src/test/java/com/company/automation/ui: mapeo de elementos de la interfaz.
- src/test/java/com/company/automation/stepdefinitions: glue code que conecta Gherkin con Screenplay.
- src/test/java/com/company/automation/runners: configuraciones de ejecución con Cucumber.

## Ejecución
1. Asegúrate de tener **Java 11** o superior configurado (variable JAVA_HOME).
2. Desde la raíz del proyecto ejecuta:
   - En Windows: gradlew.bat clean test aggregate
   - En macOS/Linux: ./gradlew clean test aggregate

Los reportes HTML de Serenity se generan en uild/reports/serenity/index.html.

## Consideraciones
- Serenity descargará automáticamente el driver del navegador (webdriver.autodownload=true). Por defecto se usa **Google Chrome**.
- El flujo crea datos dinámicos para evitar colisiones de correo electrónico al registrar nuevos usuarios.
- El sitio puede presentar reCAPTCHA en la última pantalla; en entornos donde se active será necesario resolverlo manualmente para finalizar el registro.
