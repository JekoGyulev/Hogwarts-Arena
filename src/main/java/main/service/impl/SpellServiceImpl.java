package main.service.impl;

import jakarta.annotation.PostConstruct;
import main.model.Spell;
import main.model.SpellAlignment;
import main.model.SpellCategory;
import main.property.SpellsProperties;
import main.repository.SpellRepository;
import main.service.SpellService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class SpellServiceImpl implements SpellService {

    private final SpellsProperties spellsProperties;
    private final SpellRepository spellRepository;

    @Autowired
    public SpellServiceImpl(SpellsProperties spellsProperties, SpellRepository spellRepository) {
        this.spellsProperties = spellsProperties;
        this.spellRepository = spellRepository;
    }

//    @PostConstruct
//    public void init() {
//        if (spellRepository.count() == 0) {
//            loadSpells();
//        }
//    }


    @Override
    public List<SpellsProperties.Spell> getAllSpells() {
        return spellsProperties.getSpells();
    }

    @Override
    public Spell getRandomSpell() {

        List<SpellsProperties.Spell> allSpells = getAllSpells().stream()
                .filter(spell -> spell.getMinLearned() == 0)
                .toList();

        int randomIndex = ThreadLocalRandom.current().nextInt(1, allSpells.size());


        SpellsProperties.Spell yamlSpell = allSpells.get(randomIndex);

        Spell spell = new Spell(
                                yamlSpell.getCode(),
                                yamlSpell.getName(), yamlSpell.getDescription(),
                                SpellCategory.valueOf(yamlSpell.getCategory()),
                                SpellAlignment.valueOf(yamlSpell.getAlignment()),
                                yamlSpell.getImage(),
                                yamlSpell.getPower(),
                                LocalDateTime.now()
        );


        return spell;
    }

    @Override
    public void loadSpells() {
            for (SpellsProperties.Spell yamlSpell : this.spellsProperties.getSpells()) {

                Spell spell = Spell
                        .builder()
                        .code(yamlSpell.getCode())
                        .name(yamlSpell.getName())
                        .description(yamlSpell.getDescription())
                        .category(SpellCategory.valueOf(yamlSpell.getCategory()))
                        .alignment(SpellAlignment.valueOf(yamlSpell.getAlignment()))
                        .image(yamlSpell.getImage())
                        .power(yamlSpell.getPower())
                        .createdOn(LocalDateTime.now())
                        .build();

                // Need to set wizard...

                this.spellRepository.save(spell);

            }
    }

    @Override
    public void saveSpell(Spell spell) {
        this.spellRepository.save(spell);
    }

    @Override
    public List<Spell> getLearnedSpellsByWizardId(UUID wizardId) {
        return this.spellRepository.findAllByWizardIdOrderByPowerDesc(wizardId);
    }

    @Override
    public SpellsProperties.Spell getSpellByCode(String spellCode) {
        return this.spellsProperties.getSpells().stream()
                .filter(spell -> spell.getCode().equals(spellCode))
                .findFirst().get();
    }

}
