package br.edu.ufersa.oportuniza.user;

import br.edu.ufersa.oportuniza.user.dto.UserProfileDetailsResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserProfileApplicationService service;

    public UserController(UserProfileApplicationService service) {
        this.service = service;
    }

    @GetMapping
    public List<UserProfileDetailsResponse> list() {
        return service.list();
    }
}
