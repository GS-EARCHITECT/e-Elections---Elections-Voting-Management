package voting_campaign_mgmt.service.read;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.data.domain.Pageable;
import voting_campaign_mgmt.model.dto.ElecCampVdetail_DTO;

public interface I_ElecCampVdetailsRead_Service 
{
	public CompletableFuture<CopyOnWriteArrayList<ElecCampVdetail_DTO>> getAllVotingCampaigns();
	public CompletableFuture<CopyOnWriteArrayList<ElecCampVdetail_DTO>> getSelectVotingCampaigns(CopyOnWriteArrayList<Long> voterSeqNos);
	public CompletableFuture<ConcurrentHashMap<String, Object>> getSelectCampaignVdetailsForParty(CopyOnWriteArrayList<Long> vList, Pageable paging);
}