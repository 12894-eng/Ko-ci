package org.codesnippet.kosci.controllers;

import org.codesnippet.kosci.models.entities.DiceRollDto;
import org.codesnippet.kosci.services.DiceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dice")
public class DiceController {

    private final DiceService service;

    public DiceController(DiceService service) {
        this.service = service;
    }

    @PostMapping("/roll")
    public ResponseEntity<DiceRollDto> roll(
            @RequestParam String diceType,
            @RequestParam int diceCount) {
        return ResponseEntity.ok(service.roll(diceType, diceCount));
    }

    @GetMapping
    public ResponseEntity<List<DiceRollDto>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DiceRollDto> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}