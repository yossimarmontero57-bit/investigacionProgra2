package ucr.ac.cr.creativeSpace.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ucr.ac.cr.creativeSpace.model.CreativeSpace;
import ucr.ac.cr.creativeSpace.model.DTO.CreativeSpaceDTO;
import ucr.ac.cr.creativeSpace.service.CreativeSpaceService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/space")
public class SpaceController {

    @Autowired
    private CreativeSpaceService service;

    @GetMapping
    public ResponseEntity<List<CreativeSpaceDTO>> all() {
        return ResponseEntity.ok(service.all());
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@Validated @RequestBody CreativeSpace space, BindingResult result) {
        if (result.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            for (FieldError e : result.getFieldErrors()) {
                errors.put(e.getField(), e.getDefaultMessage());
            }
            return ResponseEntity.badRequest().body(errors);
        }
        CreativeSpaceDTO dto = service.save(space);
        if (dto == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Ya existe");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> byId(@PathVariable Integer id) {
        CreativeSpaceDTO dto = service.find(id);
        if (dto == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe");
        }
        return ResponseEntity.ok(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> upd(@Validated @RequestBody CreativeSpace space, BindingResult result, @PathVariable Integer id) {
        if (result.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            for (FieldError e : result.getFieldErrors()) {
                errors.put(e.getField(), e.getDefaultMessage());
            }
            return ResponseEntity.badRequest().body(errors);
        }
        CreativeSpaceDTO dto = service.find(id);
        if (dto == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe");
        }
        space.setId(id);
        return ResponseEntity.ok(service.update(space));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> del(@PathVariable Integer id) {
        CreativeSpaceDTO dto = service.find(id);
        if (dto == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe");
        }
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/ub/{ub}")
    public ResponseEntity<?> byUb(@PathVariable String ub) {
        CreativeSpaceDTO dto = service.findUb(ub);
        if (dto == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe");
        }
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<?> byType(@PathVariable String type) {
        CreativeSpaceDTO dto = service.findType(type);
        if (dto == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe");
        }
        return ResponseEntity.ok(dto);
    }
}

