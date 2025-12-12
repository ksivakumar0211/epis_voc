package controller.general.reports.GN060_TDS_Report;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.agent.master.registration.AgentRegistrationEBean;
import model.general.report.GN068_TDS_Report.IGN068TDSReportSBeanGeneric;
import controller.common.pageControl.CntCombo;
import controller.util.CommonActionHandler;
import controller.util.ControllerUtil;

public class TDS_ReportRptAction extends CommonActionHandler {

    //IVS116SBeanGeneric objLocalRemote = null;
    private static final long serialVersionUID = 1L;
    
    IGN068TDSReportSBeanGeneric objLocalRemote = null;
    
    private static final String REPORT_PAGE_NAME = "Reports.General.TDS Report";
    
    private ArrayList<CntCombo>marineTraffic,agentVessel;
    
    public TDS_ReportRptAction()  // Default Constructor
    {
        super();        
        objLocalRemote = getSBean();
        populateDropDown(); 
        
    }
        
    public String populateDropDown() 
    {    
        agentVessel = new ArrayList<CntCombo>();
        agentVessel.add(new CntCombo("Agent", "Agent"));
        agentVessel.add(new CntCombo("Vessel", "Vessel"));
        
        marineTraffic = new ArrayList<CntCombo>();
        marineTraffic.add(new CntCombo("Traffic", "Traffic"));
        marineTraffic.add(new CntCombo("Marine", "Marine"));
        marineTraffic.add(new CntCombo("Rental", "Rental"));
        
        return null;
    }
    public ArrayList<CntCombo> getMarineTraffic() {
		return marineTraffic;
	}

	public void setMarineTraffic(ArrayList<CntCombo> marineTraffic) {
		this.marineTraffic = marineTraffic;
	}

	public ArrayList<CntCombo> getAgentVessel() {
		return agentVessel;
	}

	public void setAgentVessel(ArrayList<CntCombo> agentVessel) {
		this.agentVessel = agentVessel;
	}

	/*********************************************************************
    *
    * Method Name:            report
    * Date of Creation:        21-Aug-2013
    * Author Name:            Data Core India Pvt. Ltd.
    * Inputs Params:        javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
    * Outputs:                java.lang.String
    * Purpose:                To display the add page.
    *
    ********************************************************************/
    
    public String report(HttpServletRequest request, HttpServletResponse response,
            Object actn) throws Exception {
       
        ControllerUtil.setPageName(request, REPORT_PAGE_NAME);
        return "report";
    }

    /*********************************************************************
    *
    * Method Name:            getSBean
    * Date of Creation:        21-Aug-2013
    * Author Name:            Data Core India Pvt. Ltd.
    * Inputs Params:        N/A
    * Outputs:                model.util.IGenericSBean.ICH022SBeanGeneric
    * Purpose:                To get the instance of the session bean
    *
    ********************************************************************/
    
    private IGN068TDSReportSBeanGeneric getSBean() {
        Object obj = null;
        try {
            obj = ControllerUtil.getGenericSessionBean("GN068TDSReportSBean");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return (IGN068TDSReportSBeanGeneric) obj;
    }
    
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
    
    /*********************************************************************
    *
    * Method Name:            lookupAgent
    * Date of Creation:        17-DEC-2012
    * Author Name:            Data Core India Pvt. Ltd.
    * Inputs Params:        javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
    * Outputs:                java.lang.String
    * Purpose:                To display the Employee lookup table.
    *
    ********************************************************************/
    
    @SuppressWarnings("unchecked")
	public String lookupAgent(HttpServletRequest request,
            HttpServletResponse response, Object actn) throws Exception {
        
       
        ArrayList<Object> ret = (ArrayList<Object>) objLocalRemote.populateAgentLookup(null);

        if (ret != null)
            try {
                ControllerUtil.setLookupResult(request, response, ret, AgentRegistrationEBean.class.getName());
            } catch (Exception e) {
                e.printStackTrace();
            }
        return "lookup"; // Forward name
    }
    
    
    
}
