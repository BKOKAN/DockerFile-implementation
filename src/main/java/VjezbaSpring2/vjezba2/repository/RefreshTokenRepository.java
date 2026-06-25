package VjezbaSpring2.vjezba2.repository;

import VjezbaSpring2.vjezba2.domain.RefreshToken;
import VjezbaSpring2.vjezba2.domain.UserInfo;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    @Transactional
    @Modifying
    void deleteByUserInfo(UserInfo userInfo);

    Optional<RefreshToken> findByToken(String token);
}
