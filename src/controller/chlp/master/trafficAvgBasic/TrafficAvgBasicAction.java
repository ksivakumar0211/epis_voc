package controller.chlp.master.trafficAvgBasic;



import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.master.trafficAvgBasic.ITrafficAvgBasicSBeanGeneric;
import model.chlp.master.trafficAvgBasic.TrafficAvgBasicEBean;
import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.util.SessionInfo;



import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class TrafficAvgBasicAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String UPLOAD_PAGE_NAME = "CHD-Call Point Operation.Master.Traffic Average Basic.Upload";
	private static final String SHOW_PAGE_NAME = "CHD-Call Point Operation.Master.Traffic Average Basic.Show";
	private TrafficAvgBasicEBean bean;
	ITrafficAvgBasicSBeanGeneric objLocalRemote = null;
	
	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object atn) {
		// TODO Auto-generated method stub
		return null;
	}
	
	public TrafficAvgBasicAction() {
		super();
		objLocalRemote = getSBean();
	}

	/*********************************************************************
	* Method Name:			getSBean
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.chlp.master.trafficAvgBasic.ITrafficAvgBasicSBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private ITrafficAvgBasicSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("TrafficAvgBasicSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ITrafficAvgBasicSBeanGeneric) obj;
	}
	
	//XML Upload starts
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
				bean = ((TrafficAvgBasicAction) actn).getBean();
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
			
			((TrafficAvgBasicAction) actn).setBean(null);
			ControllerUtil.setPageName(request, UPLOAD_PAGE_NAME);
			return ControllerUtil.multiEntrySetForward(request, "upload");
		}
		//XML Upload ends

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
			
			String changedate_s = request.getParameter("changedate_s_rs");
			String basic1 = request.getParameter("basic1_rs");
			String basic2 = request.getParameter("basic2_rs");
			String basic3 = request.getParameter("basic3_rs");
			String basic4 = request.getParameter("basic4_rs");
			String basic5 = request.getParameter("basic5_rs");
			String basic6 = request.getParameter("basic6_rs");
			String basic7 = request.getParameter("basic7_rs");
			String basic8 = request.getParameter("basic8_rs");
			String basic9 = request.getParameter("basic9_rs");
			String basic10 = request.getParameter("basic10_rs");
			String delFlagDesc = request.getParameter("delFlagDesc_rs");
			if(changedate_s == null)
			{
				changedate_s = "";
			}
			if(basic1 == null)
			{
				basic1 = "";
			}
			if(basic2 == null)
			{
				basic2 = "";
			}
			if(basic3 == null)
			{
				basic3 = "";
			}
			if(basic4 == null)
			{
				basic4 = "";
			}
			if(basic5 == null)
			{
				basic5 = "";
			}
			if(basic6 == null)
			{
				basic6 = "";
			}
			if(basic7 == null)
			{
				basic7 = "";
			}
			if(basic8 == null)
			{
				basic8 = "";
			}
			if(basic9 == null)
			{
				basic9 = "";
			}
			
			if(basic10 == null)
			{
				basic10 = "";
			}
			if(delFlagDesc == null)
			{
				delFlagDesc = "";
			}
			SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);

			String[] obArry = {
					
					changedate_s,
					basic1,
					basic2,
					basic3,
					basic4,
					basic5,
					basic6,
					basic7,
					basic8,
					basic9,
					basic10,
					delFlagDesc,
					sesInfo.getUserInfo().getUser_id(),
					sesInfo.getUserInfo().getSelectedZoneID()
					  };
		
			@SuppressWarnings("rawtypes")
			ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

			if (ret != null) {
				ControllerUtil.setShowPageGridData(request,null,ret,TrafficAvgBasicEBean.class.getName());
			}
			ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
			
			return "show"; // Forward name

		}
		public TrafficAvgBasicEBean getBean() {
			return bean;
		}

		public void setBean(TrafficAvgBasicEBean bean) {
			this.bean = bean;
		}
		
		

}
