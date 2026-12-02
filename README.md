# horariosJava

Aplicación de escritorio en Java Swing para consultar horarios de colectivos de **Prestaciones S.A.** (Lavalle / Villa Tulumaya y alrededores, Mendoza).

Permite al usuario elegir **ruta/recorrido**, **localidad de origen**, **localidad de destino** y **tipo de día** (`Semana`, `Sábado` o `Domingo`), obteniendo la lista de servicios disponibles con sus horarios de paso y observaciones.

## Tecnologías
- **Lenguaje:** Java (JDK 21)
- **Interfaz gráfica:** Java Swing
- **Base de datos:** MySQL (JDBC)
- **Build:** Maven

## Estructura del proyecto
- `src/Main.java`: Punto de entrada.
- `src/modelo/`: Entidades de dominio, lógica de negocio y persistencia.
- `src/vista/`: Componentes Swing (Fase 4).
- `src/controlador/`: Coordinación MVC (Fase 5).
- `docs/ARQUITECTURA.md`: Documentación técnica y diagramas.

## Estado
Actualmente en Fase 2 (Modelo inicial y excepciones).