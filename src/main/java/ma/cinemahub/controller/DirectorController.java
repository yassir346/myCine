package ma.cinemahub.controller;

import ma.cinemahub.model.Director;
import ma.cinemahub.service.IDirectorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/directors")
public class DirectorController {

    private IDirectorService directorService;

    public DirectorController(IDirectorService directorService) {
        this.directorService = directorService;
    }

    @PostMapping

    public ResponseEntity<Director> create(@RequestBody Director doctor) {
        return ResponseEntity.status(HttpStatus.CREATED).body(directorService.create(doctor));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Director> get(@PathVariable Long id) {
        return ResponseEntity.ok(directorService.findById(id));
    }

    @GetMapping("/")
    public ResponseEntity<List<Director>> list() {
        return ResponseEntity.ok(directorService.findAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        directorService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Director> update(@PathVariable Long id, @RequestBody Director doctorDetails) {
        Director updatedDirector = directorService.update(id, doctorDetails);
        return ResponseEntity.ok(updatedDirector);
    }
}