package voting_campaign_mgmt.model.repo.cud;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import voting_campaign_mgmt.model.master.ElecCampVdetail;

@Repository("votingCampaignVedtailsCUDRepo")
public interface ElecCampVdetailsCUD_Repo extends JpaRepository<ElecCampVdetail, Long> 
{}