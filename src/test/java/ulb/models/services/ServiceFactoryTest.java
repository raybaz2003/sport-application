package ulb.models.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ulb.models.exceptions.database.DatabaseAccessException;
import ulb.models.services.implementations.ServiceFactory;
import ulb.models.services.interfaces.IExerciseFormService;
import ulb.models.services.interfaces.IProgramFormService;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;


class ServiceFactoryTest {

    private ServiceFactory serviceFactory;

    @BeforeEach
    void setup() {
        serviceFactory = new ServiceFactory();
    }

    @Test
    @DisplayName("Should return ExerciseFormService instance")
    void getExerciseFormServiceReturnsInstance() throws DatabaseAccessException {
        IExerciseFormService service = serviceFactory.getExerciseFormService();
        assertNotNull(service);
        assertInstanceOf(IExerciseFormService.class, service);
    }

    @Test
    @DisplayName("Should return ProgramFormService instance")
    void getProgramFormServiceReturnsInstance() throws DatabaseAccessException {
        IProgramFormService service = serviceFactory.getProgramFormService();
        assertNotNull(service);
        assertInstanceOf(IProgramFormService.class, service);
    }
}