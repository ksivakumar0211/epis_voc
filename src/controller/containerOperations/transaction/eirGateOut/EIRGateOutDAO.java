package controller.containerOperations.transaction.eirGateOut;


import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;

import controller.model.containerOperations.transaction.containerGateIn.ContainerGateInBean;

import controller.util.HibernateUtil;
import controller.util.PageConfig;

public class EIRGateOutDAO {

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
		ob.setPort_in_through("G");
		ob.setIn_port_status("Y");
		ob.setDel_flag("N");
		ob.setRent_id(getRent_idFromContainerIn(ob));
		ob.setGate_in_date_time(new Date());
		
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
	
	public String getRent_idFromContainerIn(ContainerGateInBean bean){
		String rent_id = "";
		String movement = "I";
		if(bean.getImp_exp_trns().equals("T")){
			movement ="T";
		}
		//take permission to change the order
		
		//Added for Above 40 rent size
		String contSize = bean.getContainer_size();
		if(bean.getContainer_size().equals("Above 40")){
			contSize = "45" ;
		}
		//Added for Above 40 rent size
		rent_id = contSize  //bean.getContainer_size()
				+ bean.getForeign_coastal_flag() 
				+ movement
				+ bean.getSecurity_wall();
		return "RC" + rent_id;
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
		return str;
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

	public String getEirLOV(HttpServletRequest request){
		String headings = "EIR,150";
		String sql = "SELECT EIR,EIR DUMMY FROM CT_T_CONT_IN_PORT_AREA_EIR WHERE IMP_EXP_TRNS='I' AND CHIT_NO IS NULL AND UPPER(EIR) LIKE UPPER(:1) ORDER BY EIR";
		return HibernateUtil.getLOV(sql, headings,new String[]{request.getParameter("LikeParam")==null?"%":request.getParameter("LikeParam")+"%"});
	}
	

	public String eirDetail(HttpServletRequest request){

		String sql = 
		"SELECT T.EIR,T.CHIT_NO,T.VEHICLE_NO,T.IMP_EXP_TRNS,T.FROM_LOC_ID,LF.LOCATION_NAME LOC_FROM,T.TO_LOC_ID,LT.LOCATION_NAME LOC_TO,A.PARTY_CD,A.AGENT_NM,T.SICAL_VESSEL_NAME,T.VESSEL_NO,T.SICAL_VOYAGE_NO,\n" +
		"T.SHIPPER,T.TRN_SHP_PORT,P.PORT_NM,T.SECURITY_WALL,T.GATE_OUT_THROUGH,T.CONTAINER_NO,LOADING_STATUS,CONTAINER_SIZE,CARGO_CODE,\n" + 
		"T.BAGS,T.quantity,T.SAP_LINE_CD,L.SICAL_LINE_NAME, T.ICD_CFS_FSC_NONE,T.HAZARDOUS,T.CUSTOMS_EXAMINATIONS,T.SHUT_OUT, TO_CHAR(T.GATE_OUT_DATE_TIME,'DD-MM-RRRR HH24:MI:SS') GATE_OUT_DATE_TIME\n" + 
		"FROM CT_T_CONT_IN_PORT_AREA_EIR T,VS_MH_LOCMASTER LF,VS_MH_LOCMASTER LT,VS_M_PORT P,CT_M_SICAL_PORT_AGENT_MAP_BKP L, PO_MH_AGENT A\n" + 
		"WHERE T.IMP_EXP_TRNS='I' AND T.FROM_LOC_ID=LF.LOCATION_CD AND T.TO_LOC_ID=LT.LOCATION_CD AND T.TRN_SHP_PORT=P.MAN_PORT_CD(+) AND T.SAP_LINE_CD=L.SAP_LINE_CD(+)\n" + 
		"AND T.PARTY_CD=A.PARTY_CD(+)\n" + 
		"AND (T.EIR=:1 OR T.CHIT_NO=:1)";
		
		return HibernateUtil.getNativeInputList(sql, request.getParameter("Params"));
	}
	
	public String eirUpdate(HttpServletRequest request){
		
		Map<String,String> map = HibernateUtil.getParamMap(HibernateUtil.getParamsFromQueryString(request));
		
		
		map.put("rent_id", getRent_id(map));
		map.put("reffer_cont_flg", "N");
		map.put("port_out_through", "G");
		map.put("in_port_status", "N");
		map.put("del_flag", "N");
		
		
		if(map.get("chit_no")==null || map.get("chit_no").length()==0){
			map.put("gate_out_date_time", HibernateUtil.dsf.format(new Date()) );
			String newChitNo = getChitNumber();
			map.put("chit_no",newChitNo);
		}
		
		// write the code to chose for insert / update (nivedita)
		System.out.println("**" + map.get("eir"));
		String chck_eir = "select * from CT_T_CONT_IN_PORT_AREA_EIR p where p.EIR = '" + map.get("eir") + "'";
		List  chckEirList = HibernateUtil.getPojoListNew(chck_eir);
		System.out.println("chck" + chckEirList.size());
		String gate_out_date = map.get("gate_out_date_time");
		String cont_No = map.get("container_no");
		if(chckEirList.size() != 0){
			 System.out.println("**" + map.get("gate_out_date_time"));
			 if(chckContNo(gate_out_date,cont_No))
			 {HibernateUtil.updateTable("CT_T_CONT_IN_PORT_AREA_EIR", map);return map.get("chit_no"); }
			 else {System.out.println("Container in this date already exists");return null;}
		 }else{
			 if(chckContNo(gate_out_date,cont_No))
			 {HibernateUtil.insertTable("CT_T_CONT_IN_PORT_AREA_EIR", map);return map.get("chit_no"); }
			 else {System.out.println("Container in this date already exists");return null;}
		 }
		// write the code to chose for insert / update (nivedita)
				 
		//HibernateUtil.updateTable("CT_T_CONT_IN_PORT_AREA_EIR", map);
		//return map.get("chit_no");
	}
	
	/*public boolean chckContNoIns(String gate_out_date_time){
		//Added to stop duplicate Container Entry (start)
		System.out.println("Gate Out Date Time : " + gate_out_date_time);
		String DateGateOut = gate_out_date_time.substring(0, 10);
		System.out.println("Gate Out Date  : " + DateGateOut);
		
		String str = "select CONTAINER_NO from ct_t_container_in_port_area where TO_CHAR(GATE_OUT_DATE_TIME ,'DD-MM-RRRR') = '"+ DateGateOut +"'" ; 
		List  chckContList = HibernateUtil.getPojoListNew(str);
		
		String strEir = "select CONTAINER_NO from CT_T_CONT_IN_PORT_AREA_EIR where TO_CHAR(GATE_OUT_DATE_TIME ,'DD-MM-RRRR') = '"+ DateGateOut +"' and CHIT_NO = '" + "'" ; 
		List  chckContListEir = HibernateUtil.getPojoListNew(strEir);
		
		System.out.println("chck1" + chckContList.size());
		System.out.println("chck2" + chckContListEir.size());
		
		if(chckContList.size() != 0 || chckContListEir.size() != 0){
			return false;
		}else{
			return true;
		}
		//Added to stop duplicate Container Entry (end)
	}
	
	public boolean chckContNoUpd(String gate_out_date_time){
		//Added to stop duplicate Container Entry (start)
		System.out.println("Gate Out Date Time : " + gate_out_date_time);
		String DateGateOut = gate_out_date_time.substring(0, 10);
		System.out.println("Gate Out Date  : " + DateGateOut);
		
		String str = "select CONTAINER_NO from ct_t_container_in_port_area where TO_CHAR(GATE_OUT_DATE_TIME ,'DD-MM-RRRR') = '"+ DateGateOut +"'" ; 
		List  chckContList = HibernateUtil.getPojoListNew(str);
		
		System.out.println("chck1" + chckContList.size());
		
		if(chckContList.size() != 0){
			return false;
		}else{
			return true;
		}
		//Added to stop duplicate Container Entry (end)
	}*/
	
	public boolean chckContNo(String gate_out_date_time,String cont_no){
		//Added to stop duplicate Container Entry (start)
		System.out.println("Gate Out Date Time : " + gate_out_date_time);
		String DateGateOut = gate_out_date_time.substring(0, 10);
		System.out.println("Gate In Date  : " + DateGateOut);
		System.out.println("cont_no  : " + cont_no);
		
		String str = "select distinct A.CONTAINER_NO,B.CONTAINER_NO from ct_t_container_in_port_area A ,CT_T_CONT_IN_PORT_AREA_EIR B "
				+" where A.CONTAINER_NO = '"+cont_no +"' and B.CONTAINER_NO = '"+cont_no + "' AND TO_CHAR(A.GATE_OUT_DATE_TIME ,'DD-MM-RRRR') = '"+ DateGateOut +"'";
		List  chckContList = HibernateUtil.getPojoListNew(str);
		
		System.out.println("chck" + chckContList.size());
		
		
		//if(chckContList.size() != 0){
		if(chckContList.size() != 0){
			return false;
		}else{
			return true;
		}
		//Added to stop duplicate Container Entry (end)
	}
	
	public String getRent_id(Map<String,String> map){
		String rent_id = "";
		String movement = "I";
		if("T".equals(map.get("imp_exp_trns")))movement ="T";
		String contSize = map.get("container_size");
		if("Above 40".equals(contSize))contSize = "45";
		rent_id = "RC" + contSize 	+ map.get("foreign_coastal_flag") + movement + map.get("security_wall");
		return rent_id;
	}
	
	
	public String eirShow(HttpServletRequest request){
		
		String[] data = HibernateUtil.getParamsFromQueryString(request);
		
		String sql = 
		"SELECT T.CHIT_NO,T.CONTAINER_NO,T.VEHICLE_NO,\n" +
		"TO_CHAR(T.GATE_OUT_DATE_TIME,'DD-MM-RRRR HH24:MI') GATE_OUT_DATE_TIME,\n" + 
		"A.AGENT_NM,T.EIR,T.VESSEL_NO,T.LOADING_STATUS,T.CONTAINER_SIZE,T.SICAL_VOYAGE_NO\n" + 
		"FROM CT_T_CONT_IN_PORT_AREA_EIR T,VS_MH_LOCMASTER LT,VS_M_PORT P,CT_M_SICAL_PORT_AGENT_MAP_BKP L, PO_MH_AGENT A\n" + 
		"WHERE T.IMP_EXP_TRNS='I'\n" + 
		"AND T.TO_LOC_ID=LT.LOCATION_CD\n" + 
		"AND T.TRN_SHP_PORT=P.MAN_PORT_CD(+) AND T.SICAL_LINE_CODE=L.SICAL_LINE_CODE(+)\n" + 
		"AND T.PARTY_CD=A.PARTY_CD(+) AND T.CHIT_NO IS NOT NULL ORDER BY 6 DESC";
		String str = HibernateUtil.getNativeJsonList(sql, data, new PageConfig(request));
		return str;

	}


}
