package bank;

import org.springframework.data.jpa.repository.*;

// no class implements this: Spring writes one when the
// program starts, with findById, findAll, save and more
public interface AccountRepository
        extends JpaRepository<Account, String> {
}
