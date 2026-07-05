package voting_campaign_mgmt.model.master;

import java.io.Serializable;
import javax.persistence.*;
import java.sql.Timestamp;

/**
 * The persistent class for the ELEC_CAMP_VDETAILS database table.
 * 
 */
@Entity
@Table(name = "ELEC_CAMP_VDETAILS")
public class ElecCampVdetail implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "VOTING_SEQUENCE")
	@SequenceGenerator(name = "VOTING_SEQUENCE", sequenceName = "VOTING_SEQUENCE", allocationSize = 1)
	@Column(name = "VOTING_SEQ_NO")
	private Long votingSeqNo;

	@Column(name = "CAMP_POS_SEQ_NO")
	private Long campPosSeqNo;

	@Column(name = "ON_DTTM")
	private Timestamp onDttm;

	@Column(name = "VOTER_COLL_SEQ_NO")
	private Long voterCollSeqNo;

	@Column(name = "VOTER_SEQ_NO")
	private Long voterSeqNo;

	@Column(name = "CAMPAIGN_SEQ_NO")
	private Long campaignSeqNo;

	public ElecCampVdetail() {
	}

	public Long getVotingSeqNo() {
		return this.votingSeqNo;
	}

	public void setVotingSeqNo(Long votingSeqNo) {
		this.votingSeqNo = votingSeqNo;
	}

	public Long getCampPosSeqNo() {
		return this.campPosSeqNo;
	}

	public void setCampPosSeqNo(Long campPosSeqNo) {
		this.campPosSeqNo = campPosSeqNo;
	}

	public Timestamp getOnDttm() {
		return this.onDttm;
	}

	public void setOnDttm(Timestamp onDttm) {
		this.onDttm = onDttm;
	}

	public Long getVoterCollSeqNo() {
		return this.voterCollSeqNo;
	}

	public void setVoterCollSeqNo(Long voterCollSeqNo) {
		this.voterCollSeqNo = voterCollSeqNo;
	}

	public Long getVoterSeqNo() {
		return this.voterSeqNo;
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

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((votingSeqNo == null) ? 0 : votingSeqNo.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ElecCampVdetail other = (ElecCampVdetail) obj;
		if (votingSeqNo == null) {
			if (other.votingSeqNo != null)
				return false;
		} else if (!votingSeqNo.equals(other.votingSeqNo))
			return false;
		return true;
	}

	public ElecCampVdetail(Long votingSeqNo, Long campPosSeqNo, Timestamp onDttm, Long voterCollSeqNo, Long voterSeqNo,
			Long campaignSeqNo) {
		super();
		this.votingSeqNo = votingSeqNo;
		this.campPosSeqNo = campPosSeqNo;
		this.onDttm = onDttm;
		this.voterCollSeqNo = voterCollSeqNo;
		this.voterSeqNo = voterSeqNo;
		this.campaignSeqNo = campaignSeqNo;
	}

}