package main.service;

import main.model.Spell;
import main.property.SpellsProperties;

import java.util.List;
import java.util.UUID;

public interface SpellService {

    List<SpellsProperties.Spell> getAllSpells();

    Spell getRandomSpell();

    void loadSpells();

    void saveSpell(Spell spell);

    List<Spell> getLearnedSpellsByWizardId(UUID wizardId);

    SpellsProperties.Spell getSpellByCode(String spellCode);
}
