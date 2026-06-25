package VjezbaSpring2.vjezba2.service.Impl;

import VjezbaSpring2.vjezba2.domain.CustomUserDetails;
import VjezbaSpring2.vjezba2.domain.UserInfo;
import VjezbaSpring2.vjezba2.domain.UserRole;
import VjezbaSpring2.vjezba2.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        UserInfo user = repository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException(username));

        UserRole role = user.getRoles().get(0);

        return new CustomUserDetails(
                user.getUsername(),
                user.getPassword(),
                role
        );
    }
}