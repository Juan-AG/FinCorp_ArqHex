🏦 FinCorp - Sistema de Créditos Internos

Sistema backend desarrollado con Arquitectura Hexagonal (Ports & Adapters) para la gestión de créditos internos de empleados. Permite crear, consultar y administrar créditos aplicando reglas de negocio desacopladas de la infraestructura.

1. Requisitos Funcionales (RF) y Atributos de Calidad
✅ Funcionalidades implementadas

RF1: Crear solicitud de crédito con evaluación automática (APROBADO / RECHAZADO)

RF2: Consultar crédito por ID

RF3: Listar todos los créditos

RF4: Filtrar créditos por estado

RF5: Filtrar créditos por empleado

RF6: Eliminar un crédito

⚙️ Regla de negocio clave

El monto solicitado no puede superar el 30% del salario base.

Si cumple → APROBADO
Si no cumple → RECHAZADO

La lógica reside exclusivamente en el dominio, sin depender de base de datos ni frameworks.

🧪 Atributos de calidad priorizados

Mantenibilidad: cada capa puede modificarse sin afectar las demás

Testeabilidad: el dominio se prueba sin dependencias externas

Separación de responsabilidades: cada capa cumple un rol específico

Desacoplamiento: uso de interfaces (puertos)

2. Diseño Hexagonal (Mapping)
<img width="341" height="295" alt="image" src="https://github.com/user-attachments/assets/ac3830fc-2323-4498-85f6-cc411fe8d7c6" />

3. Estructura de Carpetas
```
src/main/java/com/fincorp/
│
├── domain/
│   ├── model/
│   │   └── Credit.java
│   └── service/
│       └── CreditApprovalService.java
│
├── application/
│   ├── port/
│   │   ├── in/
│   │   │   └── CreditUseCase.java
│   │   └── out/
│   │       └── CreditRepository.java
│   └── service/
│       └── CreditService.java
│
├── infrastructure/
│   ├── config/
│   │   └── BeanConfiguration.java
│   ├── controller/
│   │   └── CreditController.java
│   └── persistence/
│       ├── adapter/
│       │   └── CreditPersistenceAdapter.java
│       ├── entity/
│       │   └── CreditEntity.java
│       └── repository/
│           └── SpringDataCreditRepository.java
│
└── FinCorpApplication.java
```

6. Patrones de Diseño Aplicados
🔹 Factory Method — Credit.java

La creación del crédito se realiza mediante un método estático create(), asegurando que:

Siempre se aplique la regla del 30%

No se creen objetos en estado inválido


🔹 Ports & Adapters (Arquitectura Hexagonal)

El dominio define interfaces (CreditUseCase, CreditRepository)

La infraestructura implementa estas interfaces

El dominio no conoce frameworks como Spring o JPA


🔹 Command — CreateCreditCommand

Encapsula los datos de entrada como un objeto inmutable.

Desacopla HTTP de la lógica de negocio

Facilita validaciones


🔹 Chain of Responsibility — GlobalExceptionHandler

Centraliza el manejo de excepciones:

Traduce errores del dominio a respuestas HTTP

Evita contaminar el dominio con lógica web


5. Documentación de API (Endpoints y cURL)

   
📌 Crear crédito


POST /api/v1/credits

curl -X POST http://localhost:8080/api/v1/credits \
-H "Content-Type: application/json" \
-d '{
  "employeeId": "123",
  "employeeName": "Juan",
  "requestedAmount": 1000,
  "baseSalary": 5000
}'



📌 Obtener crédito por ID

GET /api/v1/credits/{id}

curl http://localhost:8080/api/v1/credits/1



📌 Listar todos los créditos

GET /api/v1/credits

curl http://localhost:8080/api/v1/credits


📌 Filtrar por estado

GET /api/v1/credits?status=APROBADO

curl "http://localhost:8080/api/v1/credits?status=APROBADO"


📌 Filtrar por empleado

GET /api/v1/credits?employeeId=123

curl "http://localhost:8080/api/v1/credits?employeeId=123"


📌 Eliminar crédito

DELETE /api/v1/credits/{id}

curl -X DELETE http://localhost:8080/api/v1/credits/1


Inversión de Dependencia
CreditService nunca importa CreditPersistenceAdapter directamente. Depende únicamente de la interfaz CreditRepository, que vive en application/port/out/. CreditPersistenceAdapter (infraestructura) es quien implementa esa interfaz. Spring resuelve la implementación concreta en BeanConfiguration.java.

CreditService → CreditRepository (puerto en application/port/out/)
                        ↑
        CreditPersistenceAdapter (infrastructure/persistence/adapter/)
        
El dominio y la aplicación nunca apuntan hacia infraestructura. La dependencia se invirtió.


Lógica de Negocio (Regla de Oro)

Reside exclusivamente en domain/model/Credit.java, método applyApprovalRule(). Calcula si el monto solicitado supera el 30% del salario y asigna APROBADO o RECHAZADO. No recibe parámetros externos, no consulta BD, no llama ningún servicio. Es lógica pura y determinista.

Puertos y Adaptadores en Ejecución
```
HTTP Request
     ↓
CreditController          → Adaptador de entrada   (infrastructure/controller/)
     ↓
CreditUseCase             → Puerto de entrada       (application/port/in/)
     ↓
CreditService             → Implementa el caso de uso (application/service/)
     ↓ Credit.create() → applyApprovalRule() aquí
CreditRepository          → Puerto de salida        (application/port/out/)
     ↓
CreditPersistenceAdapter  → Adaptador de salida     (infrastructure/persistence/adapter/)
     ↓
MySQL
```
Los puertos son las interfaces. Los adaptadores son las clases de infraestructura que las implementan. Spring conecta ambos en BeanConfiguration.java.
