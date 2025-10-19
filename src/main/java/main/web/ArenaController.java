package main.web;

import main.model.Wizard;
import main.service.WizardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
@RequestMapping("/arena")
public class ArenaController {

    private final WizardService wizardService;

    @Autowired
    public ArenaController(WizardService wizardService) {
        this.wizardService = wizardService;
    }


    @GetMapping
    public ModelAndView getArenaPage() {

        List<Wizard> wizardsGryffindor = this.wizardService.getWizardsInHouseGryffindor();
        List<Wizard> wizardsSlytherin = this.wizardService.getWizardsInHouseSlytherin();
        List<Wizard> wizardsRavenclaw = this.wizardService.getWizardsInHouseRavenclaw();
        List<Wizard> wizardsHufflepuff = this.wizardService.getWizardsInHouseHufflepuff();

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("arena");
        modelAndView.addObject("wizardsGryffindor", wizardsGryffindor);
        modelAndView.addObject("wizardsSlytherin", wizardsSlytherin);
        modelAndView.addObject("wizardsRavenclaw", wizardsRavenclaw);
        modelAndView.addObject("wizardsHufflepuff", wizardsHufflepuff);

        return modelAndView;
    }
}
