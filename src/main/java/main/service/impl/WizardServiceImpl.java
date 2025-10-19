package main.service.impl;

import jakarta.servlet.http.HttpSession;
import main.exception.InsufficientLearnedSpells;
import main.exception.LearningSameSpellTwice;
import main.exception.LoginException;
import main.exception.WizardNotFoundException;
import main.model.*;
import main.property.SpellsProperties;
import main.repository.WizardRepository;
import main.service.SpellService;
import main.service.WizardService;
import main.web.dto.EditProfileRequest;
import main.web.dto.LoginRequest;
import main.web.dto.RegisterRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class WizardServiceImpl implements WizardService {

    private final WizardRepository wizardRepository;
    private final PasswordEncoder passwordEncoder;
    private final SpellService spellService;


    @Autowired
    public WizardServiceImpl(WizardRepository wizardRepository, PasswordEncoder passwordEncoder, SpellService spellService) {
        this.wizardRepository = wizardRepository;
        this.passwordEncoder = passwordEncoder;
        this.spellService = spellService;
    }

    @Override
    @Transactional
    public void registerWizard(RegisterRequest registerRequest) {


        Spell spell = this.spellService.getRandomSpell();

        Wizard wizard = Wizard.builder()
                .username(registerRequest.getUsername())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .avatarUrl(registerRequest.getAvatarUrl())
                .house(registerRequest.getHouse())
                .alignment(registerRequest.getAlignment())
                .createdOn(LocalDateTime.now())
                .updatedOn(LocalDateTime.now())
                .spells(List.of(spell))
                .build();


        this.wizardRepository.save(wizard);

        spell.setWizard(wizard);

        this.spellService.saveSpell(spell);

    }

    @Override
    public Wizard loginWizard(LoginRequest loginRequest) {

        Optional<Wizard> optionalWizard = this.wizardRepository.findByUsername(loginRequest.getUsername());

        if (optionalWizard.isEmpty()) {
            throw new LoginException("Username or password incorrect");
        }

        Wizard wizard = optionalWizard.get();

        if (!passwordEncoder.matches(loginRequest.getPassword(), wizard.getPassword())) {
            throw new LoginException("Username or password incorrect");
        }

        return wizard;
    }

    @Override
    public Wizard getWizardById(UUID userId) {
        return this.wizardRepository.findById(userId).orElseThrow(() -> new WizardNotFoundException("Wizard not found"));
    }

    @Override
    @Transactional
    public void editProfile(EditProfileRequest editProfileRequest, Wizard wizard) {
        wizard.setUsername(editProfileRequest.getUsername());
        wizard.setAvatarUrl(editProfileRequest.getAvatarUrl());
        wizard.setUpdatedOn(LocalDateTime.now());

        this.wizardRepository.save(wizard);
    }

    @Override
    public Wizard getCurrentWizard(HttpSession session) {
        UUID wizardId = (UUID) session.getAttribute("user_id");
        Wizard wizard = getWizardById(wizardId);

        return wizard;
    }

    @Override
    public void changeAlignment(Wizard wizard) {
        wizard.setAlignment(WizardAlignment.DARK);
        wizard.setUpdatedOn(LocalDateTime.now());

        this.wizardRepository.save(wizard);
    }

    @Override
    @Transactional
    public void learnSpell(Wizard wizard, String spellCode) {

        SpellsProperties.Spell yamlSpellByCode = this.spellService.getSpellByCode(spellCode);

        boolean hasAlreadyLearnedSpell = this.spellService.getLearnedSpellsByWizardId(wizard.getId())
                .stream()
                .anyMatch(spell -> spell.getCode().equals(spellCode));

        if (hasAlreadyLearnedSpell) {
            throw new LearningSameSpellTwice("Cannot learn same spell twice");
        }

        if (wizard.getSpells().size() < yamlSpellByCode.getMinLearned()) {
            throw new InsufficientLearnedSpells("Insufficient learned spells to unlock this spell");
        }

        Spell spell = Spell.builder()
                .code(yamlSpellByCode.getCode())
                .name(yamlSpellByCode.getName())
                .description(yamlSpellByCode.getDescription())
                .category(SpellCategory.valueOf(yamlSpellByCode.getCategory()))
                .alignment(SpellAlignment.valueOf(yamlSpellByCode.getAlignment()))
                .image(yamlSpellByCode.getImage())
                .power(yamlSpellByCode.getPower())
                .createdOn(LocalDateTime.now())
                .wizard(wizard)
                .build();


        this.spellService.saveSpell(spell);

        if (spell.getAlignment() == SpellAlignment.DARK && wizard.getAlignment() == WizardAlignment.LIGHT) {
            wizard.setAlignment(WizardAlignment.DARK);
        }

        this.wizardRepository.save(wizard);
    }

    @Override
    public List<Wizard> getWizardsInHouseGryffindor() {
        return this.wizardRepository.findAllByHouse(House.GRYFFINDOR);
    }

    @Override
    public List<Wizard> getWizardsInHouseSlytherin() {
        return this.wizardRepository.findAllByHouse(House.SLYTHERIN);
    }

    @Override
    public List<Wizard> getWizardsInHouseRavenclaw() {
        return this.wizardRepository.findAllByHouse(House.RAVENCLAW);
    }

    @Override
    public List<Wizard> getWizardsInHouseHufflepuff() {
        return this.wizardRepository.findAllByHouse(House.HUFFLEPUFF);
    }

}
