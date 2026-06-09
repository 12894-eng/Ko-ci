package org.codesnippet.kosci.services;

import org.codesnippet.kosci.models.entities.DiceRoll;
import org.codesnippet.kosci.models.entities.DiceRollDto;
import org.codesnippet.kosci.repositories.DiceRollRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class DiceService {

    private final DiceRollRepository repository;

    private static final Map<String, Integer> DICE_TYPES = Map.of(
            "D4",  4,
            "D6",  6,
            "D8",  8,
            "D10", 10,
            "D12", 12,
            "D20", 20
    );

    public DiceService(DiceRollRepository repository) {
        this.repository = repository;
    }

    public DiceRollDto roll(String diceType, int diceCount) {
        if (!DICE_TYPES.containsKey(diceType.toUpperCase())) {
            throw new IllegalArgumentException(
                    "Nieznany typ kości: " + diceType + ". Dozwolone: D4, D6, D8, D10, D12, D20"
            );
        }
        if (diceCount < 1 || diceCount > 5) {
            throw new IllegalArgumentException(
                    "Ilość kości musi być od 1 do 5, podano: " + diceCount
            );
        }

        int sides = DICE_TYPES.get(diceType.toUpperCase()); // ← obsługuje też "d20"
        Random random = new Random();

        List<Integer> results = new ArrayList<>();
        for (int i = 0; i < diceCount; i++) {
            results.add(random.nextInt(sides) + 1);
        }

        int total = results.stream().mapToInt(Integer::intValue).sum();

        DiceRoll roll = new DiceRoll(diceType.toUpperCase(), diceCount, total, results);
        return DiceRollDto.fromEntity(repository.save(roll));
    }

    public List<DiceRollDto> findAll() {
        return repository.findAll()
                .stream()
                .map(DiceRollDto::fromEntity)
                .collect(Collectors.toList());
    }

    public DiceRollDto findById(Integer id) {
        return DiceRollDto.fromEntity(
                repository.findById(id).orElseThrow(NoSuchElementException::new)
        );
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}