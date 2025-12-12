package controller.containerOperations.transaction.containerGateOut;

import java.util.Date;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;

import controller.model.containerOperations.transaction.containerGateIn.ContainerGateInBean;

import controller.util.HibernateUtil;

public class ContainerGateOutDAO {

	public String save(HttpServletRequest request){
		
		String chk_sql = "SELECT PO_PROCESS_PKG.PO_VALIDATE_VEHICLE_NO(:1)||PO_PROCESS_PKG.PO_VALIDATE_CONT_NO(:2) VAL FROM DUAL";
		
		ContainerGateInBean ob = (ContainerGateInBean)HibernateUtil.getObjectFromQueryString(request,HibernateUtil.gsondt,ContainerGateInBean.class);

		String chk_str = HibernateUtil.getNativeInputList(chk_sql, ob.getVehicle_no() + "##" + ob.getContainer_no());
		String err_str = "";
		//if(chk_str.charAt(2)=='0')err_str += "* Invalid Vehicle No Format";
		if(chk_str.charAt(3)=='0')err_str += "* Invalid Container No Format";
		if(err_str.length()>0)return "ERROR:" + err_str;

		String chitno = getChitNumber();
		ob.setChit_no(chitno);
		
		ob.setReffer_cont_flg("N");
		ob.setPort_out_through("G");
		ob.setIn_port_status("N");
		ob.setDel_flag("N");
		ob.setGate_out_date_time(new Date());
		
		ob.setCreated_by( ((model.util.SessionInfo)request.getSession().getAttribute("sessionInfo")).getUserInfo().getUser_id() );
		ob.setCreated_on(new Date());
		
		HibernateUtil.savePojo(ob);
		return chitno;
	}
	
	
	public String getChitNumber()
	{
		String sql="SELECT CT_PROCESS_PKG.GN_CHIT_CODE_GEN_VW_FN ('GO', 'CT_CHIT_NO_VW','CHIT_NO',6,SYSDATE) FROM DUAL";
		String p = HibernateUtil.getNativeInputList(sql, null);
		return p.substring(2,14);
	}	
	
	
	
	public String getCHAgentLOV(HttpServletRequest request){
		
		ServletContext context = request.getSession().getServletContext();
		String str = (String)context.getAttribute("CH_AGENT_LOV");
		if(str!=null)return str;
		String headings = "CH Agent Name,250,CH Agent Code,100";
		String sql = 
		"SELECT AGENT_NM,PARTY_CD FROM PO_MH_AGENT WHERE DEL_FLAG = 'N' ORDER BY AGENT_NM";
		str = HibernateUtil.getLOV(sql, headings);
		context.setAttribute("CH_AGENT_LOV", str);
		return HibernateUtil.getLOV(sql, headings);
	}


	public String getPortLOV(HttpServletRequest request){
		
		ServletContext context = request.getSession().getServletContext();
		String str = (String)context.getAttribute("TRANS_PORT_LOV");
		if(str!=null)return str;
		String headings = "Port Name,350";
		String sql = 
		"SELECT P.PORT_NM,P.MAN_PORT_CD FROM VS_M_PORT P WHERE P.DEL_FLAG='N' ORDER BY PORT_NM ASC";
		str = HibernateUtil.getLOV(sql, headings);
		context.setAttribute("TRANS_PORT_LOV", str);
		return str;
	}
	
	public String getShipperLOV(HttpServletRequest request){
		
		ServletContext context = request.getSession().getServletContext();
		String str = (String)context.getAttribute("SHIPPER_LOV");
		if(str!=null)return str;
		String headings = "Location Name,350";
		String sql = 
		"SELECT S.CONSIGN_NAME,S.CONSIGNEE_CODE FROM PO_M_CONSIGNEE_EXPORT S WHERE S.ACTIVE_FLAG='Y'  ORDER BY S.CONSIGN_NAME ASC";
		str = HibernateUtil.getLOV(sql, headings);
		context.setAttribute("SHIPPER_LOV", str);
		return str;
	}

	public String getCargoLOV(HttpServletRequest request){
		
		ServletContext context = request.getSession().getServletContext();
		String str = (String)context.getAttribute("CARGO_LOV");
		if(str!=null)return str;
		String headings = "Cargo Name,350";
		String sql = 
		"SELECT CARGO_CD_DESC,CARGO_CD FROM VS_M_CARGOMST WHERE DEL_FLAG = 'N' ORDER BY CARGO_CD_DESC";
		str = HibernateUtil.getLOV(sql, headings);
		context.setAttribute("CARGO_LOV", str);
		return str;
	}
	
	public String getLocationLOV(HttpServletRequest request){
		
		String headings = "Location Name,350";
		String sql = 
		"SELECT LOC.LOCATION_NAME,LOC.LOCATION_CD FROM VS_MH_LOCMASTER LOC WHERE LOC.DEL_FLAG='N' AND LOCATION_CD BETWEEN 'LOC/30'AND 'LOC/39' ORDER BY LOCATION_NAME ASC";
		return HibernateUtil.getLOV(sql, headings);
	}

	public String getVesselLOV(HttpServletRequest request){
		
		String headings = "Vessel Name,350,Vessel No,100,Voyage No,100";
		String sql = 
		"SELECT VSL.VESSEL_NAME,VSL.VESSEL_NO,VSL.VOYAGE_NUMBER FROM VS_VSINFO_VW VSL WHERE UPPER(VSL.VESSEL_NAME) LIKE UPPER(:1) ORDER BY VESSEL_NO DESC";
		return HibernateUtil.getLOV(sql, headings,new String[]{request.getParameter("LikeParam")==null?"%":request.getParameter("LikeParam")+"%"});
		
	}

	public String getLinerLOV(HttpServletRequest request){
		
		String headings = "Liner Name,350,Liner Code,100";
		String sql = 
		"SELECT A.AGENT_NM,A.PARTY_CD FROM PO_MH_AGENT A, PO_MD_AGENT_BANK B WHERE A.PARTY_CD = B.PARTY_CD AND A.DEL_FLAG = 'N' AND B.AGENT_CATEGORY = 'LN' ORDER BY A.PARTY_CD";
		return HibernateUtil.getLOV(sql, headings);
	}


}
