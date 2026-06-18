package ucr.ac.cr.creativeSpace.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ucr.ac.cr.creativeSpace.model.CreativeSpace;
import ucr.ac.cr.creativeSpace.model.DTO.CreativeSpaceDTO;
import ucr.ac.cr.creativeSpace.repository.CreativeSpacesRepository;

import java.util.ArrayList;
import java.util.List;
@Service
public class CreativeSpaceService {
    @Autowired
    private CreativeSpacesRepository repo;

    public CreativeSpace create(CreativeSpace s) {
        return repo.save(s);
    }

    public CreativeSpace get(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public List<CreativeSpaceDTO> all() {
        return toListDTO(repo.findAll());
    }

    public CreativeSpaceDTO find(Integer id) {
        return repo.findById(id).map(this::toDTO).orElse(null);
    }

    public CreativeSpaceDTO save(CreativeSpace s) {
        if (s.getId() != null && repo.findById(s.getId()).isPresent()) return null;
        return toDTO(repo.save(s));
    }

    public CreativeSpaceDTO update(CreativeSpace s) {
        if (repo.findById(s.getId()).isPresent()) {
            return toDTO(repo.save(s));
        }
        return null;
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }

    public CreativeSpaceDTO findType(String type) {
        return toDTO(repo.findType(type));
    }

    public CreativeSpaceDTO findUb(String ub) {
        return toDTO(repo.findUb(ub));
    }

    public CreativeSpaceDTO toDTO(CreativeSpace s) {
        if (s == null) return null;
        CreativeSpaceDTO dto = new CreativeSpaceDTO();
        dto.setId(s.getId());
        dto.setName(s.getName());
        dto.setType(s.getType());
        dto.setPrice(s.getPrice());
        return dto;
    }

    public List<CreativeSpaceDTO> toListDTO(List<CreativeSpace> list) {
        List<CreativeSpaceDTO> dtoList = new ArrayList<>();
        for (CreativeSpace s : list) {
            dtoList.add(toDTO(s));
        }
        return dtoList;
    }
}
