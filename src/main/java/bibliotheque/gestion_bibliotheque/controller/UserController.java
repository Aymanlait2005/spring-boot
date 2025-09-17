package bibliotheque.gestion_bibliotheque.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bibliotheque.gestion_bibliotheque.requests.UserRequest;
import bibliotheque.gestion_bibliotheque.responses.UserResponse;
import bibliotheque.gestion_bibliotheque.services.AuthService;

@RestController
@RequestMapping("/users")
public class UserController {
	@Autowired
    private AuthService authService;
	
	
	@PostMapping("/signIn")
	UserResponse SignIn(@RequestBody UserRequest user) {
		return authService.SignIn(user);
	}
	@PostMapping("/signUp")
	UserResponse SignUp(@RequestBody UserRequest user) {
		return authService.SignUp(user);
	}
}
