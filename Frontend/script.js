const API = "http://localhost:8080";

let usuario = JSON.parse(localStorage.getItem("usuario")) || null;
let servicios = [];

// Icono según el servicio
const ICONOS = {
    "pestañas": "👁️", "cejas": "✨", "uñas": "💅",
    "depilación": "🌸", "cabello": "💇‍♀️", "maquillaje": "💄"
};
const icono = (n) => ICONOS[n.toLowerCase()] || "🌷";

// Evita que el texto se interprete como HTML
function esc(t) {
    const d = document.createElement("div");
    d.textContent = t ?? "";
    return d.innerHTML;
}

function aviso(texto, ok = true) {
    const t = document.getElementById("toast");
    t.textContent = texto;
    t.className = "toast visible " + (ok ? "ok" : "error");
    setTimeout(() => t.classList.remove("visible"), 3000);
}

// ---------- Modal ----------
function abrirModal() { document.getElementById("modal").classList.add("abierto"); }
function cerrarModal() { document.getElementById("modal").classList.remove("abierto"); }

function cambiarTab(tab) {
    const login = tab === "login";
    document.getElementById("formLogin").classList.toggle("oculto", !login);
    document.getElementById("formRegistro").classList.toggle("oculto", login);
    document.getElementById("tabLogin").classList.toggle("activa", login);
    document.getElementById("tabRegistro").classList.toggle("activa", !login);
}

// ---------- Usuario ----------
function pintarUsuario() {
    const zona = document.getElementById("zonaUsuario");
    if (usuario) {
        zona.innerHTML = `<div class="usuario">Hola, ${esc(usuario.nombre)}
      <button class="btn btn-borde btn-chico" onclick="salir()">Salir</button></div>`;
    } else {
        zona.innerHTML = `<button class="btn btn-borde" onclick="abrirModal()">Ingresar</button>`;
    }
}

function salir() {
    usuario = null;
    localStorage.removeItem("usuario");
    pintarUsuario();
    cargarMisCitas();
    aviso("Sesión cerrada");
}

async function registrar() {
    const datos = {
        nombre: document.getElementById("regNombre").value,
        email: document.getElementById("regEmail").value,
        password: document.getElementById("regPassword").value
    };
    try {
        const r = await fetch(API + "/auth/registro", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(datos)
        });
        if (r.ok) {
            aviso("Cuenta creada, ya puedes ingresar");
            cambiarTab("login");
        } else {
            aviso("Datos inválidos o email repetido", false);
        }
    } catch (e) { aviso("No se pudo conectar con el servidor", false); }
}

async function login() {
    const datos = {
        email: document.getElementById("logEmail").value,
        password: document.getElementById("logPassword").value
    };
    try {
        const r = await fetch(API + "/auth/login", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(datos)
        });
        if (r.ok) {
            usuario = await r.json();
            localStorage.setItem("usuario", JSON.stringify(usuario));
            cerrarModal();
            pintarUsuario();
            cargarMisCitas();
            aviso("Bienvenida, " + usuario.nombre);
        } else {
            aviso("Credenciales incorrectas", false);
        }
    } catch (e) { aviso("No se pudo conectar con el servidor", false); }
}

// ---------- Servicios ----------
async function cargarServicios() {
    try {
        const r = await fetch(API + "/api/servicios");
        servicios = await r.json();

        document.getElementById("listaServicios").innerHTML = servicios.map(s => `
      <div class="tarjeta">
        <div class="icono">${icono(s.nombre)}</div>
        <h3>${esc(s.nombre)}</h3>
        <p>${esc(s.descripcion)}</p>
        <span class="precio">$${Number(s.precio).toLocaleString("es-CO")}</span>
      </div>`).join("");

        document.getElementById("citaServicio").innerHTML =
            servicios.map(s => `<option value="${esc(s.nombre)}">${esc(s.nombre)}</option>`).join("");
    } catch (e) {
        document.getElementById("listaServicios").innerHTML =
            "<p>No se pudo cargar los servicios. ¿Está corriendo el backend?</p>";
    }
}

// ---------- Citas ----------
async function agendarCita() {
    if (!usuario) { abrirModal(); aviso("Inicia sesión para agendar", false); return; }

    const hora = document.getElementById("citaHora").value;
    const cita = {
        cliente: usuario.nombre,
        servicio: document.getElementById("citaServicio").value,
        fecha: document.getElementById("citaFecha").value,
        hora: hora.length === 5 ? hora + ":00" : hora,
        estado: "Pendiente"
    };

    try {
        const r = await fetch(API + "/api/citas", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(cita)
        });
        if (r.ok) {
            aviso("Cita reservada");
            cargarMisCitas();
        } else {
            aviso("Datos de la cita inválidos (revisa fecha y hora)", false);
        }
    } catch (e) { aviso("No se pudo conectar con el servidor", false); }
}

async function cargarMisCitas() {
    const lista = document.getElementById("listaCitas");
    const sub = document.getElementById("subCitas");

    if (!usuario) {
        sub.textContent = "Inicia sesión para ver tus citas";
        lista.innerHTML = "";
        return;
    }

    try {
        const r = await fetch(API + "/api/citas");
        const todas = await r.json();
        const mias = todas.filter(c => c.cliente.toLowerCase() === usuario.nombre.toLowerCase());

        sub.textContent = mias.length ? "Tus reservas" : "Aún no tienes citas";
        lista.innerHTML = mias.map(c => `
      <div class="tarjeta">
        <div class="cita-linea">
          <h3>${esc(c.servicio)}</h3>
          <span class="badge ${esc(c.estado)}">${esc(c.estado)}</span>
        </div>
        <p>📅 ${esc(c.fecha)} · 🕒 ${esc(String(c.hora).slice(0, 5))}</p>
        <button class="btn btn-borde btn-chico" onclick="eliminarCita(${c.id})">Cancelar cita</button>
      </div>`).join("");
    } catch (e) { sub.textContent = "No se pudieron cargar las citas"; }
}

async function eliminarCita(id) {
    try {
        const r = await fetch(API + "/api/citas/" + id, { method: "DELETE" });
        aviso(r.ok ? "Cita cancelada" : "No se pudo cancelar", r.ok);
        cargarMisCitas();
    } catch (e) { aviso("No se pudo conectar con el servidor", false); }
}

// ---------- Inicio ----------
document.getElementById("citaFecha").min = new Date().toISOString().split("T")[0];
pintarUsuario();
cargarServicios();
cargarMisCitas();