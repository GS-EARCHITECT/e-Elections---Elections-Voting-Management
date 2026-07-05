package voting_campaign_mgmt.controller.cud;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import voting_campaign_mgmt.model.dto.ElecCampVdetail_DTO;
import voting_campaign_mgmt.service.cud.I_ElecCampVdetailsCUD_Service;

@CrossOrigin
@RestController
@RequestMapping("/votingcampaignVdetailsCUDMgmt")
public class ElecCampVdetailsCUD_Controller 
{
	private static final Logger logger = LoggerFactory.getLogger(ElecCampVdetailsCUD_Controller.class);

	@Autowired
	private I_ElecCampVdetailsCUD_Service campaignVdetailsCUDServ;

	@PostMapping("/new")
	public ResponseEntity<ElecCampVdetail_DTO> newCamp(@RequestBody ElecCampVdetail_DTO campaignDTO) 
	{
		CompletableFuture<ElecCampVdetail_DTO> future = campaignVdetailsCUDServ.newVotingCampaign(campaignDTO);
		ElecCampVdetail_DTO srvRequestDTO = null;		
		srvRequestDTO = future.join();		
		HttpHeaders httpHeaders = new HttpHeaders();
		return new ResponseEntity<>(srvRequestDTO, httpHeaders, HttpStatus.CREATED);
	}

	@PutMapping("/updCamp")
	public void updCamp(@RequestBody ElecCampVdetail_DTO candDTO) 
	{
		CompletableFuture<Void> future = campaignVdetailsCUDServ.updVotingCampaign(candDTO);				
		future.join();
	}
	
	@DeleteMapping("/delSelectVotingCampaigns")
	public void delSelectVotingCampaigns(@RequestBody CopyOnWriteArrayList<Long> cList) 
	{
		CompletableFuture<Void> future = campaignVdetailsCUDServ.delSelectVotingCampaigns(cList);
		future.join();
	}

	@DeleteMapping("/delAllVotingCampaigns")
	public void deleteAllElecs() 
	{
		CompletableFuture<Void> future = campaignVdetailsCUDServ.delAllVotingCampaigns();
		future.join();
	
	}

}