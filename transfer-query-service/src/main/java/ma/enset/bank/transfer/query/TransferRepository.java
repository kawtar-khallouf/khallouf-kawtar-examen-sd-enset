package ma.enset.bank.transfer.query;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
public interface TransferRepository extends JpaRepository<TransferEntity,String> {
 List<TransferEntity> findByBeneficiaryId(String id);
}
