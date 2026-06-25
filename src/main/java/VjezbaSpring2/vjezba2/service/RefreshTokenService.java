package VjezbaSpring2.vjezba2.service;

import VjezbaSpring2.vjezba2.domain.RefreshToken;
import VjezbaSpring2.vjezba2.domain.UserInfo;
import VjezbaSpring2.vjezba2.repository.RefreshTokenRepository;
import VjezbaSpring2.vjezba2.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class RefreshTokenService {

    @Autowired
    RefreshTokenRepository refreshTokenRepository;

    @Autowired
    UserRepository userRepository;

    public RefreshToken createRefreshToken(String username){

        UserInfo user = userRepository.findByUsername(username)
                .orElseThrow();

        refreshTokenRepository.deleteByUserInfo(user);

        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUserInfo(user);
        refreshToken.setToken(UUID.randomUUID().toString());
        refreshToken.setExpireDate(
                Instant.now().plusMillis(1000L * 60 * 60 * 8)
        );

        return refreshTokenRepository.save(refreshToken);
    }

    public Optional<RefreshToken> findByToken(String token){
        return refreshTokenRepository.findByToken(token);
    }

    public RefreshToken verifyExpiration(RefreshToken token){

        if(token.getExpireDate().isBefore(Instant.now())){
            refreshTokenRepository.delete(token);
            throw new RuntimeException("Refresh token expired: " + token.getToken());
        }

        return token;
    }
}
