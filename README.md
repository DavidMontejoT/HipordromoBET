# Hipódromo BET

Aplicación de apuestas de carreras de caballos con resultados aleatorios. Elegí tu caballo, apostá y corré la carrera.

## Stack

- **Backend**: Java 17 + Spring Boot 3.2
- **Frontend**: React 18

## Estructura

```
hipodromoBET/
├── backend/                          # API REST en Java
│   ├── pom.xml
│   └── src/main/java/com/hipodromo/
│       ├── HipodromoApplication.java # Entry point
│       ├── config/CorsConfig.java    # CORS para dev local
│       ├── controller/RaceController.java  # Endpoints /api
│       ├── model/
│       │   ├── Horse.java
│       │   ├── Bet.java
│       │   └── RaceResult.java
│       └── service/RaceService.java  # Lógica de carrera y aleatoriedad
├── frontend/                         # SPA en React
│   ├── package.json
│   └── src/
│       ├── App.js                    # Componente principal
│       ├── App.css                   # Estilos
│       └── components/
│           ├── BetPanel.js           # Selección de caballo y monto
│           ├── RaceTrack.js          # Animación de la carrera
│           └── Results.js            # Tabla de posiciones y resultado
└── README.md
```

## API Endpoints

| Método | Ruta        | Descripción                        |
|--------|-------------|------------------------------------|
| GET    | /api/horses | Lista de caballos con sus odds     |
| POST   | /api/race   | Corre la carrera (body opcional con apuesta) |

### POST /api/race

```json
{
  "horseId": 1,
  "amount": 100
}
```

Si no se envía body, la carrera corre sin apuesta (modo espectador).

## Cómo levantar

### Requisitos

- Java 17+
- Maven 3.8+
- Node.js 18+

### Backend

```bash
cd backend
mvn spring-boot:run
```

La API queda corriendo en `http://localhost:8080`.

### Frontend

```bash
cd frontend
npm install
npm start
```

El frontend abre en `http://localhost:3000`.

## Cómo funciona

1. **Elegí un caballo** del dropdown (cada uno tiene odds distintas: mientras más altas, más paga pero menos chances tiene).
2. **Definí el monto** a apostar.
3. Presioná **¡Correr!** — la carrera se ejecuta con resultado 100% aleatorio.
4. Si elegiste el caballo ganador, multiplicás tu apuesta por las odds. Si no, perdés.
5. También podés dejar "Sin apuesta" para mirar nomás.

## Caballos

| # | Nombre       | Color          | Odds  |
|---|-------------|----------------|-------|
| 1 | Relámpago   | Rojo           | x2.0  |
| 2 | Tormenta    | Azul           | x3.5  |
| 3 | Huracán     | Violeta        | x4.0  |
| 4 | Torbellino  | Verde          | x5.0  |
| 5 | Centella    | Ámbar          | x6.0  |
| 6 | Vendaval    | Rosa           | x8.0  |

## Licencia

MIT
