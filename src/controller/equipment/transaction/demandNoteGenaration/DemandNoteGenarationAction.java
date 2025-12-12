package controller.equipment.transaction.demandNoteGenaration;

import java.util.ArrayList;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.equipment.application.equipRentClosingAppl.RentOrderCloseViewEBean;
import model.equipment.transaction.demandNoteGenaration.IDemandNoteSBeanGeneric;
import model.util.SessionInfo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class DemandNoteGenarationAction extends CommonActionHandler{
	
	private static final long serialVersionUID = 6268167718347304561L;

	IDemandNoteSBeanGeneric objLocalRemote = null;
	private final String BATCH_PAGE = "Equipment.Transaction.Demand Note Genaration.Batch";
	private final String INDIVIDUAL_PAGE = "Equipment.Transaction.Demand Note Genaration.Individual";
	private String generation_date_s = "";
	private String rentOrderNo = "";
	private String agent = "";
	private String applicationId = "";
	
	public DemandNoteGenarationAction() {
		// TODO Auto-generated constructor stub
		super();
		objLocalRemote = getSBean();
	}

	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		13-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.equipment.transaction.demandNoteGenaration.IDemandNoteSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	private IDemandNoteSBeanGeneric getSBean(){
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("DemandNoteSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IDemandNoteSBeanGeneric)obj;
	}
	
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		13-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms
	*
	********************************************************************/
	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		// TODO Auto-generated method stub
		String vTask = (String) request.getParameter("task");

		/* ************** Batch Page ************** */
		if (vTask != null && vTask.length() > 0 && vTask.equals("batchSave"))
		{
			return validateBatch(request, response, actn, "batch");
		}else if (vTask != null && vTask.length() > 0 && vTask.equals("individualSave")){
			return validateIndividual(request, response, actn, "individual");
		}
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			validateBatch
	* Date of Creation:		13-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.
	*
	********************************************************************/
	private Object validateBatch(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub

		boolean found = false,nan;
//		if (actn != null)
//		{
//			bean = ((DemandNoteGenarationAction) actn).getBean();
//		}
	//	if (bean != null) {

			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */

			/* 'Generation Date' Field validation Starts */
			if (generation_date_s == null || generation_date_s.length() <= 0) {
				addFieldError("generation_date_s","Generation Date is required.");
				found = true;
			}
			/* 'Generation Date' Field validation Ends */			
			
			/* ***************************************
			 * Mandatory Field Validation Ends
			 * *************************************** */
	//	}
		if (found)
		{
			if(pageName.equals("batch"))
			{
			  ControllerUtil.setPageName(request, BATCH_PAGE);
			}			
			return (Object) new Object[] { pageName, getFieldErrors() };
		}
		else
		{
			return null;
		}
	}
	
	
	/*********************************************************************
	*
	* Method Name:			validateIndividual
	* Date of Creation:		13-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				Validate the Add/Edit Page of Country.
	*
	********************************************************************/
	private Object validateIndividual(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		// TODO Auto-generated method stub

		boolean found = false,nan;	

			/* ***************************************
			 * Mandatory Field Validation Starts
			 * *************************************** */

			/* 'Generation Date' Field validation Starts */
			if (generation_date_s == null || generation_date_s.length() <= 0) {
				addFieldError("generation_date_s","Generation Date is required.");
				found = true;
			}
			/* 'Generation Date' Field validation Ends */	
			
			/* 'Rent Order No' Field validation Starts */
			if (rentOrderNo == null || rentOrderNo.length() <= 0) {
				addFieldError("rentOrderNo","Rent Order No is required.");
				found = true;
			}
			/* 'Rent Order No' Field validation Ends */	
			
			
			/* ***************************************
			 * Mandatory Field Validation Ends
			 * *************************************** */
		
		if (found)
		{
			if(pageName.equals("individual"))
			{
			  ControllerUtil.setPageName(request, INDIVIDUAL_PAGE);
			}			
			return (Object) new Object[] { pageName, getFieldErrors() };
		}
		else
		{
			return null;
		}
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupRentOrderNo
	* Date of Creation:		13-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the Rent Order No lookup table.
	*
	********************************************************************/
	
	public String lookupRentOrderNo(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ArrayList ret = (ArrayList) objLocalRemote.populateRentOrderNoLookup();

		if (ret != null)
			try {
				ControllerUtil.setLookupResult(request, response, ret, RentOrderCloseViewEBean.class.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
		return "lookup"; // Forward name
	}
	
	/*********************************************************************
	*
	* Method Name:			batch
	* Date of Creation:		13-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/

	public String batch(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, BATCH_PAGE);
		return "batch";
	}
	
	/*********************************************************************
	*
	* Method Name:			individual
	* Date of Creation:		13-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To display the add page.
	*
	********************************************************************/

	public String individual(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, INDIVIDUAL_PAGE);
		return "individual";
	}
	
	/*********************************************************************
	*
	* Method Name:			batchSave
	* Date of Creation:		16-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Method for generate demand note on batch mode.
	*
	********************************************************************/

	public String batchSave(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		generate(request,response,actn);		
		ControllerUtil.setPageName(request, BATCH_PAGE);  
		return "batch";
	}
	
	/*********************************************************************
	*
	* Method Name:			individualSave
	* Date of Creation:		16-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Method for generate demand note on individual mode.
	*
	********************************************************************/

	public String individualSave(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {
		
		generate(request,response,actn);
		ControllerUtil.setPageName(request, INDIVIDUAL_PAGE);
		return "individual";
	}
	
	/*********************************************************************
	*
	* Method Name:			generate
	* Date of Creation:		13-JULY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				Common method for generate demand note of batch or individual mode.
	*
	********************************************************************/
	public void generate(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		String userId = sesInfo.getUserInfo().getUser_id();
		String zoneId = sesInfo.getUserInfo().getSelectedZoneID();
		
		Object ret = objLocalRemote.generateDemanNoteOnBatch(generation_date_s, zoneId, userId, rentOrderNo);

        if(((String[])ret)[0].equals("success")){
			ControllerUtil.setPageSuccessMessage(request,
					"Demand Note Generated Successfully");
		} else {
			ControllerUtil.setPageErrorMessage(request, "Error:"
					+ ((Object[]) ret)[1]);
		}
      
	//	return "batch"; // Forward name
	}

	public String getGeneration_date_s() {
		return generation_date_s;
	}

	public void setGeneration_date_s(String generation_date_s) {
		this.generation_date_s = generation_date_s;
	}

	public String getRentOrderNo() {
		return rentOrderNo;
	}

	public void setRentOrderNo(String rentOrderNo) {
		this.rentOrderNo = rentOrderNo;
	}

	public String getAgent() {
		return agent;
	}

	public void setAgent(String agent) {
		this.agent = agent;
	}

	public String getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(String applicationId) {
		this.applicationId = applicationId;
	}
	
	

}
