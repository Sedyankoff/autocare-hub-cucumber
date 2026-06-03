package bg.fmi.autocarehub.steps;

import bg.fmi.autocarehub.model.RepairRequest;
import bg.fmi.autocarehub.model.RepairRequestStatus;
import bg.fmi.autocarehub.model.Role;
import bg.fmi.autocarehub.service.RepairRequestService;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.*;

public class RepairRequestSteps {
    private final RepairRequestService service = new RepairRequestService();
    private RepairRequest request;
    private Exception error;
    private Role currentRole;

    @Given("the current user is a client")
    public void theCurrentUserIsAClient() {
        currentRole = Role.CLIENT;
        error = null;
    }

    @Given("the current user is a mechanic")
    public void theCurrentUserIsAMechanic() {
        currentRole = Role.MECHANIC;
        error = null;
    }

    @Given("the current user is an administrator")
    public void theCurrentUserIsAnAdministrator() {
        currentRole = Role.ADMINISTRATOR;
        error = null;
    }

    @When("the user creates a repair request for vehicle {string} with description {string} and preferred date {string}")
    public void theUserCreatesRepairRequest(String plate, String description, String preferredDate) {
        try {
            request = service.createRequest(currentRole, plate, description, preferredDate);
        } catch (Exception ex) {
            error = ex;
        }
    }

    @Then("the repair request should be created")
    public void repairRequestShouldBeCreated() {
        assertNotNull(request);
        assertNull(error);
        assertEquals(1, service.count());
    }

    @Then("the repair request status should be {string}")
    public void repairRequestStatusShouldBe(String status) {
        assertNotNull(request);
        assertEquals(RepairRequestStatus.valueOf(status), request.getStatus());
    }

    @Then("the repair request should not be created")
    public void repairRequestShouldNotBeCreated() {
        assertNull(request);
        assertNotNull(error);
    }

    @Then("the request error should be {string}")
    public void requestErrorShouldBe(String expectedMessage) {
        assertNotNull(error);
        assertEquals(expectedMessage, error.getMessage());
    }
}
