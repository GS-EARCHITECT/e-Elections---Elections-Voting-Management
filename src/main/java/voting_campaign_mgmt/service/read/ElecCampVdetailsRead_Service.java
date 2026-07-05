package voting_campaign_mgmt.service.read;

import java.time.format.DateTimeFormatter;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import voting_campaign_mgmt.model.dto.ElecCampVdetail_DTO;
import voting_campaign_mgmt.model.master.ElecCampVdetail;
import voting_campaign_mgmt.model.repo.read.ElecCampVdetailsRead_Repo;

@Service("votinCampaignVdetailsReadServ")
@Scope(value = "prototype", proxyMode = ScopedProxyMode.INTERFACES)
@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
public class ElecCampVdetailsRead_Service implements I_ElecCampVdetailsRead_Service 
{
	// private static final Logger logger =
	// LoggerFactory.getLogger(ElecCampVdetailService.class);

	@Autowired
	private ElecCampVdetailsRead_Repo votingCampaignVdetailsReadRepo;

	@Autowired
	private Executor asyncExecutor;

	public CompletableFuture<CopyOnWriteArrayList<ElecCampVdetail_DTO>> getAllVotingCampaigns() {
		CompletableFuture<CopyOnWriteArrayList<ElecCampVdetail_DTO>> future = CompletableFuture.supplyAsync(() -> {
			CopyOnWriteArrayList<ElecCampVdetail> electionList = votingCampaignVdetailsReadRepo.getAllCampaignVdetails();
			CopyOnWriteArrayList<ElecCampVdetail_DTO> cDTOs = new CopyOnWriteArrayList<ElecCampVdetail_DTO>();
			cDTOs = electionList != null ? this.getElecCampVdetailDtos(electionList) : null;
			return cDTOs;
		}, asyncExecutor);

		return future;
	}
	
	public CompletableFuture<ConcurrentHashMap<String, Object>> getSelectCampaignVdetailsForParty(CopyOnWriteArrayList<Long> vList, Pageable paging)
	{
			CompletableFuture<ConcurrentHashMap<String, Object>> future = CompletableFuture.supplyAsync(() -> {
				Page<ElecCampVdetail> electioncampaigns =  null;
				ConcurrentHashMap<String, Object> pageMap = new ConcurrentHashMap<String, Object>();
				electioncampaigns =  votingCampaignVdetailsReadRepo.getSelectCampaignVdetailsForParty(vList, paging);				
					pageMap.put("electioncampaigns", electioncampaigns.getContent());
					pageMap.put("currentPage", electioncampaigns.getNumber());
					pageMap.put("totalItems", electioncampaigns.getTotalElements());
					pageMap.put("totalPages", electioncampaigns.getTotalPages());
				return pageMap;
			}, asyncExecutor);
			return future;			
	}

	public CompletableFuture<CopyOnWriteArrayList<ElecCampVdetail_DTO>> getSelectVotingCampaigns(
			CopyOnWriteArrayList<Long> electionSeqNos) {
		CompletableFuture<CopyOnWriteArrayList<ElecCampVdetail_DTO>> future = CompletableFuture.supplyAsync(() -> {
			CopyOnWriteArrayList<ElecCampVdetail_DTO> cDTOs = new CopyOnWriteArrayList<ElecCampVdetail_DTO>();
			CopyOnWriteArrayList<ElecCampVdetail> electionVdetails = (CopyOnWriteArrayList<ElecCampVdetail>) votingCampaignVdetailsReadRepo
					.getSelectCampaignVdetails(electionSeqNos);
			cDTOs = electionVdetails != null ? this.getElecCampVdetailDtos(electionVdetails) : null;
			return cDTOs;
		}, asyncExecutor);
		return future;
	}

	private CopyOnWriteArrayList<ElecCampVdetail_DTO> getElecCampVdetailDtos(
			CopyOnWriteArrayList<ElecCampVdetail> cVdetails) {
		ElecCampVdetail_DTO cDTO = null;
		CopyOnWriteArrayList<ElecCampVdetail_DTO> cDTOs = new CopyOnWriteArrayList<ElecCampVdetail_DTO>();

		for (int i = 0; i < cVdetails.size(); i++) {
			cDTO = this.getElecCampVdetail_DTO(cVdetails.get(i));
			cDTOs.add(cDTO);
		}
		return cDTOs;
	}

	private ElecCampVdetail_DTO getElecCampVdetail_DTO(ElecCampVdetail cVdetail) {
		ElecCampVdetail_DTO cDTO = null;
		cDTO = new ElecCampVdetail_DTO();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		if (cVdetail.getOnDttm() != null)
			cDTO.setOnDttm(formatter.format(cVdetail.getOnDttm().toLocalDateTime()));		
		cDTO.setCampPosSeqNo(cVdetail.getCampPosSeqNo());
		cDTO.setVoterCollSeqNo(cVdetail.getVoterCollSeqNo());
		cDTO.setVoterSeqNo(cVdetail.getVoterSeqNo());
		cDTO.setVotingSeqNo(cVdetail.getVoterSeqNo());
		cDTO.setCampaignSeqNo(cVdetail.getCampaignSeqNo());
		return cDTO;
	}

}