package controller.vessel.transaction.vesselEndorsement;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.ModelUtil;

import model.vessel.transaction.vesselEndorsement.IVesselEndorsementSBeanGeneric;
import model.vessel.transaction.vesselEndorsement.VesselEndorsementDetaiLevyEBean;
import model.vessel.transaction.vesselEndorsement.VesselEndorsementDetailEBean;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;


public class VesselEndorsementDetailLevyAction extends CommonActionHandler{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	IVesselEndorsementSBeanGeneric objLocalRemote = null;
	
	private VesselEndorsementDetailEBean bean;
	private VesselEndorsementDetaiLevyEBean detailDODBean;
	private static final String  DOD_PAGE_NAME="Vessel.Transaction.Vessel Endorsement.Vessel Endorsement Detail.Vessel Endorsement Levy Detail";
	private static final String SHOW_PAGE_NAME="Vessel.Transaction.Vessel Endorsement.Show";
	
	
	
	
	public VesselEndorsementDetailEBean getBean() {
		return bean;
	}

	public void setBean(VesselEndorsementDetailEBean bean) {
		this.bean = bean;
	}

	public VesselEndorsementDetaiLevyEBean getDetailDODBean() {
		return detailDODBean;
	}

	public void setDetailDODBean(VesselEndorsementDetaiLevyEBean detailDODBean) {
		this.detailDODBean = detailDODBean;
	}

	public VesselEndorsementDetailLevyAction() {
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
	
	private IVesselEndorsementSBeanGeneric getSBean() {
		Object obj = null;
		try {
			obj = ControllerUtil.getGenericSessionBean("VesselEndorsementSBean");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (IVesselEndorsementSBeanGeneric) obj;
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
			detailDODBean = ((VesselEndorsementDetailLevyAction) actn).getDetailDODBean();
		}
	
		     ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		 
		if (found)
		{	
			try {
				
				String gridIds[]={"LEVY_DOD_GRID"};
				String ebeanClassName[]={VesselEndorsementDetaiLevyEBean.class.getName()};
				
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
		
		
		     ControllerUtil.setPageName(request, DOD_PAGE_NAME);
			
			request.getSession().setAttribute("_OK_ENABLED_DISABLED", "disable");
			
		
		
		bean = (VesselEndorsementDetailEBean) ControllerUtil.multiEntryOpenDofD(request,
				VesselEndorsementDetailEBean.class.getName(), bean, actn, "VesselEndorsementDetail_grid_id",
				"LEVY_DOD_GRID");
		
		if(bean!=null)
		{
			if(bean.getPort_conv_flagDesc().equals("Yes"))
			{   
 
				response.sendRedirect("VesselEndorsementAction?task=openDofDParent");
			}
//			
//			if(bean.getServicekey().equals("vs.serviceType.waterSupply")||bean.getServicekey().equals("vs.serviceType.portDues")||bean.getServicekey().equals("vs.serviceType.anchorage"))
//			{
//				return "parent";
//			}
			
		}
		((VesselEndorsementDetailLevyAction) actn).setBean(bean);
		
		
		     ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		
		
		if (bean.getVesselEndorsementDetaiLevyEBean() == null) 
		{
			ArrayList<VesselEndorsementDetaiLevyEBean> list = new ArrayList<VesselEndorsementDetaiLevyEBean>();
			ArrayList vesselEndorsementDetailLevylist=(ArrayList)request.getSession().getAttribute("DODENDRLIST");
			for(int j=0;vesselEndorsementDetailLevylist!=null && j< vesselEndorsementDetailLevylist.size();j++)
			{
				VesselEndorsementDetaiLevyEBean levyBean = (VesselEndorsementDetaiLevyEBean)vesselEndorsementDetailLevylist.get(j);
				String serviceReqId = bean.getActual_serv_id();
				String ratecd= bean.getRate_cd();
				if(levyBean.getActual_serv_id().equals(serviceReqId) && levyBean.getRate_cd().equals(ratecd) )
				{
					       
					        list.add(levyBean);
							
			    }
			}
			ControllerUtil.setShowPageGridData(request,"LEVY_DOD_GRID",list,VesselEndorsementDetaiLevyEBean.class.getName());
 			ControllerUtil.multiEntryArrangeAll("LEVY_DOD_GRID", request, list,actn);// M.E. ************************
		}

		if (bean.getVesselEndorsementDetaiLevyEBean() != null) 
		{
			ArrayList sub_list = (ArrayList) ModelUtil.getArrayListFromPersistanceBag(bean.getVesselEndorsementDetaiLevyEBean()
							.toArray(), VesselEndorsementDetaiLevyEBean.class.getName());
			
			ControllerUtil.setShowPageGridData(request,"LEVY_DOD_GRID",bean.getVesselEndorsementDetaiLevyEBean().toArray(),VesselEndorsementDetaiLevyEBean.class.getName());
			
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
		detailDODBean = ((VesselEndorsementDetailLevyAction) actn).getDetailDODBean();
		
		ControllerUtil.multiEntryAddEdit(actn, detailDODBean,"LEVY_DOD_GRID", request,
				null,null,null,null);// M.E.
		
		
		((VesselEndorsementDetailLevyAction) actn).setDetailDODBean(null);
		ControllerUtil.setActiveTag(request, "1");
	
		     ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		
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
		ControllerUtil.multiEntryGet(actn, ((VesselEndorsementDetailLevyAction) actn).getDetailDODBean(), "LEVY_DOD_GRID", "bean",
				"detailDODBean", request);// M.E.
		ControllerUtil.setActiveTag(request, "1");
		 
		     ControllerUtil.setPageName(request, DOD_PAGE_NAME);
		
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

		ControllerUtil.multiEntryCloseDofD("VesselEndorsementDetail_grid_id", "LEVY_DOD_GRID",
				VesselEndorsementDetailEBean.class.getName(), VesselEndorsementDetaiLevyEBean.class.getName(),
				"vesselEndorsementDetaiLevyEBean", request);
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
		return "show";
	}
	
	

}
