package iv.adoptlymedia.infrastructure.persistence.repositories;

import iv.adoptlymedia.domain.saga.states.CreateImageState;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CreateImageStateRepository extends CrudRepository<CreateImageState, UUID> {
}
