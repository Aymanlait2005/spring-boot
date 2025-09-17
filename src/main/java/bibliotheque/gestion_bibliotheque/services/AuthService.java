package bibliotheque.gestion_bibliotheque.services;

import bibliotheque.gestion_bibliotheque.requests.UserRequest;
import bibliotheque.gestion_bibliotheque.responses.UserResponse;

public interface AuthService {
	UserResponse SignIn(UserRequest user);
	UserResponse SignUp(UserRequest user);
}
