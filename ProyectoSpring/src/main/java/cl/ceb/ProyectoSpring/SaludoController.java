package cl.ceb.ProyectoSpring;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SaludoController {
    @GetMapping("/saludo")
    public String obtenerSaludo() {
        return "Hola mundo desde Spring Boot jiji";
    }

    @GetMapping("/saludo/personalizado")
    public String obtenerSaludoPersonalizado(@RequestParam(value = "nombre", defaultValue = "Matias") String nombre) {
        return "Hola " + nombre;
    }
}