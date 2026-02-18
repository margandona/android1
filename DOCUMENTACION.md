# Documentacion del proyecto

## Resumen
Este proyecto es una aplicacion Android tipo billetera digital llamada **Alke Wallet**. Implementa arquitectura **Clean Architecture** con **MVVM**, **Retrofit**, **Picasso** y pruebas unitarias/integracion. La navegacion se mantiene con Intents y layouts XML. La persistencia local con Room esta preparada en codigo, pero esta deshabilitada temporalmente por compatibilidad KSP/Kotlin.

## Que hace la app
- Flujo inicial con splash y selector de autenticacion.
- Login y registro con validaciones.
- Home con saldo, usuario, imagen de perfil y accesos a enviar/solicitar dinero.
- Transacciones (crear y listar) con datos de ejemplo.
- Manejo de errores con estados de UI y Result.
- Imagen de perfil cargada con Picasso.

## Arquitectura final (diagrama textual)
```
Presentation (Activities + ViewModels)
        |
        v
Domain (UseCases + Models + Repository Interfaces)
        |
        v
Data (Repository Impl)
   |             |
   v             v
Local (Room)   Remote (Retrofit)
```

## Estructura de paquetes
```
com.example.actividad4/
├── core/
│   └── di/                      # ServiceLocator + ViewModelFactory
├── data/
│   ├── remote/                  # Retrofit (api, dto, mapper, datasource)
│   └── repository/              # Implementaciones de repositorio
├── domain/
│   ├── model/                   # User, Transaction, Result
│   ├── repository/              # Interfaces
│   └── usecase/                 # Login, Register, etc.
└── presentation/
    ├── login/                   # LoginActivity + VM + State
    ├── signup/                  # SignupActivity + VM + State
    ├── home/                    # HomeActivity + VM + State
    ├── send/                    # SendMoneyActivity + VM + State
    ├── utils/                   # ImageLoader (Picasso)
    └── home/adapter/            # TransactionAdapter
```

## Configuracion de BASE_URL (Retrofit)
En `app/src/main/java/com/example/actividad4/data/remote/api/RetrofitClient.kt`:
```
private const val BASE_URL = "http://localhost:8000/"
```

Ejemplo de endpoints esperados:
- POST `auth/login`
- POST `auth/register`
- GET `profile`
- GET `transactions`
- POST `transactions`

Si existe API real, reemplazar `BASE_URL` por la URL correspondiente.

## Decisiones tecnicas
- **MVVM + Clean Architecture**: separa UI, dominio y datos para facilitar pruebas y mantenimiento.
- **Retrofit + OkHttp**: cliente HTTP moderno con interceptores y timeouts.
- **Picasso**: carga simple de imagenes con cache y placeholders.
- **Manejo de errores**: `Result` + `AppException` para estados Loading/Success/Error.
- **Offline-first (Room)**: codigo listo pero deshabilitado temporalmente por KSP/Kotlin.
  - TODO: reactivar Room con Kotlin/KSP compatibles.

## Pruebas
Pruebas unitarias e integracion agregadas:
- `LoginUseCaseTest`
- `LoginViewModelTest`
- `RetrofitApiTest` con MockWebServer
- `TransactionAdapterTest`

Comandos:
```powershell
# Unit tests
.\gradlew test

# Unit tests debug
.\gradlew testDebugUnitTest
```

## Stack actual
- Kotlin 1.9.23
- AGP 9.0.1
- Retrofit 2.10.0
- OkHttp 4.10.0
- Picasso 2.8
- Coroutines 1.8.0
- LiveData/ViewModel 2.10.0
- Material Components 1.12.0

## Notas sobre Room (pendiente)
El codigo de Room (entities, dao, database y datasource) esta preparado pero deshabilitado temporalmente por conflictos con KSP. Se recomienda:
- Actualizar Kotlin/KSP a versiones compatibles, o
- Retomar Room cuando el entorno este estable.

## Archivos clave
- `app/src/main/AndroidManifest.xml`
- `app/src/main/java/com/example/actividad4/presentation/`
- `app/src/main/java/com/example/actividad4/domain/`
- `app/src/main/java/com/example/actividad4/data/`
- `app/src/main/res/layout/`
