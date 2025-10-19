package main.service;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import main.model.Wizard;
import main.web.dto.EditProfileRequest;
import main.web.dto.LoginRequest;
import main.web.dto.RegisterRequest;

import java.util.List;
import java.util.UUID;

public interface WizardService {


    void registerWizard(RegisterRequest registerRequest);

    Wizard loginWizard(LoginRequest loginRequest);

    Wizard getWizardById(UUID userId);

    void editProfile(EditProfileRequest editProfileRequest, Wizard wizard);

    Wizard getCurrentWizard(HttpSession session);

    void changeAlignment(Wizard wizard);

    void learnSpell(Wizard wizard, String spellCode);

    List<Wizard> getWizardsInHouseGryffindor();

    List<Wizard> getWizardsInHouseSlytherin();

    List<Wizard> getWizardsInHouseRavenclaw();

    List<Wizard> getWizardsInHouseHufflepuff();
}
