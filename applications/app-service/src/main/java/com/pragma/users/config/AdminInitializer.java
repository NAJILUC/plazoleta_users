package com.pragma.users.config;

import com.pragma.users.model.user.AdminData;
import com.pragma.users.usecase.admininitialization.AdminInitializationUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AdminInitializer implements ApplicationRunner {

    private final AdminInitializationUseCase adminInitializationUseCase;
    private final AdminProperties adminProperties;

    @Override
    public void run(ApplicationArguments args) throws Exception {

        AdminData adminData = new AdminData(
                adminProperties.getFirstName(),
                adminProperties.getLastName(),
                adminProperties.getDocumentNumber(),
                adminProperties.getCellphone(),
                adminProperties.getBirthDate(),
                adminProperties.getEmail(),
                adminProperties.getPassword()
        );

        adminInitializationUseCase.initializeAdmin(adminData);

    }
}
