package com.arcode.arcode.security;

import org.springframework.web.servlet.HandlerInterceptor;

import com.arcode.arcode.repository.ClientesRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

// Se ejecuta antes de cada peticion protegida y exige una sesion iniciada
public class AuthInterceptor implements HandlerInterceptor {
    public static final String USUARIO_SESION = "usuarioId";

    private final ClientesRepository clientesRepository;

    public AuthInterceptor(ClientesRepository clientesRepository) {
        this.clientesRepository = clientesRepository;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // La peticion previa de CORS (preflight) no lleva cookies; la resuelve la configuracion CORS
        if ("OPTIONS".equalsIgnoreCase(request.getMethod()) && request.getHeader("Access-Control-Request-Method") != null) {
            return true;
        }

        HttpSession sesion = request.getSession(false);

        if (sesion != null && sesion.getAttribute(USUARIO_SESION) instanceof Long id) {
            // Si el usuario fue suspendido o eliminado, la sesion deja de servir
            boolean activo = clientesRepository.findById(id)
                    .map(cliente -> "ACTIVO".equals(cliente.getEstado()))
                    .orElse(false);

            if (activo) {
                // Evita ver paginas protegidas con el boton "atras" despues de salir
                response.setHeader("Cache-Control", "no-store");
                return true;
            }

            sesion.invalidate();
        }

        // El backend es solo una API: cualquier peticion sin sesion recibe 401.
        // Redirigir a /clientes/login causaba un bucle infinito, porque esa ruta tampoco existe aqui.
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

        return false;
    }
}
