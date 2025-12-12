package controller.cargoOperation.transaction.gatepassLicense;


import java.util.Date;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;

import model.util.ModelUtil;

import controller.model.cargoOperation.transaction.gatepassLicense.GatepassLicenseBean;

import controller.util.HibernateUtil;

public class GatePassDAO {

	public String save(HttpServletRequest request){
		
		GatepassLicenseBean ob = (GatepassLicenseBean)HibernateUtil.getObjectFromQueryString(request,HibernateUtil.gsondt,GatepassLicenseBean.class);
		ob.setPassrate_code(ob.getPassrate_code());
		ob.setAgent_cd(ob.getAgent_cd());
		String gatepsNumber = gatePassNumber(ob);
		ob.setGatepass_no(gatepsNumber);
		ob.setCfs_no(gatepsNumber);
		ob.setGatepass_license_id(gatepsNumber);
		
		ob.setCreated_by( ((model.util.SessionInfo)request.getSession().getAttribute("sessionInfo")).getUserInfo().getUser_id() );
		ob.setCreated_on(new Date());

		/** Vehicle Banning Update for VBF added on 27.08.2013 **/
		String entryDate = ModelUtil.dateYYYYToString(ob.getCfs_date()).substring(0,10);
		String cfsDate_s = ModelUtil.dateTimeYYYYToString(ob.getCfs_date());
		
		if(ob.getPassrate_code().equalsIgnoreCase("VBF")){
			
			String sql=" select count(*) from PO_T_BANDED_VEHICLES "+
					   " where TO_DATE('"+entryDate+"','DD-MM-RRRR') between TO_DATE(banded_from_on,'DD-MM-RRRR') and nvl(TO_DATE(band_to_revoke_on,'DD-MM-RRRR'),TO_DATE(add_months(sysdate,12),'DD-MM-RRRR'))"+
					   " and upper(vehicle_no) = upper('"+ob.getVehicle_pvt_equip()+"')" +
					   " and BAND_TO_REVOKE_ON is null "+
					   " and REVOKE_REMARK is null "+
					   " and BAND_REVOKE_BY is null ";
			String cnt = HibernateUtil.getNativeInputList(sql, null);
			if(Integer.parseInt(cnt.substring(1, cnt.length()-1))>0){
				
				String sql2=" select max(DOCNO) from PO_T_BANDED_VEHICLES "+
						   " where upper(vehicle_no) = upper('"+ob.getVehicle_pvt_equip()+"')";
				String docno = HibernateUtil.getNativeInputList(sql2, null);
				
				String sql3=" update PO_T_BANDED_VEHICLES "+
						   " set CFS_NO = '"+ob.getGatepass_no()+"', REVOKE_REMARK = '"+ob.getGatepass_no()+"', " +
						   " BAND_TO_REVOKE_ON = to_date('"+cfsDate_s+"','DD-MM-RRRR HH24:MI'), BAND_REVOKE_BY = '"+ob.getCreated_by()+"' , "+
						   " MODIFIED_BY = '"+ob.getCreated_by()+"' , MODIFIED_ON = sysdate "+
						   " where DOCNO = '"+docno.substring(2, docno.length()-2)+"' ";
				HibernateUtil.executeSQL(sql3, null);
			}
		}
		/** end of addition on 27-08-2013 **/
		
		HibernateUtil.savePojo(ob);
		return gatepsNumber;
	}
	
	
	public String gatePassNumber(GatepassLicenseBean gateBean)
	{
		String locParam = "";
		String loc = gateBean.getLocation();
		if(loc.equalsIgnoreCase("GG"))locParam="PAS";
		if(loc.equalsIgnoreCase("CP"))locParam="CHK";
		if(loc.equalsIgnoreCase("CT"))locParam="CON";
		if(loc.equalsIgnoreCase("VP"))locParam="VPS";
		if(loc.equalsIgnoreCase("ZB"))locParam="ZNB";
		String sql="SELECT GN_TRAN_PRIMARY_KEY_GEN_FN('"+locParam+"','PO_T_GATEPASS_LICENSE_CR','GATEPASS_NO',6,sysdate) FROM DUAL";
		String p = HibernateUtil.getNativeInputList(sql, null);
		return p.substring(2,18);
	}	
	
	
	public String getRateLOV(HttpServletRequest request){
		
		String headings = "Rate Description,350,Period,90,Rate,60,In/Out,90,Category,90";
		String sql = 
		"select v.pass_description,v.pass_period_desc,v.pass_rate,v.in_out_desc,v.category_desc,\n"+
		"v.pass_period,v.rate_code,v.in_out,v.category_cd\n"+
		"from GatepassRateViewBean v";
		return HibernateUtil.getLOV(sql, headings);
	}
	
	public String getAgentLOV(HttpServletRequest request){
		
		ServletContext context = request.getSession().getServletContext();
		String str = (String)context.getAttribute("AGENT_LOV");
		if(str!=null)return str;
		
		String headings = "Agent Name,350,Agent Code,100,Agent Category,100";
		String sql = 
		"select distinct b.agentBankDetailsBeanPK.agent.agent_nm, b.agentBankDetailsBeanPK.agent.party_cd, b.agent_category\n"+
		"from AgentBankDetailsBean b\n"+
		"order by b.agentBankDetailsBeanPK.agent.agent_nm";
		//sql = "select distinct ah.agent_nm, ah.party_cd, ab.agent_category from PO_MD_AGENT_BANK ab, PO_MH_AGENT ah where ah.party_cd=ab.party_cd order by  ah.agent_nm";
		str = HibernateUtil.getLOV(sql, headings);
		context.setAttribute("AGENT_LOV", str);
		return HibernateUtil.getLOV(sql, headings);
	}


	public String getPortLOV(HttpServletRequest request){
		
		ServletContext context = request.getSession().getServletContext();
		String str = (String)context.getAttribute("PORT_LOV");
		if(str!=null)return str;
		String headings = "Port Name,350";
		String sql = 
		//"SELECT P.PORT_NM,P.PORT_CD FROM VS_M_PORT P";
		"select portbean.port_nm,portbean.port_cd from PortBean as portbean";
		str = HibernateUtil.getLOV(sql, headings);
		context.setAttribute("PORT_LOV", str);
		return str;
	}
	
	public String getServiceTaxDetails(HttpServletRequest request){
		
		String sql = 
		"select\n"+
		"(select decode(sum(to_number(pval)),'','0',sum(to_number(pval))) from TC_GN_M_SYSTEMPARAMS  where pkey = 'eq.ass.onlyservicetax') only_service_tax,\n"+
		"(select decode(sum(to_number(pval)),'','0',sum(to_number(pval))) from TC_GN_M_SYSTEMPARAMS  where pkey = 'eq.ass.edu_cess_on_st') edu_cess_st,\n"+
		"(select decode(sum(to_number(pval)),'','0',sum(to_number(pval))) from TC_GN_M_SYSTEMPARAMS  where pkey = 'eq.ass.higher_edu_cess_on_st') higher_edu_cess_st,\n"+
		"(select decode(sum(to_number(pval)),'','0',sum(to_number(pval))) from TC_GN_M_SYSTEMPARAMS  where pkey = 'eq.tdsVal') tds_pct\n"+
		"from dual";
		String rtn = HibernateUtil.getNativeInputList(sql, null);
		System.out.println(rtn);
		return rtn;
	}

}
