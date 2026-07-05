package voting_campaign_mgmt.service.cud;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;

import voting_campaign_mgmt.model.dto.ElecCampVdetail_DTO;

public interface I_ElecCampVdetailsCUD_Service 
{
	public CompletableFuture<ElecCampVdetail_DTO> newVotingCampaign(ElecCampVdetail_DTO votingcampaignDTO);
	public CompletableFuture<Void> updVotingCampaign(ElecCampVdetail_DTO votingcampaignDTO);	
	public CompletableFuture<Void> delAllVotingCampaigns();
	public CompletableFuture<Void> delSelectVotingCampaigns(CopyOnWriteArrayList<Long> votingcampaignSeqNos);
}