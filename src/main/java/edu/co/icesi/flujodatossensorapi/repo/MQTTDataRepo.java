package edu.co.icesi.flujodatossensorapi.repo;

import edu.co.icesi.flujodatossensorapi.entity.MQTTData;
import edu.co.icesi.flujodatossensorapi.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MQTTDataRepo extends JpaRepository<MQTTData, Long> {

}
