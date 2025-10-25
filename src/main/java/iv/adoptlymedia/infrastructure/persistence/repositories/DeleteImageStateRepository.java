package iv.adoptlymedia.infrastructure.persistence.repositories;

import iv.adoptlymedia.domain.saga.states.DeleteImageState;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface DeleteImageStateRepository extends CrudRepository<DeleteImageState, UUID> {
}
