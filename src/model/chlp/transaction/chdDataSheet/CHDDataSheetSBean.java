/*********************************************************************
*
* File Name:				CHDDataSheetSBean.java
* Date of Creation:		    02-AUG-2013
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Controller request  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.chlp.transaction.chdDataSheet;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class CHDDataSheetSBean
 */
@Stateless
public class CHDDataSheetSBean implements CHDDataSheetSBeanRemote, CHDDataSheetSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public CHDDataSheetSBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object edit(Object obj) {
		
		//TUT1300178,01-06-2013,3,POS/356,MA,CRG/00004,100138,GAN/000221,2,0,N
		
		String[] dataAry = ((String)obj).split("#");
		for(String data: dataAry){
			String[] ary = data.split(",");
			CHDDataSheetEBean ebean = new CHDDataSheetEBean();
			ebean.setVcn(ary[0]);
			ebean.setOp_date( ModelUtil.stringToDateYYYY(ary[1]) );
			ebean.setShift(ary[2]);
			ebean.setBerth_code(ary[3]);
			ebean.setMode_of_op(ary[4]);
			ebean.setCargo_cd(ary[5]);
			ebean.setAgent_cd(ary[6]);
			ebean.setGang_id(ary[7]);
			ebean.setGang_number(ary[8]);
			ebean.setCargo_qty(ary[9]);
			ebean.setFinalize(ary[10]);
			
			/* Achintya Start - 07112013 
			 * Type of Change: Set the Datum Value
			 * Reason for Change: As per request in the issue.
			 * Ref. Issue ID: CH01NOV13_0001 */
			ebean.setDatum(ary[11]);
			/* Achintya End - 07112013 */
			
			em.merge(ebean);
			em.flush();
		}
		// TODO Auto-generated method stub
		return "Saved Successfully";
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

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			populateLocationLookup
	* Date of Creation:		02-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateLocationLookup(Object obj) {
		// TODO Auto-generated method stub
		
		
		String sql="SELECT VALUE FROM SYSTEM_PARAMETERS WHERE DESCRIPTION = 'WAREHOUSE POSITION'";
		Query queryLoc=em.createNativeQuery(sql);
		String locList = queryLoc.getResultList().get(0).toString();
		locList = "'" + locList.replaceAll(",", "','") + "'";
		Query query = em.createQuery("SELECT loc FROM LocationPositionEBean loc WHERE loc.position_cd in ("+locList+")");
		//query.setParameter(1, locList);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			populateVCNLookup
	* Date of Creation:		02-AUG-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateVCNLookup(Object obj) {
		// TODO Auto-generated method stub
		
		Query query = em.createQuery(" SELECT v "
				+ " FROM CHDDataSheetVCNViewEBean v ");
						
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object populateDetailGrid(Object obj) {
		
		String sql = 
		
		/* Achintya Start - 07112013 
		 * Type of Change: Block the following query and re-write it as per requirement. 
		 * Reason for Change: Query is Altered such a way, so that the query fetch the 'datum' value. Query is given by Arnab Da. 
		 * Ref. Issue ID: CH01NOV13_0001 */
				
//		"SELECT\n" +
//		"a.berth_gang_allot_id, b.mode_of_op,e.cargo_cd_desc,f.agent_nm,\n" +
//		"ROW_NUMBER ()OVER (PARTITION BY a.vcn,a.type_of_indent,c.stevedor_agent,a.berth_code,NVL (c.barge_vessel_flg, 'N')ORDER BY a.berth_gang_allot_id)\n"+
//        "gang_number,b.cargo_qty,NVL (b.finalize, 'N') finalize, e.cargo_cd, f.party_cd\n" + 
//		"FROM\n" + 
//		"chlp_th_brth_wise_gng_altmnt a, chlp_data_sheet_wh b, chlp_th_agent_indent_info c, chlp_mh_cargo_man_scal_dtls d, vs_m_cargomst e, po_mh_agent f\n" + 
//		"WHERE\n" + 
//		"a.berth_gang_allot_id = b.gang_id(+)\n" + 
//		"AND a.indent_code = c.indent_code\n" + 
//		"AND c.manning_scale_id = d.manning_scale_id\n" + 
//		"AND d.manning_cargo_type = e.cargo_cd\n" + 
//		"AND c.stevedor_agent = f.party_cd\n" + 
//		"AND TRUNC (a.date_of_allotment) = :p_date_of_allotment\n" + 
//		"AND a.shift_id = :p_shift_id\n" + 
//		"AND a.vcn = :p_vcn\n" + 
//		"AND a.berth_code = :p_berth_code\n" +
//		"ORDER BY   a.berth_gang_allot_id";
				
		" SELECT   a.berth_gang_allot_id, b.mode_of_op, e.cargo_cd_desc, f.agent_nm, \n " +
		"          ROW_NUMBER () OVER (PARTITION BY a.vcn, a.type_of_indent, c.stevedor_agent, a.berth_code, NVL \n " +
		"                                                                                                      (c.barge_vessel_flg, \n " +
		"                                                                                                       'N' \n " +
		"                                                                                                      ) ORDER BY a.berth_gang_allot_id) \n " +
		"                                                                   gang_number, \n " +
		"          b.cargo_qty, NVL (b.finalize, 'N') finalize, e.cargo_cd, f.party_cd, \n " +
		"          NVL(b.datum,g.datum) datum \n " +
		"     FROM chlp_th_brth_wise_gng_altmnt a, \n " +
		"          chlp_data_sheet_wh b, \n " +
		"          chlp_th_agent_indent_info c, \n " +
		"          chlp_mh_cargo_man_scal_dtls d, \n " +
		"          vs_m_cargomst e, \n " +
		"          po_mh_agent f, \n " +
		"          chlp_m_cargo_manscale_datum g \n " +
		"    WHERE a.berth_gang_allot_id = b.gang_id(+) \n " +
		"      AND a.indent_code = c.indent_code \n " +
		"      AND c.manning_scale_id = d.manning_scale_id \n " +
		"      AND d.manning_cargo_type = e.cargo_cd \n " +
		"      AND c.stevedor_agent = f.party_cd \n " +
		"      AND c.commodity_id = g.commodity_id \n " +
		"      AND TRUNC (a.date_of_allotment) = :p_date_of_allotment \n " +
		"      AND a.shift_id = :p_shift_id \n " +
		"      AND a.vcn = :p_vcn \n " +
		"      AND a.berth_code = :p_berth_code \n " +
		" ORDER BY a.berth_gang_allot_id ";

		/* Achintya Start - 07112013 */
		
		
		System.out.println("Params: " + obj);
		String[] params = obj.toString().split(",");
		
		Query query = em.createNativeQuery(sql);
		query.setParameter("p_date_of_allotment", ModelUtil.stringToDateYYYY(params[0]));
		query.setParameter("p_shift_id", params[1]);
		query.setParameter("p_vcn", params[2]);
		query.setParameter("p_berth_code", params[3]);
		
		
		ArrayList<Object[]> resultList = (ArrayList<Object[]>) query.getResultList();
		
		return resultList;
	}
}
