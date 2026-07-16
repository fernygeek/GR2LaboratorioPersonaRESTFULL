package recursos;

import java.util.List;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import modelo.entities.Persona;
import modelo.servicios.PersonaService;

@Path("/personas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RecursoPersona {

    private PersonaService personaService;

    public RecursoPersona() {
        personaService = new PersonaService();
    }
    
    @GET
    @Path("/{cedula}")
    public Persona buscar(@PathParam("cedula") String cedula) {
        return personaService.buscarPorCedula(cedula);
    }
    
    @POST
    public void add(Persona p) {
        personaService.agregarCiudadano(p);
    }
    
    @PUT
    public void update(Persona p) {
        personaService.actualizarRegistro(p);
    }
    
    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") int id) {
        personaService.darDeBaja(id);
    }
 
    @GET
    public List<Persona> todos() {
        return personaService.listar();
    }

}