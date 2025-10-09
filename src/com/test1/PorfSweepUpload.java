package com.test1;

public class PorfSweepUpload {
	private Integer profSweepImportId;
	private String dsName;
	private String fileName;
	private String profSweepImportedBy;
	private String remarks;
	private String nextAction;
	private boolean approvalRequired;
	private String autoApproval;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public PorfSweepUpload() {

	}

	public PorfSweepUpload(Integer profSweepImportId, String dsName, String fileName, String profSweepImportedBy,
			String remarks, String nextAction, boolean approvalRequired, String autoApproval, String creationDate,
			String modifiedDate, String entityState) {
		super();
		this.profSweepImportId = profSweepImportId;
		this.dsName = dsName;
		this.fileName = fileName;
		this.profSweepImportedBy = profSweepImportedBy;
		this.remarks = remarks;
		this.nextAction = nextAction;
		this.approvalRequired = approvalRequired;
		this.autoApproval = autoApproval;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
		this.entityState = entityState;
	}

	public Integer getProfSweepImportId() {
		return profSweepImportId;
	}

	public void setProfSweepImportId(Integer profSweepImportId) {
		this.profSweepImportId = profSweepImportId;
	}

	public String getDsName() {
		return dsName;
	}

	public void setDsName(String dsName) {
		this.dsName = dsName;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getProfSweepImportedBy() {
		return profSweepImportedBy;
	}

	public void setProfSweepImportedBy(String profSweepImportedBy) {
		this.profSweepImportedBy = profSweepImportedBy;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getNextAction() {
		return nextAction;
	}

	public void setNextAction(String nextAction) {
		this.nextAction = nextAction;
	}

	public boolean isApprovalRequired() {
		return approvalRequired;
	}

	public void setApprovalRequired(boolean approvalRequired) {
		this.approvalRequired = approvalRequired;
	}

	public String getAutoApproval() {
		return autoApproval;
	}

	public void setAutoApproval(String autoApproval) {
		this.autoApproval = autoApproval;
	}

	public String getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}
