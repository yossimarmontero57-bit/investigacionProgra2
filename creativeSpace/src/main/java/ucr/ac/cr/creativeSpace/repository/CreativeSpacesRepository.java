package ucr.ac.cr.creativeSpace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ucr.ac.cr.creativeSpace.model.CreativeSpace;

public interface CreativeSpacesRepository extends JpaRepository<CreativeSpace, Integer> {

    @Query("SELECT c FROM CreativeSpace c WHERE c.type = :type")
    CreativeSpace findType(@Param("type") String type);

    @Query("SELECT c FROM CreativeSpace c WHERE c.ub = :ub")
    CreativeSpace findUb(@Param("ub") String ub);
}
