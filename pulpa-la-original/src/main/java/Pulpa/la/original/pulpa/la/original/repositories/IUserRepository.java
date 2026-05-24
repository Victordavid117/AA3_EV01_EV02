package Pulpa.la.original.pulpa.la.original;

import Pulpa.la.original.pulpa.la.original;
import org.springframework.data.JpaRepository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IUserRepository extends JpaRepository<Usermodel, Long> {

}
