# CatalogosApp - Aplicación Angular 20

Aplicación web construida con Angular 20 que consume la API de Catálogos (.NET) y ofrece dos pantallas: **Login** y **Consulta de catálogos con autocompletado**.

---

## Requisitos previos

| Herramienta | Versión mínima | Descarga |
|-------------|---------------|---------|
| Node.js     | **18.x** o superior | https://nodejs.org |
| npm         | **9.x** o superior  | Incluido con Node.js |

> Verifica con: `node --version` y `npm --version`

> **Importante:** La API de Spring Boot debe estar corriendo en `http://localhost:8080` antes de usar esta app.

---

## Estructura del proyecto

```
angular-app/
├── src/
│   ├── main.ts                          ← Punto de entrada
│   ├── index.html
│   ├── styles.css                       ← Estilos globales
│   ├── environments/
│   │   └── environment.ts               ← URL de la API
│   └── app/
│       ├── app.component.ts             ← Componente raíz
│       ├── app.config.ts                ← Configuración (HttpClient, Router)
│       ├── app.routes.ts                ← Rutas de la aplicación
│       ├── services/
│       │   ├── catalogo.service.ts      ← Llamadas HTTP a la API
│       │   └── auth.guard.ts            ← Guarda de rutas protegidas
│       └── pages/
│           ├── login/                   ← Pantalla de inicio de sesión
│           └── catalogos/               ← Pantalla de consulta de catálogos
├── angular.json
├── package.json
└── tsconfig.json
```

---

## Instalación y ejecución

### 1. Instalar dependencias

Desde la carpeta raíz del proyecto Angular:

```bash
npm install
```

Este comando descarga todas las dependencias listadas en `package.json`.

### 2. Ejecutar en modo desarrollo

```bash
npm start
```

Esto es equivalente a `ng serve`. La aplicación estará disponible en:

```
http://localhost:4200
```

---

## Pantallas

### 🔐 Login - `/login`

- Dos campos: **Login** y **Password**.
- Botón **Iniciar Sesión**.
- Valida localmente las credenciales:
  - Usuario: `user`
  - Contraseña: `password`
- Al iniciar sesión correctamente redirige a `/catalogos`.
- Muestra mensaje de error si las credenciales son incorrectas.

### 📋 Consulta de Catálogos - `/catalogos`

- Protegida por guarda de autenticación (redirige a `/login` si no hay sesión).
- **Campo Estado de Cambio**: conforme el usuario escribe, consulta `GET /estadoCambios?q=...` y muestra sugerencias de autocompletado.
- **Campo Periodo**: conforme el usuario escribe, consulta `GET /periodos?q=...` y muestra sugerencias.
- Al seleccionar un valor del desplegable se muestra un resumen con los valores elegidos.
- Botón **Cerrar sesión** en la barra de navegación.

---

## Variables de entorno

Si la API está en un puerto o host diferente, edita:

```
src/environments/environment.ts
```

```typescript
export const environment = {
  production: false,
  apiUrl: 'http://localhost:8080'   // ← Cambiar si es necesario
};
```

---

## Notas adicionales

- La sesión se guarda en `sessionStorage`; al cerrar la pestaña del navegador, la sesión termina.
- El autocompletado usa `debounceTime(250ms)` para no saturar la API con cada tecla.
- La aplicación usa componentes **standalone** (sin NgModule) y lazy loading de rutas.
