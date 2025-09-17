package bibliotheque.gestion_bibliotheque.serviceImpl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import bibliotheque.gestion_bibliotheque.entity.UserEntity;
import bibliotheque.gestion_bibliotheque.repository.UserRepository;
import bibliotheque.gestion_bibliotheque.requests.UserRequest;
import bibliotheque.gestion_bibliotheque.responses.UserResponse;
import bibliotheque.gestion_bibliotheque.services.AuthService;
@Service
public class AuthServiceImpl implements AuthService {
	private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public AuthServiceImpl(UserRepository userRepository, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

	@Override
	public UserResponse SignUp(UserRequest user) {
		ModelMapper modelMapper=new ModelMapper();
		
		if(userRepository.existsByEmail(user.getEmail())) {
			throw new RuntimeException("Email already in use");
		}
		
		UserEntity userEntity=modelMapper.map(user, UserEntity.class);
		userEntity.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
		
		userRepository.save(userEntity);
		
		UserResponse userResponse=modelMapper.map(userEntity, UserResponse.class);
		
		return userResponse;
	}

	@Override
	public UserResponse SignIn(UserRequest user) {
		ModelMapper modelMapper=new ModelMapper();
		UserEntity userEntity=userRepository.findByEmail(user.getEmail())
				.orElseThrow(()->new RuntimeException("Invalid email"));
		if(!bCryptPasswordEncoder.matches(user.getPassword(), userEntity.getPassword())) {
			throw new RuntimeException("Invalid password");
		}
				
		return modelMapper.map(userEntity, UserResponse.class);
	}

}
