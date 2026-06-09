package org.codesnippet.kosci.models.entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class DiceRoll {

    @Id
    @GeneratedValue
    private Integer id;

    private String diceType;
    private int diceCount;
    private int total;

    @ElementCollection
    @OrderColumn
    private List<Integer> results;

    public DiceRoll() {}

    public DiceRoll(String diceType, int diceCount, int total, List<Integer> results) {
        this.diceType  = diceType;
        this.diceCount = diceCount;
        this.total     = total;
        this.results   = results;
    }

    public static DiceRoll fromDto(DiceRollDto dto) {
        return new DiceRoll(
                dto.getDiceType(),
                dto.getDiceCount(),
                dto.getTotal(),
                dto.getResults()
        );
    }

    public Integer getId()              { return id; }
    public String getDiceType()         { return diceType; }
    public int getDiceCount()           { return diceCount; }
    public int getTotal()               { return total; }
    public List<Integer> getResults()   { return results; }
}