package org.codesnippet.kosci.repositories;

import org.codesnippet.kosci.models.entities.DiceRoll;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DiceRollRepository extends JpaRepository<DiceRoll, Integer> {
}