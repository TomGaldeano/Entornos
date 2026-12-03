   # Task List

## Decisiones de modelado

`Task` representa una tarea y conserva su identidad, descripción y estado de finalización. `Proyecto` e `Identificador` son objetos de valor: encapsulan el nombre del proyecto y el ID de la tarea, y definen igualdad por su valor.

Las tareas pueden tener un plazo opcional, representado con `LocalDate` y asignado mediante `deadline <ID> <yyyy-MM-dd>`.
El comando `today` muestra las tareas pendientes cuyo plazo coincide con la fecha actual.

Las vistas se consultan con `view by date` (agrupadas por fecha de creación), `view by deadline` (ordenadas por fecha límite, sin plazo al final) y `view by project` (agrupadas por proyecto). El comando anterior `show` se mantiene como alias de `view by project`.

Los IDs aceptan letras y números, sin espacios ni caracteres especiales. Para asignar uno al crear una tarea, usa `add task <project> --id <ID> <description>`. Si omites `--id`, se genera un ID secuencial; los IDs duplicados no se admiten. Los comandos `check`, `uncheck`, `delete` y `deadline` aceptan cualquiera de los dos tipos de ID. `delete <ID>` elimina permanentemente la tarea indicada.

## Separación de responsabilidades

`Command` interpreta las órdenes de texto y las convierte en datos tipados. `TaskList` contiene las operaciones y el estado de proyectos y tareas en memoria. `TaskListConsole` es el adaptador de entrada/salida: lee comandos, delega en `TaskList` y presenta los resultados. El punto de entrada de la aplicación también está en el adaptador de consola.

La lógica de tareas no depende de APIs de consola; la infraestructura de consola está concentrada en `TaskListConsole`. El almacenamiento sigue siendo en memoria dentro de `TaskList`, sin repositorio persistente.
