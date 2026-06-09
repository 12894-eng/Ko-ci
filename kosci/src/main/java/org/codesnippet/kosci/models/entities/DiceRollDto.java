package org.codesnippet.kosci.models.entities;

import java.util.List;

public class DiceRollDto {

    private Integer id;
    private String diceType;
    private int diceCount;
    private int total;
    private List<Integer> results;

    public DiceRollDto() {}

    public DiceRollDto(Integer id, String diceType, int diceCount,
                       int total, List<Integer> results) {
        this.id        = id;
        this.diceType  = diceType;
        this.diceCount = diceCount;
        this.total     = total;
        this.results   = results;
    }

    public static DiceRollDto fromEntity(DiceRoll roll) {
        return new DiceRollDto(
                roll.getId(),
                roll.getDiceType(),
                roll.getDiceCount(),
                roll.getTotal(),
                roll.getResults()
        );
    }

    public Integer getId()            { return id; }
    public String getDiceType()       { return diceType; }
    public int getDiceCount()         { return diceCount; }
    public int getTotal()             { return total; }
    public List<Integer> getResults() { return results; }
}