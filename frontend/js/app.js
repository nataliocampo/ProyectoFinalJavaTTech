// URL base de la API
const API_URL = "http://localhost:8080/api/productos";
const API_CATEGORIAS = "http://localhost:8080/api/categorias";

// Cuando se carga la página, mostramos el listado y cargamos las categorías
document.addEventListener("DOMContentLoaded", () => {
    listarArticulos();
    cargarCategorias();
});

let categorias = [];

// === Cargar categorías desde la API ===
function cargarCategorias() {
    fetch(API_CATEGORIAS)
        .then(response => response.json())
        .then(data => {
            categorias = data;
            mostrarSubcategorias();
        })
        .catch(error => console.error("Error al cargar categorías:", error));
}

// Sugiere las categorías ya cargadas para el tipo de producto elegido; se puede escribir una nueva
function mostrarSubcategorias() {
    const clase = document.getElementById("clase").value;
    document.getElementById("lista-categorias").innerHTML = categorias
        .filter(categoria => categoria.clase === clase)
        .map(categoria => `<option value="${categoria.nombre}"></option>`)
        .join("");
}

function mostrarCamposClase() {
    const clase = document.getElementById("clase").value;
    document.getElementById("campos-indumentaria").classList.toggle("d-none", clase !== "indumentaria");
    document.getElementById("campos-temporada").classList.toggle("d-none", clase !== "temporada");
    mostrarSubcategorias();
}

function limpiarFormulario() {
    document.getElementById("form-articulo").reset();
    document.getElementById("idArticulo").value = "";
    document.getElementById("clase").disabled = false;
    mostrarCamposClase();
}

document.getElementById("clase").addEventListener("change", mostrarCamposClase);

// Manejador del formulario
document.getElementById("form-articulo").addEventListener("submit", guardarArticulo);

// Botón para cancelar edición
document.getElementById("cancelar").addEventListener("click", limpiarFormulario);

// === Listar todos los artículos ===
function listarArticulos() {
    // Llamada GET a la API para obtener todos los artículos
    fetch(API_URL)
        .then(response => response.json()) // Convertimos la respuesta a JSON
        .then(data => {
            const tbody = document.getElementById("tabla-articulos"); // Obtenemos el cuerpo de la tabla
            tbody.innerHTML = ""; // Limpiar tabla antes de insertar nuevos datos
            data.forEach(articulo => {
                const fila = document.createElement("tr"); // Creamos una fila de tabla
                // Insertamos columnas con los datos del artículo y botones de acción
                fila.innerHTML = `
                    <td>${articulo.codigo}</td>
                    <td>${articulo.clase === "indumentaria" ? "Indumentaria" : "Temporada"}</td>
                    <td>${articulo.categoria ? articulo.categoria.nombre : ""}</td>
                    <td>${articulo.modelo}</td>
                    <td>$ ${articulo.precio.toFixed(2)}</td>
                    <td>${articulo.clase === "indumentaria"
                        ? `Talle ${articulo.talle} · ${articulo.material}`
                        : articulo.tipoTemporada}</td>
                    <td>
                        <button class="btn btn-warning btn-sm" onclick="editarArticulo(${articulo.codigo})">Editar</button>
                        <button class="btn btn-danger btn-sm" onclick="eliminarArticulo(${articulo.codigo})">Eliminar</button>
                    </td>
                `;
                tbody.appendChild(fila); // Agregamos la fila al cuerpo de la tabla
            });
        })
        .catch(error => console.error("Error al listar artículos:", error)); // Manejo de errores
}

// === Guardar o actualizar un artículo ===
function guardarArticulo(event) {
    event.preventDefault(); // Evitamos el comportamiento por defecto del formulario

    // Obtenemos los valores de los campos del formulario
    const id = document.getElementById("idArticulo").value;
    const clase = document.getElementById("clase").value;
    const modelo = document.getElementById("modelo").value.trim();
    const nombreCategoria = document.getElementById("categoria").value.trim();
    const precio = parseFloat(document.getElementById("precio").value);

    // Validación de campos
    if (!modelo || !nombreCategoria || isNaN(precio) || precio <= 0) {
        alert("Por favor complete correctamente los campos.");
        return;
    }

    // Creamos un objeto artículo con los datos del formulario
    const articulo = { clase, modelo, precio, categoria: { nombre: nombreCategoria } };

    if (clase === "indumentaria") {
        articulo.talle = document.getElementById("talle").value.trim();
        articulo.material = document.getElementById("material").value.trim();
        if (!articulo.talle || !articulo.material) {
            alert("Complete el talle y el material.");
            return;
        }
    } else {
        articulo.tipoTemporada = document.getElementById("tipoTemporada").value.trim();
        if (!articulo.tipoTemporada) {
            alert("Complete la temporada.");
            return;
        }
    }
    // Determinamos si es una edición (PUT) o creación (POST)
    const url = id ? `${API_URL}/${id}` : API_URL;
    const metodo = id ? "PUT" : "POST";

    // Enviamos el artículo al backend usando fetch
    fetch(url, {
        method: metodo,
        headers: { "Content-Type": "application/json" }, // Indicamos que el cuerpo es JSON
        body: JSON.stringify(articulo) // Convertimos el objeto a JSON
    })
    .then(response => {
        if (!response.ok) throw new Error("Error al guardar"); // Verificamos respuesta exitosa
        return response.json();
    })
    .then(() => {
        // Limpiamos el formulario y recargamos la tabla y las categorías (por si se creó una nueva)
        limpiarFormulario();
        listarArticulos();
        cargarCategorias();
    })
    .catch(error => console.error("Error al guardar artículo:", error)); // Manejo de errores
}

// === Cargar artículo en el formulario para edición ===
function editarArticulo(id) {
    // Llamada GET para obtener los datos del artículo por su ID
    fetch(`${API_URL}/${id}`)
        .then(response => response.json()) // Convertimos la respuesta a JSON
        .then(articulo => {
            // Cargamos los datos del artículo en el formulario
            document.getElementById("idArticulo").value = articulo.codigo;
            document.getElementById("modelo").value = articulo.modelo;
            document.getElementById("precio").value = articulo.precio;

            document.getElementById("clase").value = articulo.clase;
            document.getElementById("clase").disabled = true;
            document.getElementById("talle").value = articulo.talle || "";
            document.getElementById("material").value = articulo.material || "";
            document.getElementById("tipoTemporada").value = articulo.tipoTemporada || "";
            mostrarCamposClase();
            document.getElementById("categoria").value = articulo.categoria ? articulo.categoria.nombre : "";
        })
        .catch(error => console.error("Error al obtener artículo:", error)); // Manejo de errores
}

// === Eliminar un artículo ===
function eliminarArticulo(id) {
    // Confirmación antes de eliminar
    if (confirm("¿Deseás eliminar este artículo?")) {
        // Llamada DELETE al backend
        fetch(`${API_URL}/${id}`, {
            method: "DELETE"
        })
        .then(response => {
            if (!response.ok) throw new Error("Error al eliminar"); // Verificamos que la respuesta sea exitosa
            listarArticulos(); // Actualizamos la lista de artículos
        })
        .catch(error => console.error("Error al eliminar artículo:", error)); // Manejo de errores
    }
}
