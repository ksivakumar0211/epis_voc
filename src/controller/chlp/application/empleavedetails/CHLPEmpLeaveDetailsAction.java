package controller.chlp.application.empleavedetails;

import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;
import java.util.ArrayList;
import java.util.Date;
import java.util.StringTokenizer;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.chlp.application.agentIndent.CHLPAgentIndentHeaderEBean;
import model.chlp.application.empleavedetails.CHLPEmpLeaveDetailsEBean;
import model.chlp.application.empleavedetails.CHLPEmpLeaveDetailsPK;
import model.chlp.application.empleavedetails.ICHLPEmpLeaveDetailsSBeanGeneric;
import model.chlp.master.employee.CHLPEmployeeEBean;
import model.chlp.master.leave.CHLPLeaveEBean;
import model.systemAdministration.master.user.UserEBean;
import model.util.ModelUtil;
import model.util.SessionInfo;

public class CHLPEmpLeaveDetailsAction extends CommonActionHandler
{
  private static final long serialVersionUID = -5947589681889929489L;
  private static final String SHOW_PAGE_NAME="CHD-Call Point Operation.Application.Employee Leave Details.Show";
  
  ICHLPEmpLeaveDetailsSBeanGeneric objLocalRemote = null;
  private ArrayList<CntCombo> actDeactFlagDesc;
  private ArrayList<CntCombo> isApprovedDesc;
  private CHLPEmpLeaveDetailsEBean bean;

  public CHLPEmpLeaveDetailsAction()
  {
    populateDropDown();
    this.objLocalRemote = getSBean();
  }

  public String populateDropDown()
  {
    this.actDeactFlagDesc = new ArrayList();
    this.isApprovedDesc = new ArrayList();

    this.actDeactFlagDesc.add(new CntCombo("N", "Yes"));
    this.actDeactFlagDesc.add(new CntCombo("Y", "No"));

    this.isApprovedDesc.add(new CntCombo("N", "No"));
    this.isApprovedDesc.add(new CntCombo("Y", "Yes"));

    return null;
  }

  private ICHLPEmpLeaveDetailsSBeanGeneric getSBean()
  {
    Object obj = null;
    try {
      obj = ControllerUtil.getGenericSessionBean("CHLPEmpLeaveDetailsSBean");
    } catch (Exception e) {
      e.printStackTrace();
    }
    return (ICHLPEmpLeaveDetailsSBeanGeneric)obj;
  }

  public String show(HttpServletRequest request, HttpServletResponse response, Object actn)
    throws Exception
  {
//    SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
//
//    String[] obArry = { 
//      sesInfo.getUserInfo().getUser_id() };
//
//    ArrayList ret = (ArrayList)this.objLocalRemote.show(obArry[0]);
//
//    if (ret != null) {
//      ControllerUtil.setShowPageGridData(request, null, ret, CHLPEmpLeaveDetailsEBean.class.getName());
//    }
    ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
    return "show";
  }

  public String add(HttpServletRequest request, HttpServletResponse response, Object actn)
    throws Exception
  {
    showForAdd(request, response);
    ControllerUtil.setPageName(request, "Chlp.Application.Employee Leave Details.Add");
    return "add";
  }

  public ArrayList<CntCombo> getActDeactFlagDesc()
  {
    return this.actDeactFlagDesc;
  }

  public void setActDeactFlagDesc(ArrayList<CntCombo> actDeactFlagDesc)
  {
    this.actDeactFlagDesc = actDeactFlagDesc;
  }

  public ArrayList<CntCombo> getIsApprovedDesc()
  {
    return this.isApprovedDesc;
  }

  public void setIsApprovedDesc(ArrayList<CntCombo> isApprovedDesc)
  {
    this.isApprovedDesc = isApprovedDesc;
  }

  public CHLPEmpLeaveDetailsEBean getBean()
  {
    return this.bean;
  }

  public void setBean(CHLPEmpLeaveDetailsEBean bean)
  {
    this.bean = bean;
  }

  public String addSave(HttpServletRequest request, HttpServletResponse response, Object actn)
    throws Exception
  {
    if (actn != null) {
      this.bean = ((CHLPEmpLeaveDetailsAction)actn).getBean();
    }

    SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
    String[] obArry = { 
      sesInfo.getUserInfo().getUser_id() };

    ControllerUtil.setAuditInfo(request, this.bean);

    this.bean.setCreated_by(obArry[0]);
    this.bean.setCreated_on(new Date());
    this.bean.setZone_id("ZONE/2");

    Object ret = this.objLocalRemote.add(this.bean);

    if (((String[])ret)[0].equals("duplicate"))
    {
      ControllerUtil.setPageSuccessMessage(request, 
        "The specified Employee Leave Details already exists with Employee Roll, Leave and Leave From Date : " + ((Object[])ret)[1]);
    } else if (((String[])ret)[0].equals("success"))
      ControllerUtil.setPageSuccessMessage(request, 
        "Employee Leave Details Added Successfully");
    else {
      ControllerUtil.setPageErrorMessage(request, "Error:" + 
        ((Object[])ret)[1]);
    }

    ((CHLPEmpLeaveDetailsAction)actn).setBean(null);

    ControllerUtil.setPageName(request, "Chlp.Application.Employee Leave Details.Add");

    showForAdd(request, response);

    return "add";
  }

  public String edit(HttpServletRequest request, HttpServletResponse response, Object actn)
    throws Exception
  {
    String strPKs = request.getParameter("pk");
    StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
    String[] pkValArry = new String[stPkValues.countTokens()];
    if (pkValArry.length > 0)
    {
      int i = 0;
      while (stPkValues.hasMoreTokens())
        pkValArry[(i++)] = stPkValues.nextToken();
    }
    String act_date_s = getActualDate(pkValArry[2].substring(0, 10));

    CHLPEmpLeaveDetailsEBean ret = (CHLPEmpLeaveDetailsEBean)this.objLocalRemote.getByPK(new CHLPEmpLeaveDetailsPK(pkValArry[0], pkValArry[1], ModelUtil.stringToDate(act_date_s)));

    if (actn != null)
    {
      ((CHLPEmpLeaveDetailsAction)actn).setBean(ret);
    }
    ControllerUtil.setPageName(request, "Chlp.Application.Employee Leave Details.Edit");
    return "edit";
  }

  public String editSave(HttpServletRequest request, HttpServletResponse response, Object actn)
    throws Exception
  {
    if (actn != null) {
      this.bean = ((CHLPEmpLeaveDetailsAction)actn).getBean();
    }

    SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
    String[] obArry = { 
      sesInfo.getUserInfo().getUser_id() };

    ControllerUtil.setAuditInfo(request, this.bean);

    this.bean.setCreated_by(obArry[0]);
    this.bean.setZone_id("ZONE/2");
    CHLPEmpLeaveDetailsEBean oldBean = (CHLPEmpLeaveDetailsEBean)this.objLocalRemote.getByPK(new CHLPEmpLeaveDetailsPK(this.bean.getEmployee_roll(), this.bean.getLeave_id(), this.bean.getLeave_from_date()));
    ControllerUtil.refheshAuditInfo(request, this.bean, oldBean);

    Object ret = this.objLocalRemote.edit(this.bean);

    if (((String[])ret)[0].equals("success"))
    {
      ControllerUtil.setPageSuccessMessage(request, 
        "Employee Leave Details Modified Successfully");
    }
    else
    {
      ControllerUtil.setPageErrorMessage(request, "Error:" + 
        ((Object[])ret)[1]);
    }

    return show(request, response, actn);
  }

  public String delete(HttpServletRequest request, HttpServletResponse response, Object actn)
    throws Exception
  {
    String strPKs = request.getParameter("pk");
    StringTokenizer stPkValues = new StringTokenizer(strPKs, ",");
    String[] pkValArry = new String[stPkValues.countTokens()];
    if (pkValArry.length > 0)
    {
      int i = 0;
      while (stPkValues.hasMoreTokens()) {
        pkValArry[(i++)] = stPkValues.nextToken();
      }
    }
    String act_date_s = getActualDate(pkValArry[2].substring(0, 10));
    CHLPEmpLeaveDetailsEBean ob = (CHLPEmpLeaveDetailsEBean)this.objLocalRemote.getByPK(new CHLPEmpLeaveDetailsPK(pkValArry[0], pkValArry[1], ModelUtil.stringToDate(act_date_s)));

    Object ret = this.objLocalRemote.delete(ob);
    if (ret == null)
      ControllerUtil.setPageSuccessMessage(request, 
        "Employee Leave Details Deleted Successfully");
    else {
      ControllerUtil.setPageErrorMessage(request, "Error:" + 
        ((Object[])ret)[1]);
    }
    return show(request, response, actn);
  }

  public String lookupEmpNumber(HttpServletRequest request, HttpServletResponse response, Object actn)
    throws Exception
  {
    ArrayList ret = (ArrayList)this.objLocalRemote.populateEmpNumberLookup();
    if (ret != null)
      try {
        ControllerUtil.setLookupResult(request, response, ret, 
          CHLPEmployeeEBean.class.getName());
      } catch (Exception e) {
        e.printStackTrace();
      }
    return "lookup";
  }

  public String lookupLeaveDescription(HttpServletRequest request, HttpServletResponse response, Object actn)
    throws Exception
  {
    ArrayList ret = (ArrayList)this.objLocalRemote.populateLeaveDescLookup();
    if (ret != null)
      try {
        ControllerUtil.setLookupResult(request, response, ret, 
          CHLPLeaveEBean.class.getName());
      } catch (Exception e) {
        e.printStackTrace();
      }
    return "lookup";
  }

  private String showForAdd(HttpServletRequest request, HttpServletResponse response)
    throws Exception
  {
    SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
    Object[] user = { sesInfo.getUserInfo().getUser_id(), 
      sesInfo.getUserInfo().getLastLoginDate(), 
      "ZONE/2" };

    ArrayList ret = (ArrayList)this.objLocalRemote.showForAdd(user);

    if (ret != null) {
      ControllerUtil.setShowPageGridData(request, null, ret, CHLPEmpLeaveDetailsEBean.class.getName());
    }
    return "add";
  }

  public String execute(HttpServletRequest request, HttpServletResponse response)
    throws Exception
  {
    return null;
  }

  public Object formValidate(HttpServletRequest request, HttpServletResponse response, Object actn)
  {
    String vTask = request.getParameter("task");

    if ((vTask != null) && (vTask.length() > 0) && (vTask.equals("addSave")))
    {
      return validateAddEdit(request, response, actn, "add");
    }

    if ((vTask != null) && (vTask.length() > 0) && (vTask.equals("editSave")))
    {
      return validateAddEdit(request, response, actn, "edit");
    }

    return null;
  }

  private Object validateAddEdit(HttpServletRequest request, HttpServletResponse response, Object actn, String pageName)
  {
    boolean found = false;
    if (actn != null)
    {
      this.bean = ((CHLPEmpLeaveDetailsAction)actn).getBean();
    }
    if (this.bean != null)
    {
      if ((this.bean.getEmployee_roll() == null) || (this.bean.getEmployee_roll().length() <= 0)) {
        addFieldError("bean.employee_roll", "Employee Number is required.");
        found = true;
      }

      if ((this.bean.getLeave_description() == null) || (this.bean.getLeave_description().length() <= 0)) {
        addFieldError("bean.leave_description", "Leave Description is required.");
        found = true;
      }

      String currDate_s = ModelUtil.dateYYYYToString(new Date());
      Date currDate = ModelUtil.stringToDateYYYY(currDate_s.substring(0, 10));
      if ((this.bean.getLeave_from_date_s() == null) || (this.bean.getLeave_from_date_s().equalsIgnoreCase("")) || (this.bean.getLeave_from_date_s().length() <= 0)) {
        addFieldError("bean.leave_from_date_s", "Leave From Date is required.");
        found = true;
      } else if (this.bean.getLeave_from_date().before(currDate)) {
        addFieldError("bean.leave_from_date_s", "Leave From Date should not be before than Current Date.");
        found = true;
      }

      if (((this.bean.getLeave_to_date() != null) || (!this.bean.getLeave_to_date_s().equalsIgnoreCase("")) || (this.bean.getLeave_to_date_s().length() > 0)) && 
        (this.bean.getLeave_to_date().before(this.bean.getLeave_from_date()))) {
        addFieldError("bean.leave_to_date_s", "Leave To Date should be after than Leave From Date.");
        found = true;
      }

    }

    if (found)
    {
      try {
        showForAdd(request, response);
      }
      catch (Exception e) {
        e.printStackTrace();
      }
      return new Object[] { pageName, getFieldErrors() };
    }

    return null;
  }

  public String getActualDate(String date_s)
  {
    String year_s = date_s.substring(0, date_s.indexOf('-'));
    String month_s = date_s.substring(date_s.indexOf('-') + 1, date_s.lastIndexOf('-'));
    String day_s = date_s.substring(date_s.lastIndexOf('-') + 1);
    StringBuilder act_date_s = new StringBuilder();

    act_date_s = act_date_s.append(day_s);
    act_date_s = act_date_s.append("-");
    act_date_s = act_date_s.append(month_s);
    act_date_s = act_date_s.append("-");
    act_date_s = act_date_s.append(year_s);

    return act_date_s.toString();
  }
  
  /*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				Show records in show page
	*
	********************************************************************/
	
	@SuppressWarnings("rawtypes")
	public String filteredShow(HttpServletRequest request,
			HttpServletResponse response, Object actn) throws Exception {
		
		String employeeRoll= request.getParameter("employee_roll_rs");
		String fromDate= request.getParameter("leave_from_date_s_rs");
		String toDate= request.getParameter("leave_to_date_s_rs");
		String approved=request.getParameter("isApprovedDesc_rs");
		
		
		SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
		
		String[] obArry = {
				employeeRoll,
				fromDate,
				toDate,
				approved,
				sesInfo.getUserInfo().getUser_id(),
				sesInfo.getUserInfo().getAgent_cd(),
				sesInfo.getUserInfo().getSelectedZoneID(),
				sesInfo.getUserInfo().getExt_int_flag()
				  };
	
		
		ArrayList ret = (ArrayList) objLocalRemote.filteredShow(obArry);

		if (ret != null) {
			ControllerUtil.setShowPageGridData(request,null,ret,CHLPEmpLeaveDetailsEBean.class.getName());
		}
		ControllerUtil.setPageName(request, SHOW_PAGE_NAME);
		return "show"; // Forward name
	}
}