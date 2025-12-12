package model.portOperation.transaction.cargoAllocation;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.master.store.StoreDetailEBean;
import model.portOperation.master.store.StoreHdrEBean;
import model.util.ModelUtil;




/**
 * Session Bean implementation class CargoAllocationSBean
 */
@Stateless
public class CargoAllocationSBean implements CargoAllocationSBeanRemote, CargoAllocationSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
    public CargoAllocationSBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object filteredShow(Object obj) {
		String[] ob = (String[])obj;
		
		String vcn = (String)ob[0];
		String vslNo = (String)ob[1];	
		String vslNm = (String)ob[2];
		String cargo = (String)ob[3];
		
		
		vcn  = "%" + (String)ob[0].toUpperCase() + "%";
		vslNo  = "%" + (String)ob[1].toUpperCase() + "%";
		vslNm  = "%" + (String)ob[2].toUpperCase() + "%";
		cargo  = "%" + (String)ob[3].toUpperCase() + "%";
		
		Query query = null;
		
		String 	q = (" SELECT A.VCN,A.VESSEL_NO,C.VESSEL_NAME,B.CARGO_CD,D.CARGO_CD_DESC,DECODE(A.PURPOSE,'I','Import','E','Export','Transshipment') PURPOSE, A.IA_EA_NO , B.ITEM_NO, B.CONSIGNEE_NAME "+
					" FROM PO_TH_IA_EA A,PO_TD_IA_EA_CONV_CARGO B,VS_VSINFO_VW C,VS_M_CARGOMST D "+
					" WHERE A.IA_EA_NO = B.IA_EA_NO "+
					" AND A.IA_EA_AMEND_SRL_NO = B.IA_EA_AMEND_SRL_NO "+
					" AND A.VCN = C.CALINV_VCN " +
					" AND B.CARGO_CD=D.CARGO_CD "+
					" AND NVL(UPPER(A.VCN),' ') LIKE ?1 " +
					" AND NVL(UPPER(A.VESSEL_NO),' ') LIKE ?2 " +
					" AND NVL(UPPER(C.VESSEL_NAME),' ') LIKE ?3 " +
					" AND NVL(UPPER(B.CARGO_CD),' ') LIKE ?4 ");
					
			
			query = em.createNativeQuery(q);	
			
			query.setParameter(1, vcn);
			query.setParameter(2, vslNo);
			query.setParameter(3, vslNm);
			query.setParameter(4, cargo);
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			ArrayList<Object> newList=new ArrayList<Object>();
			for(int i=0;i<resultList.size();i++)
			{
				Object[] result=(Object[]) resultList.get(i);
				
				CargoAllocationDummyEBean dummy=new CargoAllocationDummyEBean();
				
				if(result[0] != null)
					dummy.setVcn(result[0].toString());
				if(result[1] != null)
					dummy.setVessel_no(result[1].toString());
				if(result[2] != null)
					dummy.setVessel_name(result[2].toString());
				if(result[3] != null)
					dummy.setCargo_cd(result[3].toString());
				if(result[4] != null)
					dummy.setCargo(result[4].toString());
				if(result[5] != null)
					dummy.setPurpose(result[5].toString());
				if(result[6] != null)
					dummy.setIa_ea_no(result[6].toString());
				if(result[7] != null)
					dummy.setItem_no(result[7].toString());
				if(result[8] != null)
					dummy.setConsignee_name(result[8].toString());
					
				newList.add(dummy);
		}
		
		return newList;
	}

	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object getByPK(Object obj) {

		String queryH = (" SELECT a "+
						" FROM StoreHdrEBean a " +
						" WHERE a.warehouse_id ='W8' ");
		
		Query queryHeader = em.createQuery(queryH);	
		ArrayList<StoreHdrEBean> resultList = (ArrayList<StoreHdrEBean>) queryHeader.getResultList();

		for(int i=0;i<resultList.size();i++)
		{
			StoreHdrEBean s=(StoreHdrEBean) resultList.get(i);
		
		try {
			@SuppressWarnings("rawtypes")
			ArrayList store = (ArrayList) ModelUtil.getArrayListFromPersistanceBag(s.getStoreDtl().toArray(),StoreDetailEBean.class.getName());
			s.setStoreDtl(store);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
				
		
		}
		
		return resultList;
	}
	
	
	
	public  Object[] getCargoDetail(String vessel_no, String cargo_cd, String purpose){
		
		String sql = 
		"SELECT D.CARGO_CD_DESC,E.TO_QTY*B.QTY_TONS CARGO_AREA\n"+
		"FROM PO_TH_IA_EA A,PO_TD_IA_EA_CONV_CARGO B,VS_VSINFO_VW C,VS_M_CARGOMST D ,PO_M_CARGO_CONVERSION E\n"+
		"WHERE A.IA_EA_NO = B.IA_EA_NO\n"+
		"AND A.IA_EA_AMEND_SRL_NO = B.IA_EA_AMEND_SRL_NO\n"+ 
		"AND A.VCN = C.CALINV_VCN\n"+
		"AND B.CARGO_CD=D.CARGO_CD\n"+
		"AND B.CARGO_CD=E.CARGO_CD\n"+
		//"AND B.QUANTITY_UOM=E.FROM_UOM\n"+
		"AND A.VESSEL_NO = '"+vessel_no+"'\n"+
		"AND B.CARGO_CD = '"+cargo_cd+"'\n"+
		"AND A.PURPOSE = '"+purpose+"'";
		 return ( Object[])em.createNativeQuery(sql).getResultList().get(0);
	}
	

	public String insertPlan(String ia_ea_no, String item_no, String cargo_cd, String fromDate, String toDate, String data){
		
		String sqlIE = 
		"SELECT NO_OF_PACKAGES, QUANTITY_WEIGHT, QUANTITY_UOM, QTY_TONS,B.ZONE_ID,B.VCN,B.PARTY_CD,B.PURPOSE,C.CARGO_CD_DESC,C.CARGO_TYPE_CD\n"+ 
		"FROM PO_TD_IA_EA_CONV_CARGO A,PO_TH_IA_EA B,VS_M_CARGOMST C\n"+
		"WHERE A.IA_EA_NO = B.IA_EA_NO\n"+
		"AND A.IA_EA_AMEND_SRL_NO = B.IA_EA_AMEND_SRL_NO\n"+
		"AND A.CARGO_CD = C.CARGO_CD\n"+
		"AND A.IA_EA_NO = '"+ia_ea_no+"'\n"+
		"AND A.ITEM_NO = "+item_no+"\n"+
		"AND A.IA_EA_AMEND_SRL_NO IN (SELECT MAX(IA_EA_AMEND_SRL_NO) FROM PO_TD_IA_EA_CONV_CARGO\n"+
		"WHERE IA_EA_NO = '"+ia_ea_no+"'\n"+
		"AND ITEM_NO = "+item_no+")";
		
		String sqlWT =
		"SELECT DISTINCT WAREHOUSE_TYPE,UOM\n"+
		"FROM PO_MH_STORE_POSITION_TR\n"+
		"WHERE WAREHOUSE_ID IN\n"+
		"(SELECT WAREHOUSE_ID FROM PO_M_CARGO_TYPE_STORE WHERE CARGO_TYPE_CD = (SELECT CARGO_TYPE_CD FROM VS_M_CARGOMST WHERE CARGO_CD = '"+cargo_cd+"'))";				
		
		System.out.println(sqlIE);System.out.println(sqlWT);
		
		String delD = "DELETE FROM PO_TD_STORAGE_PLAN D WHERE D.PLAN_ID  IN ( SELECT PLAN_ID FROM PO_TH_STORAGE_PLAN A WHERE A.IA_EA_NO='"+ia_ea_no+"' AND A.ITEM_NO="+item_no+" )";
		String delH = "DELETE FROM PO_TH_STORAGE_PLAN D WHERE D.PLAN_ID  IN ( SELECT PLAN_ID FROM PO_TH_STORAGE_PLAN A WHERE A.IA_EA_NO='"+ia_ea_no+"' AND A.ITEM_NO="+item_no+" )";
		
		System.out.println(delD);System.out.println(delH);
		
		em.createNativeQuery(delD).executeUpdate();em.createNativeQuery(delH).executeUpdate();
		em.flush();
		
		
		Query queryIE = em.createNativeQuery(sqlIE);
		Query queryWT = em.createNativeQuery(sqlWT);
		
		List<Object[]> listIE = (List<Object[]>)queryIE.getResultList();
		List<Object[]> listWT = (List<Object[]>)queryWT.getResultList();
		
		String plan_id = ModelUtil.getMaxValPK("PO_TH_STORAGE_PLAN","CARGO_CD","SP/",9);
		
		
		CargoStoragePlanHeaderEBean hdr = new CargoStoragePlanHeaderEBean();
		hdr.setPlan_id(plan_id);
		hdr.setPlan_date(new Date());
		hdr.setWarehouse_type((String)listWT.get(0)[0]);
		hdr.setQuantity(listIE.get(0)[3].toString());
		hdr.setUom("U/1");
		hdr.setAlloc_from_date(ModelUtil.stringToDate(fromDate));
		hdr.setAlloc_to_date(ModelUtil.stringToDate(toDate));
		hdr.setZone_id((String)listIE.get(0)[4]);
		
		hdr.setArea_uom((String)listWT.get(0)[1]);
		hdr.setVcn((String)listIE.get(0)[5]);
		hdr.setParty_cd((String)listIE.get(0)[6]);
		hdr.setI_e_t_flag((String)listIE.get(0)[7]);
		hdr.setIa_ea_no(ia_ea_no);
		hdr.setItem_no(item_no);
		hdr.setCargo_desc((String)listIE.get(0)[8]);
		hdr.setCargo_type_id((String)listIE.get(0)[9]);
		hdr.setCargo_cd(cargo_cd);
		
		em.persist(hdr);em.flush();
		
		String[] dataAry = data.split("#");
		for(int i=0;i<dataAry.length;i++){
			CargoStoragePlanDetailEBean dtl = new CargoStoragePlanDetailEBean();
			dtl.setPlan_id(plan_id);
			dtl.setPlan_alloc_id(""+(i+1));
			dtl.setPosition_id(dataAry[i].split(":")[0]);
			dtl.setAlloc_quantity(dataAry[i].split(":")[1]);
			dtl.setUom("U/1");
			em.persist(dtl);
		}
		em.flush();
		
		return "Done";
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public String getStoreDetails(String vessel_no, String cargo_cd, String fromDate, String toDate) {
		
		String sqlSH = 
				"SELECT A.WAREHOUSE_ID,A.NO_OF_ROW,A.NO_OF_BAY FROM PO_MH_STORE_POSITION_TR A\n"+ 
				"WHERE\n"+
				"A.WAREHOUSE_ID IN\n"+ 
				"(\n"+
				"SELECT  WAREHOUSE_ID FROM PO_M_CARGO_TYPE_STORE\n"+ 
				"WHERE CARGO_TYPE_CD IN (SELECT CARGO_TYPE_CD FROM VS_M_CARGOMST WHERE CARGO_CD = '"+cargo_cd+"')\n"+
				"AND ACTIVE_FLAG = 'Y'\n"+
				")";
		String sqlSD = 
				"SELECT D.POSITION_ID, D.BAY_ID, D.POSITION_WIDTH, D.POSITION_LENGTH, 1 STATUS,\n"+
				"'VCN:'||A.VCN||' CARGO:'||A.CARGO_DESC|| ' FROM:'||A.ALLOC_FROM_DATE||' TO:'||A.ALLOC_TO_DATE DESCRIPTION\n"+
				"FROM PO_TH_STORAGE_PLAN A,PO_TD_STORAGE_PLAN B,PO_MH_STORE_POSITION_TR C, PO_MD_STORE_POSITION_TR D\n"+
				"WHERE C.WAREHOUSE_ID = D.WAREHOUSE_ID AND D.POSITION_ID=B.POSITION_ID AND A.PLAN_ID = B.PLAN_ID\n"+
				"AND\n"+
				"(\n"+
				"(A.ALLOC_FROM_DATE  >= TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI') AND A.ALLOC_TO_DATE <= TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI'))\n"+ 
				"OR (A.ALLOC_FROM_DATE < TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI') AND A.ALLOC_TO_DATE > TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI'))\n"+
				"OR (A.ALLOC_FROM_DATE < TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI') AND A.ALLOC_TO_DATE > TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI'))\n"+ 
				")\n"+
				"AND C.WAREHOUSE_ID = :warehouse_id\n"+
				"UNION\n"+
				"SELECT B.POSITION_ID,B.BAY_ID, B.POSITION_WIDTH, B.POSITION_LENGTH, 0 STATUS, '' DESCRIPTION\n"+
				"FROM PO_MH_STORE_POSITION_TR A, PO_MD_STORE_POSITION_TR B\n"+
				"WHERE A.WAREHOUSE_ID = B.WAREHOUSE_ID\n"+
				"AND B.POSITION_ID NOT IN (\n"+
				"	SELECT BD.POSITION_ID\n"+
				"	FROM PO_TH_STORAGE_PLAN AD,PO_TD_STORAGE_PLAN BD\n"+
				"	WHERE AD.PLAN_ID = BD.PLAN_ID\n"+
				"	AND\n"+
				"	(\n"+
				"	(AD.ALLOC_FROM_DATE  >= TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI') AND AD.ALLOC_TO_DATE <= TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI'))\n"+ 
				"	OR (AD.ALLOC_FROM_DATE < TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI') AND AD.ALLOC_TO_DATE > TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI'))\n"+
				"	OR (AD.ALLOC_FROM_DATE < TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI') AND AD.ALLOC_TO_DATE > TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI'))\n"+
				"	)\n"+
				")\n"+ 
				"AND A.WAREHOUSE_ID = :warehouse_id";
		
		System.out.println(sqlSH);
		System.out.println(sqlSD);
		
		Query querySH = em.createNativeQuery(sqlSH);
		Query querySD = em.createNativeQuery(sqlSD);
		
		StringBuffer sbuf = new StringBuffer("[");
		List<Object[]> list = (List<Object[]>)querySH.getResultList();
		for(int i=0;i<list.size();i++){
			Object[] ary = list.get(i);
			sbuf.append("['"+ary[0]+"',"+ary[1]+","+ary[2]+",[");
			querySD.setParameter("warehouse_id", ary[0]);
			List<Object[]> listD = (List<Object[]>)querySD.getResultList();
			for(int j=0;j<listD.size();j++){
				Object[] aryD = listD.get(j);
				sbuf.append("["+aryD[2]+","+aryD[3]+","+aryD[4]+",'"+aryD[0]+"','"+aryD[5]+"']");
				if(j<listD.size()-1)sbuf.append(",");
			}
			sbuf.append("]]");
			if(i<list.size()-1)sbuf.append(",");
		}
		sbuf.append("]");
		
		System.out.println(sbuf);
		return sbuf.toString();
	}

}
