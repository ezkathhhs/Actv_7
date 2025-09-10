import kotlinx.coroutines.runBlocking

fun main() {
    val autenticacionService = AutenticacionService()

    // Prueba con credenciales correctas
    runBlocking {
        println("🔐 Estado: Autenticando...")

        val resultado = autenticacionService.autenticarUsuario("admin", "1234")

        when (resultado) {
            is Exito -> {
                resultado.perfil.let { perfil ->
                    println("✅ Login exitoso!")
                    println("   👤 Usuario: ${perfil.nombreUsuario}")
                    println("   📧 Email: ${perfil.email}")
                }
            }
            is Error -> {
                println("❌ Error: ${resultado.mensaje}")
            }
            Autenticando -> {
                println("⏳ Autenticando...")
            }
        }
    }

    println("\n" + "=".repeat(50) + "\n")

    // Prueba con credenciales incorrectas
    runBlocking {
        println("🔐 Estado: Autenticando...")

        val resultado = autenticacionService.autenticarUsuario("usuario", "0000")

        when (resultado) {
            is Exito -> {
                resultado.perfil.let { perfil ->
                    println("✅ Login exitoso!")
                    println("   👤 Usuario: ${perfil.nombreUsuario}")
                    println("   📧 Email: ${perfil.email}")
                }
            }
            is Error -> {
                println("❌ Error: ${resultado.mensaje}")
            }
            Autenticando -> {
                println("⏳ Autenticando...")
            }
        }
    }
}