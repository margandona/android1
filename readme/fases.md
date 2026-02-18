Actúa como un Android Lead Engineer. Estás en Android Studio con GitHub Copilot y tienes que TRABAJAR SOBRE EL PROYECTO EXISTENTE (NO CREAR UNO NUEVO). Primero analiza el código actual, su estructura y dependencias, y luego implementa las mejoras del proyecto “Alke Wallet” según la pauta: MVVM + Retrofit (API REST) + Room (BD local) + Picasso (imagen de perfil) + manejo de errores + pruebas unitarias/integración + documentación.

REGLAS GENERALES
- NO reinicies el proyecto desde cero.
- Mantén Kotlin + XML y la navegación actual por Intents (por ahora), salvo que sea estrictamente necesario cambiarla.
- Respeta la estructura existente tipo Clean Architecture: presentation / domain / data.
- Implementa cambios por FASES y por COMMITS lógicos. Al final de cada fase, el proyecto debe compilar y correr.
- Cada fase debe incluir: cambios de código + verificación (run) + lista de archivos tocados.
- Si faltan datos (p.ej. URL de API/endpoints), implementa interfaces + modelos + placeholders y deja TODOs claros con ejemplo de cómo configurar.

OBJETIVO FUNCIONAL (mínimo viable)
1) Registro + Login (con validaciones y estado de sesión básico).
2) Pantalla Home con: saldo/usuario + botón a “Crear transacción” + acceso a “Historial”.
3) Historial de transacciones: listar (fecha, monto, descripción).
4) Crear transacción: POST a API y persistir localmente.
5) Persistencia offline: Room guarda perfil + transacciones; si no hay internet, mostrar lo local.
6) Imagen de perfil cargada con Picasso (URL remota o recurso local si no hay URL).

FASE 0 — AUDITORÍA DEL PROYECTO (solo lectura + plan)
- Recorre el proyecto y resume:
    - arquitectura/capas actuales, Activities existentes, repositorios actuales (hardcodeados), modelos actuales
    - dependencias Gradle actuales, version de Kotlin/AGP, librerías ya instaladas
    - puntos donde hoy están hardcodeados los datos
- Propón un PLAN de fases (1..N) con entregables por fase.

FASE 1 — PREPARAR BASE MVVM + DI LIGERO
- En presentation:
    - crea ViewModels para cada pantalla principal (Login/Register/Home/History/NewTransaction)
    - implementa UI state (sealed class o data class) y validaciones
- En domain:
    - define interfaces de repositorio (UserRepository, TransactionRepository)
    - crea UseCases: Login, Register, GetProfile, GetTransactions, CreateTransaction, SyncTransactions
- En data:
    - crea implementaciones RepositoryImpl conectando a sources (por ahora stubs)
- Agrega un mecanismo simple de inyección (factory manual o Service Locator). No uses Hilt salvo que ya exista.
- Asegura compilación y ejecución.

FASE 2 — ROOM (Persistencia local)
- Implementa Room:
    - Entities: UserEntity, TransactionEntity
    - DAO: UserDao, TransactionDao (CRUD + queries para listar por fecha)
    - Database: AppDatabase
- Implementa LocalDataSource (Room) y úsalo desde RepositoryImpl.
- Implementa estrategia offline-first:
    - GetTransactions lee de Room y refresca cuando hay red
    - Cache: al obtener de API, guardar en Room
- Agrega migraciones o fallbackToDestructiveMigration si es un proyecto académico (documenta la decisión).
- Asegura compilación y ejecución.

FASE 3 — RETROFIT (API REST)
- Agrega Retrofit + OkHttp + Logging interceptor (solo debug).
- Crea ApiService con endpoints:
    - POST /login (o placeholder) -> LoginResponse
    - POST /register (o placeholder)
    - GET /transactions
    - POST /transactions
    - GET /profile (si aplica)
- Si no hay API real:
    - deja BASE_URL en BuildConfig y un MockWebServer para tests
    - implementa modelos Request/Response y mappers a domain
- Implementa RemoteDataSource y úsalo desde RepositoryImpl.
- Manejo de errores: try/catch, HttpException, IOException, timeouts; mapear a errores de dominio.
- Asegura compilación y ejecución.

FASE 4 — IMAGEN PERFIL CON PICASSO
- En la pantalla de perfil/home: carga imagen con Picasso desde URL (si existe), con placeholder y error drawable.
- Si no hay URL, permite seleccionar un recurso local por defecto y guarda la “referencia” en Room.

FASE 5 — UX / ERRORES / ESTADOS
- Añade estados: Loading/Success/Error en ViewModels.
- Mensajes de error claros para:
    - sin internet
    - credenciales inválidas
    - fallo servidor
    - fallo BD
- Evita crash por nulls, usa Result/Either o sealed class.

FASE 6 — PRUEBAS
- Unit tests:
    - ViewModels (con fake repositories)
    - UseCases
    - DAOs (Room in-memory)
- Integration tests:
    - Retrofit con MockWebServer
- Asegura que los tests corran.

FASE 7 — DOCUMENTACIÓN
- Actualiza DOCUMENTACION.md:
    - arquitectura final (diagramita textual)
    - cómo configurar BASE_URL
    - decisiones (offline-first, caching, errores)
    - cómo ejecutar tests
    - estructura de paquetes

ENTREGABLE POR FASE
Para cada fase, entrega:
- Lista de tareas realizadas
- Archivos creados/modificados
- Cómo probar manualmente (pasos)
- Nota de riesgos o TODOs

IMPORTANTE
- Mantén el package name actual si cambiarlo implica refactor grande; documenta si es “com.example.actividad4”.
- No rompas pantallas ya implementadas; refactor incremental.
- Prioriza cumplimiento de: MVVM + Room + Retrofit + manejo de errores + tests.

Empieza ahora por FASE 0: analiza el proyecto existente y escribe el plan de fases con el detalle anterior, y luego implementa FASE 1.
