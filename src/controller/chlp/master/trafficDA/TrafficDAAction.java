package controller.chlp.master.trafficDA;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.master.trafficAvgBasic.ITrafficAvgBasicSBeanGeneric;

import model.chlp.master.trafficDA.ITrafficDASBeanGeneric;
import model.chlp.master.trafficDA.TrafficDAEBean;
import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.util.SessionInfo;
import controller.chlp.master.trafficAvgBasic.TrafficAvgBasicAction;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class TrafficDAAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String UPLOAD_PAGE_NAME = "CHD-Call Point Operation.Master.Traffic DA.Upload";
	private static final String SHOW_PAGE_NAME = "CHD-Call Point Operation.Master.Traffic DA.Show";
	private TrafficDAEBean bean;
	ITrafficDASBeanGeneric objLocalRemote = null;

	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	public TrafficDAAction() {
		super();
		objLocalRemote = getSBean();
	}

	/*********************************************************************
	 * Method Name:			getSBean
	 * Date of Creation:		04-MAY-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		N/A
	 * Outputs:				model.portOperation.transaction.igm.IIGMSBeanGeneric
	 * Purpose:				To get the instance of the session bean
	 *
	 ********************************************************************/

	private ITrafficDASBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("TrafficDASBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ITrafficDASBeanGeneric) obj;
	}

	/*********************************************************************
	 *
	 * Method Name:			upload
	 * Date of Creation:		26-SEPTEMBER-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs:				Object
	 * Purpose:				To add a record in DataBase.
	 * Called:				Upload link clicked on menu
	 *
	 ********************************************************************/

	public String upload(HttpServletRequest request, HttpServletResponse response,
			Object actn) throws Exception {

		ControllerUtil.multiEntryClean(request);// M.E. ************************
		ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "upload"); // M.E. ************************
	}	

	/*********************************************************************
	 *
	 * Method Name:			uploadSave
	 * Date of Creation:		01-JUNE-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	 * Outputs:				view as String
	 * Purpose:				print various error messages on the screen.
	 *
	 ********************************************************************/

	public String uploadSave(HttpServletRequest request,HttpServletResponse response,
			Object actn) throws Exception 
			{
		if (actn != null) {
			bean = ((TrafficDAAction) actn).getBean();
		}
		ControllerUtil.setAuditInfo(request, bean);

		Object ret = objLocalRemote.upload(bean);

		if (((String[])ret)[0].equals("success")) {
			ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
			ControllerUtil.setPageSuccessMessage(request,"XML Uploaded Successfully");

		} else {
			ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
			ControllerUtil.setPageErrorMessage(request, "Error:"+ ((Object[]) ret)[1]);
		}

		((TrafficDAAction) actn).setBean(null);
		ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
		return ControllerUtil.multiEntrySetForward(request, "upload");
			}

	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show";
		
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		27-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Filtered Show records in show page
	*
	********************************************************************/
	
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String da_effective_date_s = request.getParameter("da_effective_date_s_rs");
		String da_percentage = request.getParameter("da_percentage_rs");
		String delFlagDesc = request.getParameter("delFlagDesc_rs");
		
		if(da_effective_date_s == null)
		{
			da_effective_date_s = "";
		}
		if(da_percentage == null)
		{
			da_percentage = "";
		}
		if(delFlagDesc == null)
		{
			delFlagDesc = "";
		}
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

		String[] obArry = {
				
				da_effective_date_s,
				da_percentage,
				delFlagDesc,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getSelectedZoneID()
				  };
	
		@SuppressWarnings("rawtypes")
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,TrafficDAEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		
		return "show"; // Forward name

	}
	public TrafficDAEBean getBean() {
		return bean;
	}
	public void setBean(TrafficDAEBean bean) {
		this.bean = bean;
	}

	public ITrafficDASBeanGeneric getObjLocalRemote() {
		return objLocalRemote;
	}

	public void setObjLocalRemote(ITrafficDASBeanGeneric objLocalRemote) {
		this.objLocalRemote = objLocalRemote;
	}

}
