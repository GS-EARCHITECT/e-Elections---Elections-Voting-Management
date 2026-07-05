package voting_campaign_mgmt.model.repo.read;

import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import voting_campaign_mgmt.model.master.ElecCampVdetail;

@Repository("votingCampaignVdetailsReadRepo")
public interface ElecCampVdetailsRead_Repo extends JpaRepository<ElecCampVdetail, Long> 
{
	@Query(value = "select * FROM ELEC_CAMP_VDETAILS WHERE VOTING_SEQ_NO IN :votingCampaignSeqNos", nativeQuery = true)
	CopyOnWriteArrayList<ElecCampVdetail> getSelectCampaignVdetails(@Param("votingCampaignSeqNos") CopyOnWriteArrayList<Long> votingCampaignSeqNos);

	@Query(value = "select * FROM ELEC_CAMP_VDETAILS", nativeQuery = true)
	CopyOnWriteArrayList<ElecCampVdetail> getAllCampaignVdetails();
	
	@Query(value = "select * FROM ELEC_CAMP_VDETAILS WHERE VOTER_SEQ_NO IN :voterSeqNos", nativeQuery = true)
	Page<ElecCampVdetail> getSelectCampaignVdetailsForParty(@Param("voterSeqNos") CopyOnWriteArrayList<Long> voterSeqNos, Pageable pageable);
	
	@Query(value = "select * FROM ELEC_CAMP_VDETAILS WHERE VOTER_SEQ_NO IN :votingCampaignSeqNos", nativeQuery = true)
	Page<ElecCampVdetail> getSelectCampaignVdetailsForVoter(Pageable pageable);

}