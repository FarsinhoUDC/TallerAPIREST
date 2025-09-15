package co.unicauca.apiRest.services;

import co.unicauca.apiRest.entities.Persona;
import co.unicauca.apiRest.repositories.PersonaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class PersonaService implements BaseService<Persona>{

    private PersonaRepository personaRepository;

    public PersonaService(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    @Override
    @Transactional
    public List<Persona> findAll() throws Exception {
        try {
            return personaRepository.findAll();
        }catch (Exception e){
            throw new Exception("Error al obtener la lista de personas");
        }
    }

    @Override
    @Transactional
    public Persona findById(Long id) throws Exception {
        try {
            Optional<Persona> entityOptional =  personaRepository.findById(id);
            return entityOptional.get();
        }catch (Exception e){
            throw new Exception("Error al obtener la persona con el id "+id);
        }
    }

    @Override
    @Transactional
    public Persona save(Persona entity) throws Exception {
        try {
            entity = personaRepository.save(entity);
            return entity;
        }catch (Exception e){
            throw new Exception("Error al guardar el persona con el id "+entity.getId());
        }
    }

    @Override
    @Transactional
    public Persona update(Long id, Persona entity) throws Exception {
        try {
            Optional<Persona> entityOptional = personaRepository.findById(id);
            Persona persona = entityOptional.get();
            persona = personaRepository.save(entity);
            return persona;
        }catch (Exception e){
            throw new Exception("Error al guardar la persona con el id "+id);
        }
    }

    @Override
    @Transactional
    public boolean delete(Long id) throws Exception {
        try {
            if(personaRepository.existsById(id)){
                personaRepository.deleteById(id);
                return true;
            }
            else{
                throw new Exception("La persona no existe");
            }
        }catch (Exception e){
            throw new Exception("Error al eliminar la persona con el id "+id);
        }
    }
}
