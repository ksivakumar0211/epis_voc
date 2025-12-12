package controller.vessel.transaction.vesselAssessment;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.ModelUtil;
import model.vessel.transaction.vesselAssessment.IVesselAssessmentSBeanGeneric;
import model.vessel.transaction.vesselAssessment.VesselAssessmentDODLevyStageEBean;
import model.vessel.transaction.vesselAssessment.VesselAssessmentDetailEBean;
import model.vessel.transaction.vesselAssessment.VesselAssessmentDetailLevyEBean;
import model.vessel.transaction.vesselAssessment.VesselAssessmentDetailStageEBean;
import model.vessel.transaction.vesselAssessment.VesselAssessmentHeaderStageEBean;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class VesselAssessmentDetailLevyAction extends CommonActionHandler{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	IVesselAssessmentSBeanGeneric objLocalRemote = null;
	
	private VesselAssessmentDetailEBean bean;
	private VesselAssessmentDetailLevyEBean detailDODBean;
	private VesselAssessmentDetailStageEBean beanStage;
	private VesselAssessmentDODLevyStageEBean detailDODBeanStage;
	

	private static final String  DOD_PAGE_NAME="Vessel.Transaction.Vessel Assessment.Vessel Assessment Detail.Vessel Assessment Levy Detail";
	private static final String SHOW_PAGE_NAME="Vessel.Transaction.Vessel Assessment.Show";
	private static final String  DOD_EDIT_PAGE_NAME="Vessel.Transaction.Vessel Re-Assessment.Vessel Re-Assessment Detail.Vessel Re-Assessment Levy Detail";
	private static final String SHOW_EDIT_PAGE_NAME="Vessel.Transaction.Vessel Re-Assessment.Show";	
	
	
	
	public VesselAssessmentDetailLevyAction() {
		super();
		populateDropDown();
		objLocalRemote= getSBean();
	}

	/*********************************************************************
	*
	* Method Name:			populateDropDown
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the drop down list
	*
	********************************************************************/
	
	public String populateDropDown() 
	{	
		
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getSBean
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				model.vessel.master.country.ICountrySBeanGeneric
	* Purpose:				To get the instance of the session bean
	*
	********************************************************************/
	
	private IVesselAssessmentSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VesselAssessmentSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVesselAssessmentSBeanGeneric) obj;
	}
	
	/*********************************************************************
	*
	* Method Name:			execute
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse
	* Outputs:				java.lang.String
	* Purpose:				executes when no task is specified 
	*
	********************************************************************/

	@Override
	public String execute(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			formValidate
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To validate the input forms 
	*
	********************************************************************/

	@Override
	public Object formValidate(HttpServletRequest request,
			HttpServletResponse response, Object actn) {
		
		String vTask = (String) request.getParameter("task");
		
		if (vTask != null && vTask.length() > 0 && vTask.equals("okClickForLevy")) 
		{
			return validateDOD(request, response, actn, "edit");
		}
		
		
		return null;
	}
	
	private Object validateDOD(HttpServletRequest request,
			HttpServletResponse response, Object actn, String pageName) {
		
		
		boolean found = false;
		
		if (actn != null)
		{
			detailDODBean = ((VesselAssessmentDetailLevyAction) actn).getDetailDODBean();
		}
		
		
		 String set=(String)request.getSession().getAttribute("RESHOW");
	       if(set.equals("_DISABLED"))
		     ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		  else if(set.equals("_ENABLED"))
			  ControllerUtil.setPageName(request, DOD_EDIT_PAGE_NAME);
		if (found)
		{	
			try {
				
				String gridIds[]={"LEVY_DOD_GRID"};
				String ebeanClassName[]={VesselAssessmentDetailLevyEBean.class.getName()};
				
				ControllerUtil.multiEntryRefreshData(request, gridIds, ebeanClassName);
				
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ControllerUtil.setActiveTag(request, "1");
			return (Object) new Object[] { pageName, getFieldErrors() };
		} 
		else
		{
			return null;
		}
	}

	public VesselAssessmentDetailEBean getBean() {
		return bean;
	}

	public void setBean(VesselAssessmentDetailEBean bean) {
		this.bean = bean;
	}

	public VesselAssessmentDetailStageEBean getBeanStage() {
		return beanStage;
	}

	public void setBeanStage(VesselAssessmentDetailStageEBean beanStage) {
		this.beanStage = beanStage;
	}

	public VesselAssessmentDODLevyStageEBean getDetailDODBeanStage() {
		return detailDODBeanStage;
	}

	public void setDetailDODBeanStage(
			VesselAssessmentDODLevyStageEBean detailDODBeanStage) {
		this.detailDODBeanStage = detailDODBeanStage;
	}

	public VesselAssessmentDetailLevyEBean getDetailDODBean() {
		return detailDODBean;
	}

	public void setDetailDODBean(VesselAssessmentDetailLevyEBean detailDODBean) {
		this.detailDODBean = detailDODBean;
	}

	/*********************************************************************
	*
	* Method Name:			openDofD
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To open DOD page
	*
	********************************************************************/

	

	@SuppressWarnings({ "rawtypes" })
	public String openDofD(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		
		 String set=(String)request.getSession().getAttribute("RESHOW");
	       if(set.equals("_DISABLED"))
		     ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		  else if(set.equals("_ENABLED"))
			  ControllerUtil.setPageName(request, DOD_EDIT_PAGE_NAME);
			
			request.getSession().setAttribute("_OK_ENABLED_DISABLED", "disable");
			
		
		
			bean = (VesselAssessmentDetailEBean) ControllerUtil.multiEntryOpenDofD(request,
				VesselAssessmentDetailEBean.class.getName(), bean, actn, "VesselAssessmentDetail_grid_id",
				"LEVY_DOD_GRID");
		
		if(bean!=null)
		{
			if(bean.getPort_conv_flagDesc().equals("Yes"))
			{   
 
				response.sendRedirect("VesselAssessmentAction?task=openDofDParent");
			}
//			
//			if(bean.getServicekey().equals("vs.serviceType.waterSupply")||bean.getServicekey().equals("vs.serviceType.portDues")||bean.getServicekey().equals("vs.serviceType.anchorage"))
//			{
//				return "parent";
//			}
			
		}
		((VesselAssessmentDetailLevyAction) actn).setBean(bean);
		
		  set=(String)request.getSession().getAttribute("RESHOW");
	       if(set.equals("_DISABLED"))
		     ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		  else if(set.equals("_ENABLED"))
			  ControllerUtil.setPageName(request, DOD_EDIT_PAGE_NAME);
		
		if (bean.getVesselAssessmentDetailLevyEBean() == null) 
		{
			ArrayList vesselAssessmentDetailLevylist=(ArrayList)request.getSession().getAttribute("DODLIST");
			 ArrayList<VesselAssessmentDetailLevyEBean> list = new ArrayList<VesselAssessmentDetailLevyEBean>();
			for(int j=0;vesselAssessmentDetailLevylist!=null && j< vesselAssessmentDetailLevylist.size();j++)
			{
				VesselAssessmentDetailLevyEBean levyBean = (VesselAssessmentDetailLevyEBean)vesselAssessmentDetailLevylist.get(j);
				String serviceReqId = bean.getServ_req_id();
				String ratecd= bean.getRate_cd();
				if(levyBean.getServ_req_id().equals(serviceReqId) && levyBean.getRate_cd().equals(ratecd) )
				{
					       
					        list.add(levyBean);
							
			    }
			}
			ControllerUtil.setShowPageGridData(request,"LEVY_DOD_GRID",list,VesselAssessmentDetailLevyEBean.class.getName());
 			ControllerUtil.multiEntryArrangeAll("LEVY_DOD_GRID", request, list,actn);// M.E. ************************
		}

		if (bean.getVesselAssessmentDetailLevyEBean() != null) 
		{
			ArrayList sub_list = (ArrayList) ModelUtil.getArrayListFromPersistanceBag(bean.getVesselAssessmentDetailLevyEBean()
							.toArray(), VesselAssessmentDetailLevyEBean.class.getName());
			
			ControllerUtil.setShowPageGridData(request,"LEVY_DOD_GRID",bean.getVesselAssessmentDetailLevyEBean().toArray(),VesselAssessmentDetailLevyEBean.class.getName());
			
			ControllerUtil.multiEntryArrangeAll("LEVY_DOD_GRID", request,
					sub_list, actn);// M.E. ************************
		}
		return "edit";
	}
	
	/*********************************************************************
	*
	* Method Name:			okClickForLevy
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When OK button clicked on Add Page data populates in corresponding grid.
	*
	********************************************************************/	
	
	public String okClickForLevy(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		detailDODBean = ((VesselAssessmentDetailLevyAction) actn).getDetailDODBean();
		
		ControllerUtil.multiEntryAddEdit(actn, detailDODBean,"LEVY_DOD_GRID", request,
				null,null,null,null);// M.E.
		
		
		((VesselAssessmentDetailLevyAction) actn).setDetailDODBean(null);
		ControllerUtil.setActiveTag(request, "1");

		 String set=(String)request.getSession().getAttribute("RESHOW");
	       if(set.equals("_DISABLED"))
		     ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		  else if(set.equals("_ENABLED"))
			  ControllerUtil.setPageName(request, DOD_EDIT_PAGE_NAME);
		request.getSession().setAttribute("_OK_ENABLED_DISABLED", "disable");
		return "edit";
	}

	/*********************************************************************
	*
	* Method Name:			onGridClickLevy
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				When data selected from grid on Vessel Assessment DOD page
	*
	********************************************************************/

	public String onGridClickLevy(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception 
	{
		request.getSession().setAttribute("_OK_ENABLED_DISABLED", "enable");
		ControllerUtil.multiEntryGet(actn, ((VesselAssessmentDetailLevyAction) actn).getDetailDODBean(), "LEVY_DOD_GRID", "bean",
				"detailDODBean", request);// M.E.
		ControllerUtil.setActiveTag(request, "1");
		 String set=(String)request.getSession().getAttribute("RESHOW");
	       if(set.equals("_DISABLED"))
		     ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		  else if(set.equals("_ENABLED"))
			  ControllerUtil.setPageName(request, DOD_EDIT_PAGE_NAME);
		return "edit";// ME
	}
	

	
	/*********************************************************************
	*
	* Method Name:			done
	* Date of Creation:		08--2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add/edit a record in DataBase.
	*
	********************************************************************/
	
	public String done(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {

		ControllerUtil.multiEntryCloseDofD("VesselAssessmentDetail_grid_id", "LEVY_DOD_GRID",
				VesselAssessmentDetailEBean.class.getName(), VesselAssessmentDetailLevyEBean.class.getName(),
				"vesselAssessmentDetailLevyEBean", request);
		return "parent";
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	

	public String show(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		request.getSession().setAttribute("RESHOW", "_DISABLED");
		return "show";
	}
	
	/*********************************************************************
	*
	* Method Name:			reshow
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records for Re - Assessment show
	*
	********************************************************************/
	

	public String reshow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		ControllerUtil.setPageName(request, SHOW_EDIT_PAGE_NAME);
		request.getSession().setAttribute("RESHOW", "_ENABLED");
		return "show";
	}
	

}
