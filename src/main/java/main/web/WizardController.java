package main.web;


import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import main.model.Wizard;
import main.service.WizardService;
import main.web.dto.EditProfileRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.UUID;

@Controller
@RequestMapping("/wizards")
public class WizardController {

    private final WizardService wizardService;

    @Autowired
    public WizardController(WizardService wizardService) {
        this.wizardService = wizardService;
    }

    @GetMapping("/profile")
    public ModelAndView getProfilePage(HttpSession session) {

        Wizard wizard = this.wizardService.getCurrentWizard(session);

        EditProfileRequest editProfileRequest = new EditProfileRequest(wizard.getUsername(), wizard.getAvatarUrl());

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("profile");
        modelAndView.addObject("editProfileRequest", editProfileRequest);
        modelAndView.addObject("wizard", wizard);

        return modelAndView;
    }

    @PutMapping("/profile")
    public ModelAndView updateProfile(@Valid EditProfileRequest editProfileRequest,
                                      BindingResult bindingResult,
                                      HttpSession session) {

        Wizard wizard = this.wizardService.getCurrentWizard(session);

        if (bindingResult.hasErrors()) {
            ModelAndView modelAndView = new ModelAndView();
            modelAndView.setViewName("profile");
            modelAndView.addObject("wizard", wizard);
            return modelAndView;
        }

        this.wizardService.editProfile(editProfileRequest, wizard);

        return new ModelAndView("redirect:/profile");
    }

    @PatchMapping("/profile/alignment")
    public String changeAlignment(HttpSession session) {
        Wizard wizard = this.wizardService.getCurrentWizard(session);
        this.wizardService.changeAlignment(wizard);
        return "redirect:/wizards/profile";
    }
}
