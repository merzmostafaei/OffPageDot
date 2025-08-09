package com.EndPointController.OffPageDot.repository;

    import com.EndPointController.OffPageDot.model.User;
    import org.springframework.data.jpa.repository.JpaRepository;

    public interface UserRepository extends JpaRepository<User, Long> {
        User findByUsername(String username);


}
