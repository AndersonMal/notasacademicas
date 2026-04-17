# 📚 API Notas Académicas - Spring Boot

API REST para la gestión de alumnos, materias y notas. Permite realizar operaciones CRUD y registrar notas por alumno en cada materia.

---

## 🚀 Tecnologías utilizadas

* Java 17
* Spring Boot
* Spring Data JPA
* MySQL
* Docker

---

## ⚙️ Configuración mediante variables de entorno

La aplicación está configurada para utilizar variables de entorno, evitando dejar configuraciones quemadas.

Variables requeridas:

```
DB_URI=jdbc:mysql://db:3306/colegio_bd?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC
DB_USER=root
DB_PASSWORD=tu_password
DB_DRIVER=com.mysql.cj.jdbc.Driver
```

Estas variables se configuran automáticamente en el archivo `docker-compose.yml`.

---

## 🐳 Despliegue con Docker

### 🔧 Requisitos

* Docker instalado
* Docker Compose

---

## ▶️ Ejecución del proyecto (máximo 10 comandos)

```bash
git clone <URL_DEL_REPOSITORIO>
cd <NOMBRE_DEL_PROYECTO>
./mvnw clean package -DskipTests
docker-compose up --build
```

---

## 🌐 Acceso a la API

Una vez levantado el proyecto:

```
http://localhost:8081
```

---

## 📌 Endpoints disponibles

### 👨‍🎓 Alumno

* GET /api/alumnos → Listar todos
* GET /api/alumnos/{id} → Consultar por ID
* POST /api/alumnos → Crear
* PUT /api/alumnos/{id} → Actualizar
* DELETE /api/alumnos/{id} → Eliminar

---

### 📘 Materia

* GET /api/materias
* GET /api/materias/{id}
* POST /api/materias
* PUT /api/materias/{id}
* DELETE /api/materias/{id}

---

### 📝 Nota

* POST /api/notas → Registrar nota
* GET /api/notas → Listar todas
* GET /api/notas/{id} → Consultar por ID
* PUT /api/notas/{id}
* DELETE /api/notas/{id}

---

## 🧪 Datos de prueba

Se incluye un backup de la base de datos con datos de prueba en:

```
/database/backup.sql
```

Este archivo permite al evaluador restaurar la base de datos fácilmente en su entorno.

---

## 🔄 Restaurar base de datos

Una vez el contenedor esté en ejecución:

```bash
docker exec -i mysql_db mysql -u root -p colegio_bd < database/backup.sql
```

Ingresar la contraseña cuando sea solicitada.

---

## 📌 Consideraciones importantes

* La base de datos se ejecuta en Docker.
* No se utilizan rutas locales quemadas.
* La configuración se maneja mediante variables de entorno.
* La aplicación levanta correctamente y expone la API REST.
* Se incluyen datos de prueba para validación.

---

## 📂 Estructura del proyecto

```
/src
/database
  └── backup.sql
/docker-compose.yml
/Dockerfile
```

---

## ✅ Estado del proyecto

✔ API funcional
✔ CRUD completo
✔ Validaciones implementadas
✔ Manejo de errores global
✔ Docker funcionando
✔ Base de datos dockerizada
✔ Datos de prueba incluidos

---

