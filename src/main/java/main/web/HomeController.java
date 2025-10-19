package main.web;


import jakarta.servlet.http.HttpSession;
import main.model.Spell;
import main.model.Wizard;
import main.property.SpellsProperties;
import main.service.SpellService;
import main.service.WizardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/home")
public class HomeController {

    private final WizardService wizardService;
    private final SpellService spellService;

    @Autowired
    public HomeController(WizardService wizardService, SpellService spellService) {
        this.wizardService = wizardService;
        this.spellService = spellService;
    }


    @GetMapping
    public ModelAndView getHomePage(HttpSession session) {

        UUID wizardId = (UUID) session.getAttribute("user_id");
        Wizard wizard = this.wizardService.getWizardById(wizardId);

        List<Spell> learnedSpells = this.spellService.getLearnedSpellsByWizardId(wizardId);

        List<SpellsProperties.Spell> availableSpells = this.spellService.getAllSpells().stream()
                .filter(yamlSpell -> learnedSpells.size() >= yamlSpell.getMinLearned())
                .filter(yamlSpell -> learnedSpells.stream().noneMatch(learnedSpell ->
                        learnedSpell.getCode().equals(yamlSpell.getCode())))
                .toList();

        List<SpellsProperties.Spell> lockedSpells = this.spellService.getAllSpells().stream()
                .filter(yamlSpell -> learnedSpells.size() < yamlSpell.getMinLearned())
                .filter(yamlSpell -> learnedSpells.stream().noneMatch(learnedSpell ->
                        learnedSpell.getCode().equals(yamlSpell.getCode())))
                .toList();

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("home");
        modelAndView.addObject("wizard", wizard);
        modelAndView.addObject("learnedSpells", learnedSpells);
        modelAndView.addObject("availableSpells", availableSpells);
        modelAndView.addObject("lockedSpells", lockedSpells);

        return modelAndView;
    }
}
