# InventoryAppMultiMod

Aplicación Android de inventario y control de stock reestructurada como proyecto **multi-módulo por features** siguiendo **Clean Architecture**. Cada feature cuenta con tres submódulos: `domain`, `data` y `ui`.

## Estructura del proyecto

```
InventoryAppMultiMod/
├── app/                    # Entry point, navegación, Application, WorkManager, permisos
├── build-logic/            # Convention plugins reutilizables
├── core/
│   ├── common/             # Value classes compartidas (JVM)
│   ├── designsystem/       # Theme, colores, tipografía, dimens
│   ├── ui/                 # Componentes Compose compartidos
│   └── database/           # Room: entities, DAOs, DTOs, seeding y AppDatabase
├── feature/
│   ├── business/           # domain/data/ui (ui vacío de momento)
│   ├── category/           # domain/data/ui
│   ├── product/            # domain/data/ui
│   ├── movement/           # domain/data/ui
│   ├── barcode/            # domain/data/ui
│   ├── dashboard/          # domain/data/ui (data vacío)
│   ├── statistics/         # domain/data/ui (data vacío)
│   └── reports/            # domain/data/ui
└── gradle/libs.versions.toml
```

### Dependencias entre módulos

- `:app` depende de todos los `:feature:*:ui` y `:feature:*:data` para que Hilt descubra bindings.
- `:core:common` es JVM puro y no puede depender de Android.
- `:core:ui` y `:core:designsystem` son bibliotecas Android con Compose.
- Cada `:feature:*:data` depende de `:core:database`, `:core:common` y del `domain` propio/ajenos cuando es necesario (por ejemplo `movement` consume `product`).

## build-logic

Ubicado en `build-logic/`, es un *included build* que centraliza la configuración de Gradle mediante *convention plugins*:

- `inventoryappmultimod.android.application`
- `inventoryappmultimod.android.library`
- `inventoryappmultimod.android.compose`
- `inventoryappmultimod.android.hilt`
- `inventoryappmultimod.android.room`
- `inventoryappmultimod.jvm.library`

Cada módulo solo aplica los plugins de alias correspondientes; por ejemplo `feature/product/ui/build.gradle.kts`:

```kotlin
plugins {
    alias(libs.plugins.inventoryappmultimod.android.library)
    alias(libs.plugins.inventoryappmultimod.android.compose)
    alias(libs.plugins.inventoryappmultimod.android.hilt)
}
```

## Arquitectura

### Clean Architecture por feature

Cada feature se divide en tres capas:

| Capa   | Responsabilidad                                              |
|--------|--------------------------------------------------------------|
| domain | Modelos, interfaces de repositorio y casos de uso puros      |
| data   | Implementación de repositorios, mappers, DAOs/Retrofit/DI    |
| ui     | Screens, ViewModels y navegación interna                     |

### Ejemplo de repositorio

`ProductRepositoryImpl` (`feature/product/data`) inyecta `ProductDao` y `CategoryDao` para mapear productos con su categoría:

```kotlin
class ProductRepositoryImpl @Inject constructor(
    private val productDao: ProductDao,
    private val categoryDao: CategoryDao
) : ProductRepository { ... }
```

## Hilt multi-módulo

Cada `:feature:*:data` declara un módulo Hilt que expone los repositorios con `@Binds`. Por ejemplo:

```kotlin
@Module
@InstallIn(SingletonComponent::class)
abstract class ProductModule {
    @Binds
    @Singleton
    abstract fun bindProductRepository(impl: ProductRepositoryImpl): ProductRepository
}
```

`:app` incluye la dependencia a todos los módulos `data` para garantizar que Hilt encuentre los bindings en tiempo de compilación.

## Navegación

Se usa **Navigation Compose con Kotlin Serialization**. Las rutas están definidas en `app/.../navigation/Routes.kt` y el grafo en `InventoryNavHost.kt`.

Ejemplo de ruta:

```kotlin
@Serializable
data class ProductDetail(val productId: String)
```

## Gráficos con YCharts

Se reemplazó MPAndroidChart por **YCharts**. La feature `statistics` consume `MonthlyProfit` desde el dominio de `movement` y lo representa con `BarChart`:

```kotlin
BarChart(
    modifier = Modifier.height(220.dp),
    barChartData = BarChartData(
        chartData = data,
        xAxisData = xAxis,
        yAxisData = yAxis,
        barStyle = BarStyle(...)
    )
)
```

## Reportes

La feature `reports` exporta:

- **Inventario → PDF** usando `PdfDocument`.
- **Movimientos → Excel** usando Apache POI.

Los archivos se generan en `context.cacheDir` y se comparten mediante `FileProvider` con authority `${applicationId}.fileprovider`.

## Permisos

El `AndroidManifest.xml` de `:app` declara:

- `INTERNET`
- `CAMERA`
- `POST_NOTIFICATIONS`
- `VIBRATE`

## Estado del build

El código fuente está completo. Sin embargo, **la compilación no pudo verificarse** porque Gradle no resuelve el plugin `com.google.devtools.ksp:2.2.10-1.0.31` en los repositorios públicos. Para poder compilar es necesario:

1. Ajustar `libs.versions.toml` a versiones publicadas conocidas, por ejemplo:
   - `kotlin = "2.1.20"`
   - `ksp = "2.1.20-1.0.32"`
   - `agp = "8.9.0"`
2. O proveer un repositorio/caché local donde exista `2.2.10-1.0.31`.

## Próximos pasos sugeridos

- Ajustar versiones del catálogo y validar `./gradlew :app:assembleDebug`.
- Implementar las pantallas de `business` (`BusinessListScreen`, `BusinessFormScreen`) que dejaron fuera del alcance inicial.
- Reemplazar el `businessId` hardcodeado `"business-default"` por selección real de negocio.
- Agregar Worker periódico de sincronización remota en `SyncWorker`.
- Migrar textos hardcodeados a `strings.xml` si se requiere localización.

## Comandos útiles

```bash
# Compilar APK debug
./gradlew :app:assembleDebug

# Ver dependencias de un módulo
./gradlew :app:dependencies --configuration implementation

# Ejecutar lint
./gradlew :app:lintDebug
```
