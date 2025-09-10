import kotlinx.coroutines.delay

class AutenticacionService {
    suspend fun autenticarUsuario(usuario: String, contrasena: String): ResultadoLogin {
        // Simular demora de red
        delay(2000L)

        // Lógica de validación
        return if (usuario == "admin" && contrasena == "1234") {
            Exito(PerfilUsuario("admin", "admin@ejemplo.com"))
        } else {
            Error("Credenciales incorrectas")
        }
    }
}