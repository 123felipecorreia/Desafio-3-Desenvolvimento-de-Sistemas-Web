@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig { ... }

@PreAuthorize("hasRole('ADMIN')")
public class UsuarioController { ... }