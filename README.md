# Backend ARcode

API REST con Spring Boot, Spring Data JPA, validación y MySQL.

## Configuración
La configuración de conexión está en `src/main/resources/application.properties`. Por defecto utiliza:
- Host: localhost:3306
- Base de datos: arcode
- Usuario: root
- Contraseña: vacía

## Variables de entorno
Copia `.env.example` como `.env` y completa los valores (el `.env` esta en `.gitignore`).
En local el backend carga el `.env` de la raiz automaticamente (`spring.config.import`). En otros entornos:
- Docker: `docker run --env-file .env -p 8080:8080 <imagen>`
- Hosting (Render, Railway, etc.): carga cada variable en su panel de variables de entorno.

Variables: `DB_URL` (o `DB_NAME`), `DB_USER`, `DB_PASSWORD`, `CORS_ORIGENES`,
`COOKIE_SAMESITE`, `COOKIE_SECURE`, `PORT` (la asigna el hosting; por defecto 8080) y `SPRING_JPA_SHOW_SQL`.

## Componentes principales

```
└── 📁backend
    └── 📁.mvn
        └── 📁wrapper
            ├── maven-wrapper.properties
    └── 📁src
        └── 📁main
            └── 📁java
                └── 📁com
                    └── 📁arcode
                        └── 📁arcode
                            └── 📁controller
                                ├── BodegasController.java
                                ├── ClientesController.java
                                ├── PedidosController.java
                                ├── ProductosController.java
                                ├── ProveedoresController.java
                            └── 📁DTO
                                ├── LoginDTO.java
                            └── 📁model
                                ├── Bodegas.java
                                ├── Clientes.java
                                ├── Pedidos.java
                                ├── Productos.java
                                ├── Proveedores.java
                            └── 📁repository
                                ├── BodegasRepository.java
                                ├── ClientesRepository.java
                                ├── PedidosRepository.java
                                ├── ProductosRepository.java
                                ├── ProveedoresRepository.java
                            └── 📁security
                                ├── AuthInterceptor.java
                                ├── Contrasenas.java
                                ├── WebConfig.java
                            ├── ArcodeApplication.java
            └── 📁resources
                ├── application.properties
        └── 📁test
            └── 📁java
                └── 📁com
                    └── 📁arcode
                        └── 📁arcode
                            ├── ArcodeApplicationTests.java
    └── 📁target
        └── 📁classes
            └── 📁com
                └── 📁arcode
                    └── 📁arcode
                        └── 📁controller
                            ├── BodegasController.class
                            ├── ClientesController.class
                            ├── PedidosController.class
                            ├── ProductosController.class
                            ├── ProveedoresController.class
                        └── 📁DTO
                            ├── LoginDTO.class
                        └── 📁model
                            ├── Bodegas.class
                            ├── Bodegas$BodegasBuilder.class
                            ├── Clientes.class
                            ├── Clientes$ClientesBuilder.class
                            ├── Pedidos.class
                            ├── Pedidos$PedidosBuilder.class
                            ├── Productos.class
                            ├── Productos$ProductosBuilder.class
                            ├── Proveedores.class
                            ├── Proveedores$ProveedoresBuilder.class
                        └── 📁repository
                            ├── BodegasRepository.class
                            ├── ClientesRepository.class
                            ├── PedidosRepository.class
                            ├── ProductosRepository.class
                            ├── ProveedoresRepository.class
                        └── 📁security
                            ├── AuthInterceptor.class
                            ├── Contrasenas.class
                            ├── WebConfig.class
                        ├── ArcodeApplication.class
            ├── application.properties
        └── 📁generated-sources
            └── 📁annotations
        └── 📁generated-test-sources
            └── 📁test-annotations
        └── 📁maven-status
            └── 📁maven-compiler-plugin
                └── 📁compile
                    └── 📁default-compile
                        ├── createdFiles.lst
                        ├── inputFiles.lst
                └── 📁testCompile
                    └── 📁default-testCompile
                        ├── createdFiles.lst
                        ├── inputFiles.lst
        └── 📁test-classes
            └── 📁com
                └── 📁arcode
                    └── 📁arcode
                        ├── ArcodeApplicationTests.class
    ├── mvnw
    ├── mvnw.cmd
    ├── pom.xml
    └── README.md
```

# Info
El servidor queda disponible en http://localhost:8080. El frontend React utiliza las rutas `/api/clientes`, `/api/productos`, `/api/pedidos`, `/api/proveedores` y `/api/bodegas`.