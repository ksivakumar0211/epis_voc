package model.portOperation.application.cargoChargeAssesment;

import java.io.Serializable;

public class ContainerDetailsPojo implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ContainerDetailsPojo(){
		
	}

	private String RecordNumber;
	private String ContainerNumber;
	private String ContainerStatus;
	
	public String getRecordNumber() {
		return RecordNumber;
	}
	public void setRecordNumber(String recordNumber) {
		RecordNumber = recordNumber;
	}
	public String getContainerNumber() {
		return ContainerNumber;
	}
	public void setContainerNumber(String containerNumber) {
		ContainerNumber = containerNumber;
	}
	public String getContainerStatus() {
		return ContainerStatus;
	}
	public void setContainerStatus(String containerStatus) {
		ContainerStatus = containerStatus;
	}
}
