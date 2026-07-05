package voting_campaign_mgmt.service.cud;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import voting_campaign_mgmt.model.dto.ElecCampVdetail_DTO;
import voting_campaign_mgmt.model.master.ElecCampVdetail;
import voting_campaign_mgmt.model.repo.cud.ElecCampVdetailsCUD_Repo;

@Service("campaignVdetailsCUDServ")
@Scope(value = "prototype", proxyMode = ScopedProxyMode.INTERFACES)
@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
public class ElecCampVdetailsCUD_Service implements I_ElecCampVdetailsCUD_Service 
{
	// private static final Logger logger =
	// LoggerFactory.getLogger(ElecCampVdetailService.class);

	@Autowired
	private ElecCampVdetailsCUD_Repo votingcampaignVdetailsCUDRepo;

	@Autowired
	private Executor asyncExecutor;

	public CompletableFuture<ElecCampVdetail_DTO> newVotingCampaign(ElecCampVdetail_DTO cDTO) {
		CompletableFuture<ElecCampVdetail_DTO> future = CompletableFuture.supplyAsync(() -> {
			ElecCampVdetail_DTO eDTO = null;
			if (!votingcampaignVdetailsCUDRepo.existsById(cDTO.getVotingSeqNo())) {
				ElecCampVdetail candVdetail = votingcampaignVdetailsCUDRepo.save(this.setElecCampVdetail(cDTO));
				eDTO = getElecCampVdetail_DTO(candVdetail);
			}
			return eDTO;
		}, asyncExecutor);

		return future;
	}

	public CompletableFuture<Void> updVotingCampaign(ElecCampVdetail_DTO eDTO) 
	{
		CompletableFuture<Void> future = CompletableFuture.runAsync(() -> 
		{
			ElecCampVdetail elecVdetail = null;
			if (votingcampaignVdetailsCUDRepo.existsById(eDTO.getVotingSeqNo())) 
			{
				elecVdetail = this.setElecCampVdetail(eDTO);				
				elecVdetail.setVotingSeqNo(eDTO.getVotingSeqNo()); 
				votingcampaignVdetailsCUDRepo.save(elecVdetail);
			}
			return;
			},asyncExecutor);
		
		return future;
	}

	public CompletableFuture<Void> delAllVotingCampaigns() 
	{
		CompletableFuture<Void> future = CompletableFuture.runAsync(() -> 
		{
			votingcampaignVdetailsCUDRepo.deleteAll();
			return;
		},asyncExecutor);		
		return future;
	
	}

	public CompletableFuture<Void> delSelectVotingCampaigns(CopyOnWriteArrayList<Long> candSeqNos) 
	{
		CompletableFuture<Void> future = CompletableFuture.runAsync(() -> 
		{
			votingcampaignVdetailsCUDRepo.deleteAllById(candSeqNos);
			return;
		},asyncExecutor);		
		return future;
	}

	private synchronized ElecCampVdetail_DTO getElecCampVdetail_DTO(ElecCampVdetail cVdetail) {
		ElecCampVdetail_DTO cDTO = null;
		cDTO = new ElecCampVdetail_DTO();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		if (cVdetail.getOnDttm() != null)
			cDTO.setOnDttm(formatter.format(cVdetail.getOnDttm().toLocalDateTime()));
		cDTO.setCampPosSeqNo(cVdetail.getCampPosSeqNo());
		cDTO.setVoterCollSeqNo(cVdetail.getVoterCollSeqNo());
		cDTO.setVoterSeqNo(cVdetail.getVoterSeqNo());
		cDTO.setVotingSeqNo(cVdetail.getVotingSeqNo());
		cDTO.setCampaignSeqNo(cVdetail.getCampaignSeqNo());
		return cDTO;
	}

	private synchronized ElecCampVdetail setElecCampVdetail(ElecCampVdetail_DTO cDTO) {
		ElecCampVdetail cVdetail = new ElecCampVdetail();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		LocalDateTime onDateTime = LocalDateTime.parse(cDTO.getOnDttm(), formatter);		
		cVdetail.setOnDttm(Timestamp.valueOf(onDateTime));
		cVdetail.setCampPosSeqNo(cDTO.getCampPosSeqNo());
		cVdetail.setVoterCollSeqNo(cDTO.getVoterCollSeqNo());
		cVdetail.setVoterSeqNo(cDTO.getVoterSeqNo());
		cVdetail.setCampaignSeqNo(cDTO.getCampaignSeqNo());
		return cVdetail;
	}

}