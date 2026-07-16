package modelo.dao;

import java.util.ArrayList;
import java.util.List;

import modelo.entities.Persona;

public class PersonaDAO {

    private static List<Persona> personas = new ArrayList<>();

    public void create(Persona p) {

        if (p != null) {
            personas.add(p);
        }
    }

    public void update(Persona p) {

        if (p == null || p.getId() == null) {
            return;
        }

        Persona personaEncontrada = null;

        // Búsqueda de la persona por ID
        for (Persona persona : this.getAll()) {

            if (persona.getId() != null
                    && persona.getId().equals(p.getId())) {

                personaEncontrada = persona;
                break;
            }
        }

        if (personaEncontrada != null) {
            personaEncontrada.setNombre(p.getNombre());
            personaEncontrada.setCedula(p.getCedula());
            personaEncontrada.setEdad(p.getEdad());
        }
    }

    public void delete(int id) {

        Persona personaEncontrada = null;

        // Búsqueda de la persona por ID
        for (Persona persona : this.getAll()) {

            if (persona.getId() != null
                    && persona.getId() == id) {

                personaEncontrada = persona;
                break;
            }
        }

        if (personaEncontrada != null) {
            personas.remove(personaEncontrada);
        }
    }

    public Persona getByCedula(String c) {

        Persona personaEncontrada = null;

        for (Persona persona : this.getAll()) {

            if (persona.getCedula() != null
                    && persona.getCedula().equals(c)) {

                personaEncontrada = persona;
                break;
            }
        }

        return personaEncontrada;
    }
    
    public List<Persona> getAll() {

        if (personas.isEmpty()) {

            personas.add(new Persona(
                    1,
                    "Andrés López",
                    "1003781018",
                    25
            ));

            personas.add(new Persona(
                    2,
                    "Luis Hernández",
                    "1721819678",
                    30
            ));
        }

        return personas;
    }
}