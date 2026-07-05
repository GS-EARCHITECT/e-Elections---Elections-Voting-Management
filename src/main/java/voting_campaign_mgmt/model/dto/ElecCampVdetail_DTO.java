package voting_campaign_mgmt.model.dto;

import java.io.Serializable;

public class ElecCampVdetail_DTO implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 6141810482188489307L;
	private Long votingSeqNo;
	private Long campPosSeqNo;
	private String onDttm;
	private Long voterCollSeqNo;
	private Long voterSeqNo;
	private Long campaignSeqNo;

	public Long getVotingSeqNo() {
		return votingSeqNo;
	}

	public void setVotingSeqNo(Long votingSeqNo) {
		this.votingSeqNo = votingSeqNo;
	}

	public Long getCampPosSeqNo() {
		return campPosSeqNo;
	}

	public void setCampPosSeqNo(Long campPosSeqNo) {
		this.campPosSeqNo = campPosSeqNo;
	}

	public String getOnDttm() {
		return onDttm;
	}

	public void setOnDttm(String onDttm) {
		this.onDttm = onDttm;
	}

	public Long getVoterCollSeqNo() {
		return voterCollSeqNo;
	}

	public void setVoterCollSeqNo(Long voterCollSeqNo) {
		this.voterCollSeqNo = voterCollSeqNo;
	}

	public Long getVoterSeqNo() {
		return voterSeqNo;
	}

	public void setVoterSeqNo(Long voterSeqNo) {
		this.voterSeqNo = voterSeqNo;
	}

	public Long getCampaignSeqNo() {
		return campaignSeqNo;
	}

	public void setCampaignSeqNo(Long campaignSeqNo) {
		this.campaignSeqNo = campaignSeqNo;
	}

	public ElecCampVdetail_DTO(Long votingSeqNo, Long campPosSeqNo, String onDttm, Long voterCollSeqNo, Long voterSeqNo,
			Long campaignSeqNo) {
		super();
		this.votingSeqNo = votingSeqNo;
		this.campPosSeqNo = campPosSeqNo;
		this.onDttm = onDttm;
		this.voterCollSeqNo = voterCollSeqNo;
		this.voterSeqNo = voterSeqNo;
		this.campaignSeqNo = campaignSeqNo;
	}

	public ElecCampVdetail_DTO() {
		super();
	}

}