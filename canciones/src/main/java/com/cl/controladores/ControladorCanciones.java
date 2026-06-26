package com.cl.controladores;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult; 
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import com.cl.modelos.Cancion;
import com.cl.servicios.ServicioCanciones;
import jakarta.validation.Valid; 
import org.springframework.web.bind.annotation.PutMapping;

@Controller
public class ControladorCanciones {

    @Autowired
    private ServicioCanciones servicio;

    @GetMapping("/canciones")
    public String desplegarCanciones(Model modelo) {
        List<Cancion> canciones = servicio.obtenerTodasLasCanciones();
        modelo.addAttribute("listaCanciones", canciones);
        return "canciones";
    }

    @GetMapping("/canciones/detalle/{idCancion}")
    public String desplegarDetalleCancion(@PathVariable("idCancion") Long idCancion, Model modelo) {
        Cancion cancion = servicio.obtenerCancionPorId(idCancion);
        modelo.addAttribute("cancion", cancion);
        return "detalleCancion";
    }

    // Muestra el formulario  Cancion vacío
    @GetMapping(value = {"/canciones/formulario/agregar", "/canciones/formulario/agregar/{idCancion}"})
    public String formularioAgregarCancion(@PathVariable(value = "idCancion", required = false) Long idCancion, @ModelAttribute("cancion") Cancion cancion) {
        return "agregarCancion";
    }

    // Procesa el formulario con validaciones
    @PostMapping("/canciones/procesa/agregar")
    public String procesarAgregarCancion(@Valid @ModelAttribute("cancion") Cancion cancion, BindingResult result) {
        if (result.hasErrors()) {
            return "agregarCancion"; 
        }
        servicio.agregarCancion(cancion);
        return "redirect:/canciones"; 
    }
    
    // Muestra el formulario de edición
    @GetMapping("/canciones/formulario/editar/{idCancion}")
    public String formularioEditarCancion(@PathVariable("idCancion") Long idCancion, Model modelo) {
        Cancion cancionActual = servicio.obtenerCancionPorId(idCancion);
        modelo.addAttribute("cancion", cancionActual); 
        return "editarCancion";
    }

    // Procesa la actualización
    @PutMapping("/canciones/procesa/editar/{idCancion}")
    public String procesarEditarCancion(
            @Valid @ModelAttribute("cancion") Cancion cancion, 
            BindingResult result, 
            @PathVariable("idCancion") Long idCancion) {
            
        if (result.hasErrors()) {
            return "editarCancion";
        }
        
        // Mantine ID original
        cancion.setId(idCancion); 
        servicio.actualizaCancion(cancion);
        
        return "redirect:/canciones";
    }
}