# AGENTS.md

Instrucciones para el agente que ayuda a resolver el ejercicio de Programación Multimedia y Dispositivos Móviles (Android con Kotlin).
 
---

## 1. Ejercicio

### Título
Aplicación TechSupport: registro y consulta de incidencias

### Descripción
Desarrolla una aplicación Android llamada TechSupport para registrar y consultar incidencias técnicas relacionadas con equipos o aulas. Cada incidencia incluirá una imagen. La aplicación incluirá una pantalla principal con ConstraintLayout, SwipeRefreshLayout y RecyclerView; un formulario de alta con selectores de fecha y hora y una opción para seleccionar la imagen; y una pantalla de detalle que recibirá la incidencia.

### Funcionalidad

* Modelo de datos: `data class Incidencia` con los campos `id`, `titulo`, `equipo o aula`, `descripcion`, `fecha`, `hora`, `imagen` y `estado` (resuelta: Boolean).
* Pantalla principal (`activity_main.xml`): Toolbar, una acción para crear una nueva incidencia y un SwipeRefreshLayout que contiene un RecyclerView.
* Formulario de alta (`NuevaIncidenciaActivity`): campos para el título, el equipo o aula y la descripción; controles para seleccionar la fecha y la hora, con DatePickerDialog y TimePickerDialog; y una opción para elegir la imagen de la incidencia.
* Validación: los campos obligatorios no pueden estar vacíos, y debe haberse seleccionado una imagen antes de guardar.
* Pantalla de detalle (`IncidenciaDetalleActivity`): al seleccionar una incidencia del RecyclerView, se abre esta pantalla y se envía la incidencia mediante un Intent. Muestra todos sus datos, incluida la imagen. Permite cambiar el estado entre Resuelta y Pendiente y devuelve la incidencia actualizada a MainActivity.
* Ordenación del listado: al deslizar y actualizar en SwipeRefreshLayout, se muestran primero las incidencias no resueltas y después las resueltas. Dentro de cada grupo, se muestran primero las más recientes y después las más antiguas.

### Pantallas (Activities)
* MainActivity: pantalla principal con la lista de incidencias.
* NuevaIncidenciaActivity: formulario de alta de una incidencia.
* IncidenciaDetalleActivity: detalle de una incidencia, con cambio de estado.

### Arquitectura
* MainActivity: muestra la lista en un RecyclerView dentro de un SwipeRefreshLayout, y gestiona la ordenación.
* NuevaIncidenciaActivity: formulario de alta.
* IncidenciaDetalleActivity: muestra el detalle y permite cambiar el estado.
* `data class Incidencia`: modelo de datos.
* `cargarDatosEjemplo()`: función que carga las incidencias de ejemplo (ver sección 7).

### Formato de salida esperado
Pantalla principal: barra superior azul con el título "TechSupport" y el subtítulo "Incidencias técnicas registradas". Debajo, una lista de tarjetas con un icono según el tipo de equipo, el título, el equipo o aula, la fecha y la hora, y una pastilla con el estado (Pendiente o Resuelta).

Pantalla de detalle: barra azul con el título "Detalle de la incidencia". Debajo, el título de la incidencia, el equipo o aula, la fecha, la hora, el estado, la imagen, la descripción y un botón para cambiar el estado.

Pantalla de nueva incidencia: barra azul con el título "Nueva incidencia". Campos "Título de la incidencia", "Equipo o aula" y "Tipo de incidencia" (desplegable), "Descripción", botones de fecha y hora, y el botón "Guardar incidencia".
 
---

## 2. Tecnologías

* Lenguaje: Kotlin 2.2.10
* Plataforma: Android, minSdk 33 (Android 13, API 33)
* IDE: Android Studio
* Sistema de compilación: Gradle con Kotlin DSL (`build.gradle.kts`)
* Librerías pedidas por el enunciado: ConstraintLayout, SwipeRefreshLayout y RecyclerView

---

## 3. Reglas para el agente

1. Lee el esqueleto de las clases antes de escribir nada. Mantén sus nombres, sus funciones y sus comentarios TODO.
2. Antes de añadir, quitar o modificar cualquier función, propiedad o clase, pregunta primero y espera confirmación.
3. Usa código sencillo, pensado para alumnos. No optimices ni añadas complejidad que no pida el enunciado.
4. Usa solo lo que aparece en los apuntes de la sección 4. Si necesitas algo que no está, pregunta antes.
5. Explica el código en comentarios breves en español, sin escribir ensayos.
6. No añadas funcionalidades extra (logs, menús, validaciones, hilos, animaciones, persistencia) salvo que se pidan.
7. No modifiques `build.gradle.kts`, `settings.gradle.kts` ni `libs.versions.toml`. Si hace falta una dependencia, pregunta antes.
8. Antes de dar el código por bueno, comprueba que la pantalla o la salida coincide con el formato de la sección 1.
9. Usa exactamente los nombres de clases, activities y campos del enunciado y del código de ejemplo (`Incidencia`, `NuevaIncidenciaActivity`, `IncidenciaDetalleActivity`, `MainActivity`).

---

## 4. Permitido según los apuntes

### Kotlin (UD02 y UD03)
* `val` por defecto. `var` solo cuando el valor deba cambiar
* `const val` para constantes y `companion object` para miembros de clase
* Interpolación de cadenas (`"$nombre"`) en lugar de concatenar
* `when` para varias opciones, `if` como expresión
* Nulabilidad con `?`, `?:`, `as?` y `try-catch`
* `listOf` / `mutableListOf`, `mapOf` / `mutableMapOf`, `filter`, `map`, `forEach`
* `data class` para modelos, con `copy()`
* Constructor primario, bloques `init` y funciones con parámetros por defecto
* `enum class` para opciones fijas. `sealed class` si cada caso necesita datos distintos
* `lateinit` solo con `var` y nunca con tipos primitivos. `lazy` para `val`
* `object` para singletons
* Funciones de alcance: `let`, `apply`, `run`, `also`, `with`

### Interfaz (UD04 y UD05)
* Layouts en XML dentro de `res/layout/`, con un solo elemento raíz
* `ConstraintLayout` como layout principal. `LinearLayout` para casos simples
* `dp` para tamaños y márgenes, `sp` para textos
* `match_parent` y `wrap_content`
* `margin` para separar elementos y `padding` para separar el contenido del borde
* `android:contentDescription` en imágenes y botones de imagen
* Textos en `res/values/strings.xml`, colores en `colors.xml`, dimensiones en `dimens.xml`
* Temas y estilos en `res/values/themes.xml`
* ViewBinding en lugar de `findViewById`
* Listeners con lambdas (`setOnClickListener { ... }`)
* `AlertDialog` (con `Builder`) y `Toast`
* `DatePickerDialog` y `TimePickerDialog`, con su listener `onDateSet` y `onTimeSet`
* Menús en XML dentro de `res/menu/`, con `onCreateOptionsMenu` y `onOptionsItemSelected`
* Menú contextual con `registerForContextMenu`, `onCreateContextMenu` y `onContextItemSelected`

### Listas (UD06)
* `RecyclerView` con su `LayoutManager`
* Modelo (`data class`), layout del ítem, `Adapter` y `ViewHolder`
* `ListAdapter` con `DiffUtil.ItemCallback` y `submitList()`
* `setHasFixedSize(true)` si el tamaño de la lista es fijo
* `CardView` para mostrar cada elemento en una tarjeta
* Carga de imágenes con Glide o Picasso, con placeholder

### Ciclo de vida y navegación (UD01)
* Métodos de la Activity: `onCreate`, `onStart`, `onResume`, `onPause`, `onStop`, `onDestroy`
* `Intent` explícito para abrir otra Activity
* Activities declaradas en `AndroidManifest.xml`

### Pedido por el enunciado o por el usuario (no aparece en los apuntes)
* `SwipeRefreshLayout`
* `ImageView` con `setImageResource(R.drawable.nombre_imagen)` para mostrar una imagen de `res/drawable/` (en los apuntes, UD04, solo se indica que ImageView muestra imágenes desde drawables)

---

## 5. Prohibido según los apuntes

No uses ninguno de estos elementos, porque el temario los desaconseja o no aparecen:

### Kotlin
* `var` por defecto, o reasignar un `val`
* Concatenar cadenas con `+` cuando se puede interpolar
* `lateinit` con tipos primitivos
* `data class` que sean `open`, `abstract`, `sealed` o `inner`
* Código propio en el constructor primario (usa `init`)
* Ignorar la nulabilidad (`!!` sin necesidad)

### Interfaz
* `findViewById`
* Medidas en `px`
* Tamaños absolutos en píxeles para ancho o alto de un layout
* `RelativeLayout` salvo que sea imprescindible
* `LinearLayout` o `RelativeLayout` anidados sin necesidad
* Construir la interfaz por código cuando puede hacerse en XML
* Literales de texto en el código Kotlin (van en `strings.xml`)
* `android:onClick` en Fragments

### Listas
* `notifyDataSetChanged()` en listas que cambian con frecuencia (usa `DiffUtil` o `ListAdapter`)

### Otros
* Librerías, componentes o funciones que no aparezcan en la sección 4 sin preguntar antes

Si crees que hace falta algo prohibido, pregunta antes de usarlo.
 
---

## 6. Estructura de archivos

```
TechSupport/
├── app/
│   ├── build.gradle.kts              (no modificar)
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml
│           ├── java/
│           │   └── (carpetas del paquete: una por cada punto del nombre)/
│           │       ├── MainActivity.kt
│           │       ├── NuevaIncidenciaActivity.kt
│           │       ├── IncidenciaDetalleActivity.kt
│           │       └── CargarEjemplos.kt
│           └── res/
│               ├── layout/
│               │   ├── activity_main.xml
│               │   ├── activity_nueva_incidencia.xml
│               │   └── activity_incidencia_detalle.xml
│               ├── menu/              (si hay menús)
│               ├── values/
│               │   ├── strings.xml
│               │   ├── colors.xml
│               │   ├── dimens.xml
│               │   └── themes.xml
│               ├── mipmap/            (iconos de la app)
│               └── drawable/          (imágenes de las incidencias)
```

Cada punto del nombre del paquete es una carpeta distinta, y las clases Kotlin van dentro de la última.
 
---

## 7. Código proporcionado

Este código viene en el enunciado y se añade tal cual, sin cambiar nada. Va en `CargarEjemplos.kt`.

```kotlin
private fun cargarDatosEjemplo() {
    incidencias.addAll(
        listOf(
            Incidencia(
                id = 1L,
                titulo = "Proyector sin imagen",
                equipoAula = "Aula 12",
                descripcion = "El proyector no muestra señal desde el portátil del docente.",
                fecha = "27/11/2026",
                hora = "10:35",
                resuelta = false,
                tipo = TipoIncidencia.PROYECTOR
            ),
            Incidencia(
                id = 2L,
                titulo = "Wi-Fi intermitente",
                equipoAula = "Laboratorio A",
                descripcion = "La conexión inalámbrica se cae cada pocos minutos.",
                fecha = "26/11/2026",
                hora = "12:10",
                resuelta = true,
                tipo = TipoIncidencia.CONEXION
            ),
            Incidencia(
                id = 3L,
                titulo = "Impresora atascada",
                equipoAula = "Sala de profesores",
                descripcion = "La impresora muestra error de papel atascado.",
                fecha = "25/11/2026",
                hora = "09:15",
                resuelta = false,
                tipo = TipoIncidencia.IMPRESORA
            ),
            Incidencia(
                id = 4L,
                titulo = "Pizarra digital no responde",
                equipoAula = "Aula 5",
                descripcion = "El tacto no responde en la zona inferior de la pizarra.",
                fecha = "24/11/2026",
                hora = "16:40",
                resuelta = true,
                tipo = TipoIncidencia.PANTALLA_DIGITAL
            ),
            Incidencia(
                id = 5L,
                titulo = "Windows no inicia",
                equipoAula = "Aula 3",
                descripcion = "El equipo se queda en la pantalla de arranque de Windows.",
                fecha = "23/11/2026",
                hora = "11:20",
                resuelta = false,
                tipo = TipoIncidencia.SOFTWARE
            ),
            Incidencia(
                id = 6L,
                titulo = "Ratón sin respuesta",
                equipoAula = "Aula 8",
                descripcion = "El ratón inalámbrico no mueve el cursor.",
                fecha = "22/11/2026",
                hora = "09:05",
                resuelta = false,
                tipo = TipoIncidencia.PERIFERICO
            ),
            Incidencia(
                id = 7L,
                titulo = "Monitor sin imagen",
                equipoAula = "Laboratorio B",
                descripcion = "El monitor permanece en negro aunque el equipo está encendido.",
                fecha = "21/11/2026",
                hora = "13:45",
                resuelta = true,
                tipo = TipoIncidencia.MONITOR
            )
        )
    )
}
```

Este código usa `incidencias`, `Incidencia` y `TipoIncidencia`. `Incidencia` está en el enunciado, pero `incidencias` y `TipoIncidencia` no están definidas en ningún sitio: pregunta antes de crearlas.
 
---

## 8. Criterios de entrega

* [ ] La app compila en Android Studio sin errores.
* [ ] La app arranca en la pantalla principal (MainActivity).
* [ ] La lista muestra las incidencias con su imagen, título, equipo o aula, fecha, hora y estado.
* [ ] El listado se ordena: primero no resueltas, después resueltas; dentro de cada grupo, las más recientes primero.
* [ ] El formulario valida los campos obligatorios y exige haber seleccionado una imagen.
* [ ] El formulario usa selectores de fecha y hora (DatePickerDialog y TimePickerDialog).
* [ ] El detalle permite cambiar el estado entre Resuelta y Pendiente y devuelve la incidencia actualizada a MainActivity.
* [ ] Se usa ViewBinding y no `findViewById`.
* [ ] Los textos están en `strings.xml` y las medidas en `dp` y `sp`.
* [ ] Los nombres de clases coinciden con los del enunciado.
* [ ] `CargarEjemplos.kt` contiene el código de la sección 7 sin cambios.
* [ ] Las clases que no aparecen en el enunciado no se han añadido sin confirmación.
* [ ] `build.gradle.kts` no se ha modificado.
* [ ] El código es sencillo y tiene comentarios breves en español.