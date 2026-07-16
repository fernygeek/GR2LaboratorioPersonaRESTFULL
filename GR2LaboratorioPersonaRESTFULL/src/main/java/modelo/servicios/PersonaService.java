package modelo.servicios;

import java.util.List;

import modelo.dao.PersonaDAO;
import modelo.entities.Persona;

public class PersonaService {

    private PersonaDAO personaDAO;

    public PersonaService() {
        personaDAO = new PersonaDAO();
    }
    
    public Persona buscarPorCedula(String cedula) {

        if (cedula == null || cedula.isEmpty()) {
            return null;
        }

        return personaDAO.getByCedula(cedula);
    }
    
    public void agregarCiudadano(Persona p) {

        if (p != null) {
            personaDAO.create(p);
        }
    }
    
    public void actualizarRegistro(Persona p) {

        if (p != null && p.getId() != null) {
            personaDAO.update(p);
        }
    } 
    
    public void darDeBaja(int id) {

        if (id > 0) {
            personaDAO.delete(id);
        }
    }
    
    public boolean aplicaCredito(String cedula) {

        if (cedula == null || cedula.isEmpty()) {
            return false;
        }

        Persona persona = personaDAO.getByCedula(cedula);

        if (persona != null && persona.getEdad() >= 18) {
            return true;
        }

        return false;
    }

    public List<Persona> listar() {
        return personaDAO.getAll();
    }

}