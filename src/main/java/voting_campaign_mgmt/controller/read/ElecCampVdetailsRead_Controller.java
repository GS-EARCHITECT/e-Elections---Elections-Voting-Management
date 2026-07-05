package voting_campaign_mgmt.controller.read;

import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import voting_campaign_mgmt.model.dto.ElecCampVdetail_DTO;
import voting_campaign_mgmt.service.read.I_ElecCampVdetailsRead_Service;

@CrossOrigin
@RestController
@RequestMapping("/votingcampaignVdetailsReadMgmt")
public class ElecCampVdetailsRead_Controller 
{

	private static final Logger logger = LoggerFactory.getLogger(ElecCampVdetailsRead_Controller.class);

	@Autowired
	private I_ElecCampVdetailsRead_Service votingcampaignVdetailsReadServ;

	@GetMapping(value = "/getAllVotingCampaigns", produces = { MediaType.APPLICATION_JSON_VALUE })
	public ResponseEntity<CopyOnWriteArrayList<ElecCampVdetail_DTO>> getAllVotingCampaigns() 
	{
		CompletableFuture<CopyOnWriteArrayList<ElecCampVdetail_DTO>> future = votingcampaignVdetailsReadServ.getAllVotingCampaigns();
		CopyOnWriteArrayList<ElecCampVdetail_DTO> elecVdetail_DTOs = null;		
		elecVdetail_DTOs = future.join();
		return new ResponseEntity<>(elecVdetail_DTOs, HttpStatus.CREATED);
	}

	@GetMapping(value = "/getSelectVotingCampaignsForParty", produces = { MediaType.APPLICATION_JSON_VALUE })
	public ResponseEntity<Map<String, Object>> getSelectVotingCampaignsForParty(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String title, @RequestParam CopyOnWriteArrayList<Long> vList) 
	{
		Pageable paging = PageRequest.of(page, size);
		CompletableFuture<ConcurrentHashMap<String, Object>> future = votingcampaignVdetailsReadServ.getSelectCampaignVdetailsForParty(vList, paging);
		ConcurrentHashMap<String, Object> pageMap = null;
	    
		try {
			pageMap = future.get();			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ExecutionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
		return new ResponseEntity<>(pageMap, HttpStatus.OK);
	}
	
	@GetMapping(value = "/getSelectVotingCampaigns", produces = { MediaType.APPLICATION_JSON_VALUE })
	public ResponseEntity<CopyOnWriteArrayList<ElecCampVdetail_DTO>> getSelectVotingCampaigns(@RequestBody CopyOnWriteArrayList<Long> elecSeqNos ) 
	{
		CompletableFuture<CopyOnWriteArrayList<ElecCampVdetail_DTO>> future = votingcampaignVdetailsReadServ.getSelectVotingCampaigns(elecSeqNos);
		CopyOnWriteArrayList<ElecCampVdetail_DTO> elecVdetail_DTOs = null;		
		elecVdetail_DTOs = future.join();
		return new ResponseEntity<>(elecVdetail_DTOs, HttpStatus.CREATED);
	}	
	
}