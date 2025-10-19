package main.web;


import jakarta.servlet.http.HttpSession;
import main.model.Wizard;
import main.property.SpellsProperties;
import main.service.SpellService;
import main.service.WizardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/spells")
public class SpellController {

    private final SpellService spellService;
    private final WizardService wizardService;

    @Autowired
    public SpellController(SpellService spellService, WizardService wizardService) {
        this.spellService = spellService;
        this.wizardService = wizardService;
    }

    @PostMapping
    public ModelAndView learnSpell(@RequestParam(name = "spell-code") String spellCode,
                                   HttpSession session) {
        Wizard wizard = this.wizardService.getCurrentWizard(session);
        this.wizardService.learnSpell(wizard, spellCode);
        return new ModelAndView("redirect:/home");
    }



}
