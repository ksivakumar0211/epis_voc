package model.portOperation.transaction.cargologsheet;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.equipment.application.equipmentAllocation.EquipmentServicePojo;
import model.equipment.application.equipmentRequisition.ResourceIndentHeaderEBean;
import model.util.ModelUtil;

import com.thoughtworks.xstream.XStream;

/**
 * Session Bean implementation class CargoLodSheetSBean
 */
@Stateless
public class CargoLodSheetSBean implements CargoLodSheetSBeanRemote, CargoLodSheetSBeanLocal {

	 /**
     * Default constructor. 
     */
	@PersistenceContext 	
	EntityManager em;
	
    public CargoLodSheetSBean() {
        // TODO Auto-generated constructor stub
    }

	@SuppressWarnings("null")
	@Override
	public Object add(Object obj) {
		CargoLogSheetHdrEBean header=(CargoLogSheetHdrEBean) obj;
		try 
		{
			String pk = ModelUtil.getMaxValPK("PO_TH_LOGSHEET_TR","LOG_SHEET_NO","LOG/",10);
			header.setLog_sheet_no(pk);
			header.setLog_sheet_activity("N");
			header.setLog_sheet_closer("N");
			header.setAmend_srlno("0");
			
			/*********************************
			 * Cargo Detail : Start
			 *********************************/
			if(header.getCargo() != null)
			{
				ArrayList<CargoLogSheetCargoDetailEBean> cargoList=(ArrayList<CargoLogSheetCargoDetailEBean>) header.getCargo();
				for(int i=0;i<cargoList.size();i++)
				{
					CargoLogSheetCargoDetailEBean cargoBean=(CargoLogSheetCargoDetailEBean) cargoList.get(i);
					String cargoPk=Integer.toString(i+1);
					cargoBean.setCargo_log_srlno(cargoPk);
					cargoBean.setLog_sheet_no(header.getLog_sheet_no());
					cargoBean.setCreated_by(header.getCreated_by());
					cargoBean.setCreated_on(header.getCreated_on());
				}
			}
			/*********************************
			 * Cargo Detail : End
			 *********************************/
			
			/*********************************
			 * Gang Detail : Start
			 *********************************/
			
			if(header.getGang() != null)
			{
				ArrayList<CargoLogSheetGangDetailEBean> gangList=(ArrayList<CargoLogSheetGangDetailEBean>) header.getGang();
				for(int i=0;i<gangList.size();i++)
				{
					CargoLogSheetGangDetailEBean gangBean=(CargoLogSheetGangDetailEBean) gangList.get(i);
					String gangPk=Integer.toString(i+1);
					gangBean.setGang_log_srlno(gangPk);
					gangBean.setLog_sheet_no(header.getLog_sheet_no());
					gangBean.setCreated_by(header.getCreated_by());
					gangBean.setCreated_on(header.getCreated_on());
				}
			}
			
			/*********************************
			 * Gang Detail : End
			 *********************************/
			
			/*********************************
			 * Container Detail : Start
			 *********************************/
			
			if(header.getContainer() != null)
			{
				ArrayList<CargoLogSheetContainerDetailEBean> containerList=(ArrayList<CargoLogSheetContainerDetailEBean>) header.getContainer();
				for(int i=0;i<containerList.size();i++)
				{
					CargoLogSheetContainerDetailEBean containerBean=(CargoLogSheetContainerDetailEBean) containerList.get(i);
					String containerPk=Integer.toString(i+1);
					containerBean.setVcn(header.getVcn());
					containerBean.setCont_log_srlno(containerPk);
					containerBean.setLog_sheet_no(header.getLog_sheet_no());
					containerBean.setVcn(header.getVcn());
					containerBean.setCreated_by(header.getCreated_by());
					containerBean.setCreated_on(header.getCreated_on());
				}
			}
			
			/*********************************
			 * Container Detail : End
			 *********************************/
			
			/*********************************
			 * Stoppage Detail : Start
			 *********************************/
			
			if(header.getStoppage() != null)
			{
				ArrayList<CargoLogSheetStoppageDetailEBean> stoppageList=(ArrayList<CargoLogSheetStoppageDetailEBean>) header.getStoppage();
				for(int i=0;i<stoppageList.size();i++)
				{
					CargoLogSheetStoppageDetailEBean stoppageBean=(CargoLogSheetStoppageDetailEBean) stoppageList.get(i);
					String stoppagePk=Integer.toString(i+1);
					stoppageBean.setSft_stop_log_srlno(stoppagePk);
					stoppageBean.setLog_sheet_no(header.getLog_sheet_no());
					stoppageBean.setCreated_by(header.getCreated_by());
					stoppageBean.setCreated_on(header.getCreated_on());
				}
			}
			
			/*********************************
			 * Stoppage Detail : End
			 *********************************/
			
			/*********************************
			 * Equipment Detail : Start
			 *********************************/
//			List<EquipmentServicePojo> EquipmentServicePojolist = new ArrayList<EquipmentServicePojo>();
			if(header.getEquipment() != null)
			{
				ArrayList<CargoLogSheetEquipmentDetailEBean> equipmentList=(ArrayList<CargoLogSheetEquipmentDetailEBean>) header.getEquipment();
				for(int i=0;i<equipmentList.size();i++)
				{
					CargoLogSheetEquipmentDetailEBean equipmentBean=(CargoLogSheetEquipmentDetailEBean) equipmentList.get(i);
					String equipmentPk=Integer.toString(i+1);
					equipmentBean.setEquip_log_srlno(equipmentPk);
					equipmentBean.setLog_sheet_no(header.getLog_sheet_no());
					equipmentBean.setCreated_by(header.getCreated_by());
					equipmentBean.setCreated_on(header.getCreated_on());
					
					// Added on 25th Feb 2013 to avoid insert null in Shift
					if((equipmentBean.getNo_of_shifts() == null || equipmentBean.getNo_of_shifts().equals("")|| equipmentBean.getNo_of_shifts().length() <= 0) 
							&& (equipmentBean.getNo_of_hrs() == null || equipmentBean.getNo_of_hrs().equals("")|| equipmentBean.getNo_of_hrs().length() <= 0) 
							&& (equipmentBean.getNo_of_hoist() == null || equipmentBean.getNo_of_hoist().equals("")|| equipmentBean.getNo_of_hoist().length() <= 0))
					{
						equipmentBean.setNo_of_shifts(String.valueOf(0));
					}
//					equipmentBean.setZone_id(header.getZone_id());
				}
			}

			
			/*********************************
			 * Equipment Detail : End
			 *********************************/
			
			/*********************************
			 * Passenger Detail : Start
			 *********************************/
			
			if(header.getPassenger() != null)
			{
				ArrayList<CargoLogSheetPassengerDetailEBean> passengerList=(ArrayList<CargoLogSheetPassengerDetailEBean>) header.getPassenger();
				for(int i=0;i<passengerList.size();i++)
				{
					CargoLogSheetPassengerDetailEBean passengerBean=(CargoLogSheetPassengerDetailEBean) passengerList.get(i);
					String passengerPk=Integer.toString(i+1);
					passengerBean.setPssenger_srlno(passengerPk);
					passengerBean.setLog_sheet_no(header.getLog_sheet_no());
					passengerBean.setCreated_by(header.getCreated_by());
					passengerBean.setCreated_on(header.getCreated_on());
				}
			}
			
			/*********************************
			 * Passenger Detail : End
			 *********************************/
			
			/*********************************
			 * Tanker Detail : Start
			 *********************************/
			
			if(header.getTanker() != null)
			{
				ArrayList<CargoLogSheetTankerDetailEBean> tankerList=(ArrayList<CargoLogSheetTankerDetailEBean>) header.getTanker();
				for(int i=0;i<tankerList.size();i++)
				{
					CargoLogSheetTankerDetailEBean tankerBean=(CargoLogSheetTankerDetailEBean) tankerList.get(i);
					String tankerPk=Integer.toString(i+1);
					tankerBean.setTanker_op_srlno(tankerPk);
					tankerBean.setLog_sheet_no(header.getLog_sheet_no());
					tankerBean.setCreated_by(header.getCreated_by());
					tankerBean.setCreated_on(header.getCreated_on());
				}
			}
			
			/*********************************
			 * Tanker Detail : End
			 *********************************/
			
			/*********************************
			 * Employee Detail : Start
			 *********************************/
			
			if(header.getEmployee() != null)
			{
				ArrayList<CargoLogSheetEmployeeEBean> employeeList=(ArrayList<CargoLogSheetEmployeeEBean>) header.getEmployee();
				for(int i=0;i<employeeList.size();i++)
				{
					CargoLogSheetEmployeeEBean employeeBean=(CargoLogSheetEmployeeEBean) employeeList.get(i);
					String employeePk=Integer.toString(i+1);
					employeeBean.setEmp_srlno(employeePk);
					employeeBean.setLog_sheet_no(header.getLog_sheet_no());
					employeeBean.setCreated_by(header.getCreated_by());
					employeeBean.setCreated_on(header.getCreated_on());
				}
			}
			
			/*********************************
			 * Employee Detail : End
			 *********************************/
			
			/*********************************
			 * New Container Summary Detail : Start
			 *********************************/
			if(header.getContainerSummary() != null)
			{
				CargoLogSheetContainerSummaryDetailEBean contSummaryBean= 
						(CargoLogSheetContainerSummaryDetailEBean)
							(
									(ArrayList<CargoLogSheetContainerSummaryDetailEBean>)header.getContainerSummary()
							).get(0);
				
				contSummaryBean.setCont_log_srlno("1");
				contSummaryBean.setLog_sheet_no(header.getLog_sheet_no());
				contSummaryBean.setCreated_by(header.getCreated_by());
				contSummaryBean.setCreated_on(header.getCreated_on());
				
			}
			
			
			/*********************************
			 * New Container Summary : Start
			 *********************************/
			
			em.persist(header);
			em.flush();
			return new String[] {"success", pk};
			
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@SuppressWarnings("null")
	@Override
	public Object edit(Object obj) {
		CargoLogSheetHdrEBean header=(CargoLogSheetHdrEBean) obj;
		try 
		{
			String pk = header.getLog_sheet_no();
			header.setLog_sheet_activity("N");
			header.setLog_sheet_closer("N");
			header.setAmend_srlno("0");
			/*********************************
			 * Cargo Detail : Start
			 *********************************/
			if(header.getCargo() != null)
			{
				int maxCargoPk=this.getMaxCargoSerialNumber(header.getLog_sheet_no());
				ArrayList<CargoLogSheetCargoDetailEBean> cargoList=(ArrayList<CargoLogSheetCargoDetailEBean>) header.getCargo();
				for(int i=0;i<cargoList.size();i++)
				{
					CargoLogSheetCargoDetailEBean cargoBean=(CargoLogSheetCargoDetailEBean) cargoList.get(i);
					
					if (cargoBean.getLog_sheet_no() == null || cargoBean.getLog_sheet_no().length() < 1) 
					{
						maxCargoPk=maxCargoPk+1;
						cargoBean.setCargo_log_srlno(Integer.toString(maxCargoPk));
						cargoBean.setLog_sheet_no(header.getLog_sheet_no());
						cargoBean.setCreated_by(header.getCreated_by());
						cargoBean.setCreated_on(header.getCreated_on());
					}
					cargoBean.setModified_by(header.getModified_by());
					cargoBean.setModified_on(header.getModified_on());
				}
			}
			/*********************************
			 * Cargo Detail : End
			 *********************************/
			
			/*********************************
			 * Gang Detail : Start
			 *********************************/
			
			if(header.getGang() != null)
			{
				int maxGangPk=this.getMaxGangSerialNumber(header.getLog_sheet_no());
				ArrayList<CargoLogSheetGangDetailEBean> gangList=(ArrayList<CargoLogSheetGangDetailEBean>) header.getGang();
				for(int i=0;i<gangList.size();i++)
				{
					CargoLogSheetGangDetailEBean gangBean=(CargoLogSheetGangDetailEBean) gangList.get(i);
					if (gangBean.getLog_sheet_no() == null || gangBean.getLog_sheet_no().length() < 1) 
					{
						maxGangPk=maxGangPk+1;
						gangBean.setGang_log_srlno(Integer.toString(maxGangPk));
						gangBean.setLog_sheet_no(header.getLog_sheet_no());
						gangBean.setCreated_by(header.getCreated_by());
						gangBean.setCreated_on(header.getCreated_on());
					}
					gangBean.setModified_by(header.getModified_by());
					gangBean.setModified_on(header.getModified_on());
				}
			}
			
			/*********************************
			 * Gang Detail : End
			 *********************************/
			
			/*********************************
			 * Container Detail : Start
			 *********************************/
			
			if(header.getContainer() != null)
			{
				int maxContainerPk=this.getMaxContainerSerialNumber(header.getLog_sheet_no());
				ArrayList<CargoLogSheetContainerDetailEBean> containerList=(ArrayList<CargoLogSheetContainerDetailEBean>) header.getContainer();
				for(int i=0;i<containerList.size();i++)
				{
					CargoLogSheetContainerDetailEBean containerBean=(CargoLogSheetContainerDetailEBean) containerList.get(i);
					
					if (containerBean.getLog_sheet_no() == null || containerBean.getLog_sheet_no().length() < 1) 
					{
						maxContainerPk=maxContainerPk+1;
						containerBean.setCont_log_srlno(Integer.toString(maxContainerPk));
						containerBean.setVcn(header.getVcn());
						containerBean.setLog_sheet_no(header.getLog_sheet_no());
						containerBean.setCreated_by(header.getCreated_by());
						containerBean.setCreated_on(header.getCreated_on());
					}
					containerBean.setModified_by(header.getModified_by());
					containerBean.setModified_on(header.getModified_on());
				}
			}
			
			/*********************************
			 * Container Detail : End
			 *********************************/
			
			/*********************************
			 * Stoppage Detail : Start
			 *********************************/
			
			if(header.getStoppage() != null)
			{
				int maxStoppagePk=this.getMaxStoppageSerialNumber(header.getLog_sheet_no());
				ArrayList<CargoLogSheetStoppageDetailEBean> stoppageList=(ArrayList<CargoLogSheetStoppageDetailEBean>) header.getStoppage();
				for(int i=0;i<stoppageList.size();i++)
				{
					CargoLogSheetStoppageDetailEBean stoppageBean = (CargoLogSheetStoppageDetailEBean) stoppageList.get(i);
					if (stoppageBean.getLog_sheet_no() == null || stoppageBean.getLog_sheet_no().length() < 1) 
					{
						maxStoppagePk=maxStoppagePk+1;
						stoppageBean.setSft_stop_log_srlno(Integer.toString(maxStoppagePk));
						stoppageBean.setLog_sheet_no(header.getLog_sheet_no());
						stoppageBean.setCreated_by(header.getCreated_by());
						stoppageBean.setCreated_on(header.getCreated_on());
					}
					stoppageBean.setModified_by(header.getModified_by());
					stoppageBean.setModified_on(header.getModified_on());
				}
			}
			
			/*********************************
			 * Stoppage Detail : End
			 *********************************/
			
			/*********************************
			 * Equipment Detail : Start
			 *********************************/
			List<EquipmentServicePojo> EquipmentServicePojolist = new ArrayList<EquipmentServicePojo>();
			if(header.getEquipment() != null)
			{
				int maxEquipmentPk=this.getMaxEquipmentSerialNumber(header.getLog_sheet_no());
				ArrayList<CargoLogSheetEquipmentDetailEBean> equipmentList=(ArrayList<CargoLogSheetEquipmentDetailEBean>) header.getEquipment();
				for(int i=0;i<equipmentList.size();i++)
				{
					CargoLogSheetEquipmentDetailEBean equipmentBean = (CargoLogSheetEquipmentDetailEBean) equipmentList.get(i);
					if (equipmentBean.getLog_sheet_no() == null || equipmentBean.getLog_sheet_no().length() < 1) 
					{
						maxEquipmentPk=maxEquipmentPk+1;
						equipmentBean.setEquip_log_srlno(Integer.toString(maxEquipmentPk));
						equipmentBean.setLog_sheet_no(header.getLog_sheet_no());
						equipmentBean.setCreated_by(header.getCreated_by());
						equipmentBean.setCreated_on(header.getCreated_on());
						//equipmentBean.setZone_id(header.getZone_id());
					}
					
					// Added on 25th Feb 2013 to avoid insert null in Shift
					if((equipmentBean.getNo_of_shifts() == null || equipmentBean.getNo_of_shifts().equals("")|| equipmentBean.getNo_of_shifts().length() <= 0) 
							&& (equipmentBean.getNo_of_hrs() == null || equipmentBean.getNo_of_hrs().equals("")|| equipmentBean.getNo_of_hrs().length() <= 0) 
							&& (equipmentBean.getNo_of_hoist() == null || equipmentBean.getNo_of_hoist().equals("")|| equipmentBean.getNo_of_hoist().length() <= 0))
					{
						equipmentBean.setNo_of_shifts(String.valueOf(0));
					}
					
					equipmentBean.setModified_by(header.getModified_by());
					equipmentBean.setModified_on(header.getModified_on());
				}
			}

		
			
			/*********************************
			 * Equipment Detail : End
			 *********************************/
			
			/*********************************
			 * Passenger Detail : Start
			 *********************************/
			
			if(header.getPassenger() != null)
			{
				int maxPassengerPk=this.getMaxPassengerSerialNumber(header.getLog_sheet_no());
				ArrayList<CargoLogSheetPassengerDetailEBean> passengerList=(ArrayList<CargoLogSheetPassengerDetailEBean>) header.getPassenger();
				for(int i=0;i<passengerList.size();i++)
				{
					CargoLogSheetPassengerDetailEBean passengerBean = (CargoLogSheetPassengerDetailEBean) passengerList.get(i);
					if (passengerBean.getLog_sheet_no() == null || passengerBean.getLog_sheet_no().length() < 1) 
					{
						maxPassengerPk=maxPassengerPk+1;
						passengerBean.setPssenger_srlno(Integer.toString(maxPassengerPk));
						passengerBean.setLog_sheet_no(header.getLog_sheet_no());
						passengerBean.setCreated_by(header.getCreated_by());
						passengerBean.setCreated_on(header.getCreated_on());
					}
					passengerBean.setModified_by(header.getModified_by());
					passengerBean.setModified_on(header.getModified_on());
				}
			}
			
			/*********************************
			 * Passenger Detail : End
			 *********************************/
			
			/*********************************
			 * Tanker Detail : Start
			 *********************************/
			
			if(header.getTanker() != null)
			{
				int maxTankerPk=this.getMaxTankerSerialNumber(header.getLog_sheet_no());
				ArrayList<CargoLogSheetTankerDetailEBean> tankerList=(ArrayList<CargoLogSheetTankerDetailEBean>) header.getTanker();
				for(int i=0;i<tankerList.size();i++)
				{
					CargoLogSheetTankerDetailEBean tankerBean = (CargoLogSheetTankerDetailEBean) tankerList.get(i);
					if (tankerBean.getLog_sheet_no() == null || tankerBean.getLog_sheet_no().length() < 1) 
					{
						maxTankerPk=maxTankerPk+1;
						tankerBean.setTanker_op_srlno(Integer.toString(maxTankerPk));
						tankerBean.setLog_sheet_no(header.getLog_sheet_no());
						tankerBean.setCreated_by(header.getCreated_by());
						tankerBean.setCreated_on(header.getCreated_on());
					}
					
					tankerBean.setModified_by(header.getModified_by());
					tankerBean.setModified_on(header.getModified_on());
					
					
				}
			}
			/*********************************
			 * Tanker Detail : End
			 *********************************/
			
			/*********************************
			 * Employee Detail : Start
			 *********************************/
			
			if(header.getEmployee() != null)
			{
				int maxEmployeePk=this.getMaxEmployeeSerialNumber(header.getLog_sheet_no());
				ArrayList<CargoLogSheetEmployeeEBean> employeeList=(ArrayList<CargoLogSheetEmployeeEBean>) header.getEmployee();
				for(int i=0;i<employeeList.size();i++)
				{
					CargoLogSheetEmployeeEBean employeeBean=(CargoLogSheetEmployeeEBean) employeeList.get(i);
					if (employeeBean.getLog_sheet_no()== null || employeeBean.getLog_sheet_no().length() <1 ) 
					{
						maxEmployeePk = maxEmployeePk + 1;
						employeeBean.setEmp_srlno(Integer.toString(maxEmployeePk));
						employeeBean.setLog_sheet_no(header.getLog_sheet_no());
						employeeBean.setCreated_by(header.getCreated_by());
						employeeBean.setCreated_on(header.getCreated_on());
					}
					employeeBean.setModified_by(header.getModified_by());
					employeeBean.setModified_on(header.getModified_on());
				}
			}
			
			/*********************************
			 * Employee Detail : End
			 *********************************/
			
			/*********************************
			 * New Container Summary Detail : Start
			 *********************************/
			if(header.getContainerSummary() != null)
			{
				CargoLogSheetContainerSummaryDetailEBean contSummaryBean= 
						(CargoLogSheetContainerSummaryDetailEBean)
							(
									(ArrayList<CargoLogSheetContainerSummaryDetailEBean>)header.getContainerSummary()
							).get(0);
				
				contSummaryBean.setCont_log_srlno("1");
				contSummaryBean.setLog_sheet_no(header.getLog_sheet_no());
				contSummaryBean.setCreated_by(header.getCreated_by());
				contSummaryBean.setCreated_on(header.getCreated_on());
				contSummaryBean.setModified_by(header.getModified_by());
				contSummaryBean.setModified_on(header.getModified_on());
			}
			
			
			/*********************************
			 * New Container Summary : Start
			 *********************************/
			em.joinTransaction();
			em.merge(header);
			em.flush();
			return new String[] {"success", pk};
			
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	

	@Override
	public Object delete(Object obj) {
		try {
			String pk=obj.toString();
			CargoLogSheetHdrEBean header=(CargoLogSheetHdrEBean) em.find(CargoLogSheetHdrEBean.class, pk);
			em.remove(header);
			em.flush();
			return new String[] {"success", pk};
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object show(Object obj) {
//		String showPageQuery="SELECT c FROM CargoLogSheetHdrEBean c";
//		Query query = em.createQuery(showPageQuery);
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//
//		return resultList;
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		try {
			String pk=obj.toString();
			CargoLogSheetHdrEBean header=(CargoLogSheetHdrEBean) em.find(CargoLogSheetHdrEBean.class, pk);
			
			ModelUtil.loadData(header.getCargo());//Cargo Detail
			ModelUtil.loadData(header.getGang());//Gang Detail
			ModelUtil.loadData(header.getContainer());//Container Detail
			ModelUtil.loadData(header.getStoppage());//Stoppage Detail
			ModelUtil.loadData(header.getEquipment());//Equipment Detail
			ModelUtil.loadData(header.getPassenger());//Passenger Detail
			ModelUtil.loadData(header.getTanker());//Tanker Detail
			ModelUtil.loadData(header.getEmployee());//Employee Detail
			ModelUtil.loadData(header.getContainerSummary());//Container Summary Detail
			
			return header;
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object lookUpShift(Object ob) {
		String s="SELECT c FROM CHLPShiftEBean c";//this.getQuery("3", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookUpLocation(Object ob) {
		String [] params=(String[]) ob.toString().split(",");
		String vcn =params[0].toString();
		//String s="SELECT l FROM CargoLogSheetLocationViewEBean l where l.ORDER BY l.location_name";//this.getQuery("4", "EQL");
		
		String outBerth="";
		String 	b= "SELECT PVAL FROM GN_M_SYSTEMPARAMS WHERE PKEY='berth.outer.road'"; 
		Query outQuery = em.createNativeQuery(b);
		@SuppressWarnings("unchecked")
		ArrayList<Object> outList= (ArrayList<Object>) outQuery.getResultList();
		
		if(outList.get(0) != null)
			outBerth=outList.get(0).toString();
		
		
		String sql= " select distinct BERTH,LOC_CD,CALINV_VCN from "+
					" (select LOC_CD_FROM LOC_CD, (select LOCATION_NAME from VS_MH_LOCMASTER where LOCATION_CD =LOC_CD_FROM) BERTH,h.CALINV_VCN "+
					" from VS_TH_BERTH_ACTUAL h,VS_TD_BERTH_ACTUAL d "+
					" where h.VESSEL_NO = d.VESSEL_NO "+
					" union "+
					" select LOC_CD_TO LOC_CD, (select LOCATION_NAME from VS_MH_LOCMASTER where LOCATION_CD =LOC_CD_TO) BERTH,h.CALINV_VCN "+
					" from VS_TH_BERTH_ACTUAL h,VS_TD_BERTH_ACTUAL d "+
				    " where h.VESSEL_NO = d.VESSEL_NO) "+
				    " where CALINV_VCN=?1 " +
				    " and LOC_CD !=?2";
		
		sql=" select distinct BERTH,LOC_CD,CALINV_VCN, time_out,time_in from "+
			" (select BERTH_TO LOC_CD, (select LOCATION_NAME from VS_MH_LOCMASTER where MAN_LOC_CD =BERTH_TO) BERTH,d.CALINV_VCN,"+
			" IN_TIME time_in, BERTH_OUT_TIME time_out"+
			" from VS_BERTH_WISE_VSL_MOV_VW h, vs_vsinfo_vw d"+ 
			" where h.VESSEL_NO = d.VESSEL_NO "+
			" union "+
			" select BERTH_TO LOC_CD, (select LOCATION_NAME from VS_MH_LOCMASTER where MAN_LOC_CD =BERTH_TO) BERTH,d.CALINV_VCN,"+
			" IN_TIME time_in, BERTH_OUT_TIME time_out"+
			" from VS_BERTH_WISE_VSL_MOV_VW h, vs_vsinfo_vw d"+ 
			" where h.VESSEL_NO = d.VESSEL_NO) "+
			" where CALINV_VCN=?1 "+
			" and LOC_CD !=?2 ";
		
		sql=" SELECT berth, loc_cd, calinv_vcn, "+
			" CASE                                 "+                         
			" WHEN TO_DATE (time_out, 'DD-MM-RRRR HH24:MI') between "+
            "   TO_DATE (?3, 'DD-MM-RRRR HH24:MI') "+
			"	AND TO_DATE (?4, 'DD-MM-RRRR HH24:MI') "+
            " THEN time_out "+
			" ELSE TO_CHAR (?4) "+
			" END  time_out, "+
			" CASE  "+
			" WHEN     TO_DATE (time_in, 'DD-MM-RRRR HH24:MI') between "+
            "   TO_DATE (?3, 'DD-MM-RRRR HH24:MI') "+
            "   AND TO_DATE (?4, 'DD-MM-RRRR HH24:MI') "+
            " THEN time_in "+
			" ELSE TO_CHAR (?3) "+
			" END time_in "+
			" FROM (SELECT berth_to loc_cd, (SELECT location_name "+
            "          FROM vs_mh_locmaster "+
            "          WHERE man_loc_cd = berth_to) berth, "+
            " d.calinv_vcn, in_time time_in, berth_out_time time_out "+
			" FROM vs_berth_wise_vsl_mov_vw h, vs_vsinfo_vw d "+
			" WHERE h.vessel_no = d.vessel_no "+
			" AND TO_DATE (NVL(h.berth_out_time,TO_DATE (?4, 'DD-MM-YYYY HH24:MI')),'DD-MM-YYYY HH24:MI') >= "+
            "                TO_DATE (?3, 'DD-MM-YYYY HH24:MI') "+
            " AND TO_DATE (h.in_time, 'DD-MM-YYYY HH24:MI') <= "+
            "               TO_DATE (?4, 'DD-MM-YYYY HH24:MI')) "+
            "                WHERE CALINV_VCN=?1";
		
		
		sql= "SELECT vessel_no, berth_to, (SELECT location_cd "+
             "               FROM vs_mh_locmaster "+
             "              WHERE man_loc_cd = berth_to) berth_code, "+
		     "  TO_CHAR(GREATEST (TO_DATE (in_time, 'DD-MM-RRRR HH24:MI'), "+
		     "            TO_DATE (?3, 'DD-MM-RRRR HH24:MI') "+
		     "           ),'DD-MM-RRRR HH24:MI') work_commmence_time, "+
		     "  TO_CHAR(LEAST (NVL (TO_DATE (berth_out_time, 'DD-MM-RRRR HH24:MI'), "+
		     "               TO_DATE (?4, 'DD-MM-RRRR HH24:MI')  "+
		     "             ), "+
		     "         TO_DATE (?4, 'DD-MM-RRRR HH24:MI') "+
		     "        ),'DD-MM-RRRR HH24:MI') work_finish_time "+
			 "	FROM vs_berth_wise_vsl_mov_vw "+
			 "	WHERE movement_type IN ('Inward', 'Shifting') "+
			 "	AND TO_DATE (TO_DATE (in_time, 'DD-MM-RRRR HH24:MI'), "+
		     "           'DD-MM-RRRR HH24:MI' "+
		     "          ) <= TO_DATE (?4, 'DD-MM-RRRR HH24:MI') "+
			 "	AND NVL (TO_DATE (berth_out_time, 'DD-MM-RRRR HH24:MI'), "+
		     "       TO_DATE (?4, 'DD-MM-RRRR HH24:MI') "+
		     "      ) >= TO_DATE (?3, 'DD-MM-RRRR HH24:MI') "+
			 "	AND vessel_no = ?1 ";
		
		Query query = em.createNativeQuery(sql);
		query.setParameter(1, vcn);
//		query.setParameter(2, outBerth);
		query.setParameter(3, params[1]);
		query.setParameter(4, params[2]);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
        ArrayList<CargoLogSheetHdrEBean> list = new ArrayList<CargoLogSheetHdrEBean>();
		
		for(int i=0;i<holder.size();i++){
			
			CargoLogSheetHdrEBean cargologSheethdrEBean = new CargoLogSheetHdrEBean();
			cargologSheethdrEBean=(CargoLogSheetHdrEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])holder.get(i),new String[]{"vessel_no","location_name","location","berth_in_time_s","berth_out_time_s"},CargoLogSheetHdrEBean.class.getName());
	
		    list.add(cargologSheethdrEBean);
		}
		
		return list;
		
//		String sql=" SELECT VESSEL_NO, MOVEMENT_TYPE, BERTH, BERTH_CD, IN_TIME, BERTH_OUT_TIME, DURATION_IN_HOUR, " +
//				   " BERTH_TYPE, REF_VESSEL_NO, REF_VESSEL_NAME " +
//				   " FROM PO_LOGSHEET_BERTH_VW "+
//				   " WHERE VESSEL_NO=?1";
//		
//		Query query = em.createNativeQuery(sql);
//		query.setParameter(1, vesselNo);
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//		
//		ArrayList<Object> list = new ArrayList<Object>();
//		
//		for(int i=0;i<holder.size();i++)
//		{
//		
//			CargoLogSheetHdrEBean cargologSheethdrEBean = new CargoLogSheetHdrEBean();
//			cargologSheethdrEBean=(CargoLogSheetHdrEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])holder.get(i),new String[]{"vessel_no","movement_type","location_name","location","berth_in_time_s","berth_out_time_s","duration_in_hour","berth_type","ref_vessel_no","ref_vessel_name"},CargoLogSheetHdrEBean.class.getName());
//	
//		    list.add(cargologSheethdrEBean);
//		}
//	
//		return list;
	}

	@Override
    public Object lookUpCalinvVcn(Object ob) {
        Object[] obj=(Object[]) ob;
        String[] params=obj[0].toString().split(",");
       
        String s="";
        
        if(obj[1].toString().equals("ZONE/2")){
        s="SELECT c " +
                "FROM CargoLogSheetVcnViewEBean c " +
                "WHERE TO_DATE(?1,'DD-MM-YYYY HH24:MI') BETWEEN NVL(TO_DATE(c.anchorage_dt,'DD-MM-YYYY HH24:MI'),NULL) " +
                "AND NVL(TO_DATE(c.sailed_date,'DD-MM-YYYY HH24:MI'),TO_DATE(?3,'DD-MM-YYYY HH24:MI')) " +
                "AND c.zone_id=?2 " +
                "ORDER BY c.vessel_no DESC";
        }else{
        s=        " SELECT c " +
                " FROM CargoLogSheetVcnViewEBean c " +
                " WHERE c.zone_id=?2 " +
                " AND c.vessel_no IN ( " +
                " select b.vessel_no " +
                " FROM " +
                " VesselMovementActualViewEBean b " +
                " where b.movement_type in ('Inward','Shifting') " +
                " and to_date(b.in_time,'dd-mm-rrrr hh24:mi') <=to_date(?3,'dd-MM-yyyy HH24:mi') " +
                " and nvl(to_date(b.berth_out_time,'dd-mm-rrrr hh24:mi'), to_date(?1,'dd-MM-yyyy HH24:mi')) >=to_date(?1,'dd-MM-yyyy HH24:mi') " +
                " ) "+
                "ORDER BY c.vessel_no DESC";
        }
       
       
        Query query = em.createQuery(s);
        query.setParameter(1, params[2]);
        query.setParameter(2, obj[1]);
        query.setParameter(3, params[3]);
        @SuppressWarnings("unchecked")
        ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
        return holder;
    }

	@Override
	public Object lookUpBergeVcn(Object ob) {
		String s="SELECT b FROM BergeVCNViewEBean b ORDER BY b.vessel_name";//this.getQuery("4", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookUpUom(Object ob) {
		
//		String sysParamQuery="SELECT PVAL FROM TC_GN_M_SYSTEMPARAMS WHERE PKEY='po.cagoLogSheet.uom.ton'";
//		Query q=em.createNativeQuery(sysParamQuery);
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> paramList= (ArrayList<Object>) q.getResultList();
//		String param=paramList.get(0).toString();
		
		String s="SELECT u FROM UOMEBean u WHERE u.uom_class_cd=?1 ORDER BY u.uom_desc";//this.getQuery("4", "EQL");
		Query query = em.createQuery(s);
		query.setParameter(1, "UT/2");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object deleteCargo(Object ob) {
		try {
			String[] pk=(String[]) ob;
			CargoLogSheetCargoDetailEBean cargo=(CargoLogSheetCargoDetailEBean) 
													em.find(CargoLogSheetCargoDetailEBean.class, 
														new CargoLogSheetCargoDetailPK(pk[0],pk[1]));
			em.remove(cargo);
			em.flush();
			return new String[] {"success", pk[0]};
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object deleteGang(Object ob) {
		try {
			String[] pk=(String[]) ob;
			CargoLogSheetGangDetailEBean gang=(CargoLogSheetGangDetailEBean) 
												em.find(CargoLogSheetGangDetailEBean.class, 
													new CargoLogSheetGangDetailPK(pk[0],pk[1]));
			em.remove(gang);
			em.flush();
			return new String[] {"success", pk[0]};
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object deleteContainer(Object ob) {
		try {
			String[] pk=(String[]) ob;
			CargoLogSheetContainerDetailEBean container=(CargoLogSheetContainerDetailEBean) 
															em.find(CargoLogSheetContainerDetailEBean.class, 
																new CargoLogSheetContainerDetailPK(pk[0],pk[1]));
			em.remove(container);
			em.flush();
			return new String[] {"success", pk[0]};
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object deleteStoppage(Object ob) {
		try {
			String[] pk=(String[]) ob;
			CargoLogSheetStoppageDetailEBean stoppage=(CargoLogSheetStoppageDetailEBean) 
														em.find(CargoLogSheetStoppageDetailEBean.class, 
															new CargoLogSheetStoppageDetailPK(pk[0],pk[1]));
			em.remove(stoppage);
			em.flush();
			return new String[] {"success", pk[0]};
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	private int getMaxCargoSerialNumber(String logSheetNumber)
	{
		String s="SELECT MAX(cargo.cargo_log_srlno) " +
				"FROM CargoLogSheetCargoDetailEBean cargo " +
				"WHERE cargo.log_sheet_no=?1 " ;
				
		Query query = em.createQuery(s);
		query.setParameter(1, logSheetNumber);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxSerialNumber=0;
	
		if(max.get(0)!=null)
		{
			maxSerialNumber = Integer.parseInt(max.get(0).toString());
		} 
	
		
		return maxSerialNumber;
	}
	
	private int getMaxGangSerialNumber(String logSheetNumber)
	{
		String s="SELECT MAX(gang.gang_log_srlno) " +
				"FROM CargoLogSheetGangDetailEBean gang " +
				"WHERE gang.log_sheet_no=?1 " ;
				
		Query query = em.createQuery(s);
		query.setParameter(1, logSheetNumber);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxSerialNumber=0;
	
		if(max.get(0)!=null)
		{
			maxSerialNumber = Integer.parseInt(max.get(0).toString());
		} 
	
		
		return maxSerialNumber;
	}
	
	private int getMaxContainerSerialNumber(String logSheetNumber)
	{
		String s="SELECT MAX(cont.cont_log_srlno) " +
				"FROM CargoLogSheetContainerDetailEBean cont " +
				"WHERE cont.log_sheet_no=?1 " ;
				
		Query query = em.createQuery(s);
		query.setParameter(1, logSheetNumber);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxSerialNumber=0;
	
		if(max.get(0)!=null)
		{
			maxSerialNumber = Integer.parseInt(max.get(0).toString());
		} 
	
		
		return maxSerialNumber;
	}
	
	private int getMaxStoppageSerialNumber(String logSheetNumber)
	{
		String s="SELECT MAX(stoppage.sft_stop_log_srlno) " +
				"FROM CargoLogSheetStoppageDetailEBean stoppage " +
				"WHERE stoppage.log_sheet_no=?1 " ;
				
		Query query = em.createQuery(s);
		query.setParameter(1, logSheetNumber);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxSerialNumber=0;
	
		if(max.get(0)!=null)
		{
			maxSerialNumber = Integer.parseInt(max.get(0).toString());
		} 
	
		
		return maxSerialNumber;
	}
	
	private int getMaxTankerSerialNumber(String logSheetNumber) {
		String s="SELECT MAX(tank.tanker_op_srlno) " +
				"FROM CargoLogSheetTankerDetailEBean tank " +
				"WHERE tank.log_sheet_no=?1 " ;
				
		Query query = em.createQuery(s);
		query.setParameter(1, logSheetNumber);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxSerialNumber=0;
	
		if(max.get(0)!=null)
		{
			maxSerialNumber = Integer.parseInt(max.get(0).toString());
		} 
		return maxSerialNumber;
	}
	
	
	private int getMaxEmployeeSerialNumber(String logSheetNumber) {
		String s="SELECT MAX(emp.emp_srlno) " +
				"FROM CargoLogSheetEmployeeEBean emp " +
				"WHERE emp.log_sheet_no=?1 " ;
				
		Query query = em.createQuery(s);
		query.setParameter(1, logSheetNumber);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxSerialNumber=0;
	
		if(max.get(0)!=null)
		{
			maxSerialNumber = Integer.parseInt(max.get(0).toString());
		} 
		return maxSerialNumber;
	}
	
	private int getMaxPassengerSerialNumber(String logSheetNumber) {
		String s="SELECT MAX(pass.pssenger_srlno) " +
				"FROM CargoLogSheetPassengerDetailEBean pass " +
				"WHERE pass.log_sheet_no=?1 " ;
				
		Query query = em.createQuery(s);
		query.setParameter(1, logSheetNumber);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxSerialNumber=0;
	
		if(max.get(0)!=null)
		{
			maxSerialNumber = Integer.parseInt(max.get(0).toString());
		} 
		return maxSerialNumber;
	}

	private int getMaxEquipmentSerialNumber(String logSheetNumber) {
		String s="SELECT MAX(equip.equip_log_srlno) " +
				"FROM CargoLogSheetEquipmentDetailEBean equip " +
				"WHERE equip.log_sheet_no=?1 " ;
				
		Query query = em.createQuery(s);
		query.setParameter(1, logSheetNumber);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxSerialNumber=0;
	
		if(max.get(0)!=null)
		{
			maxSerialNumber = Integer.parseInt(max.get(0).toString());
		} 
		return maxSerialNumber;
	}
	
	private String getQuery(String queryId,String queryType)
	{
		String sql="SELECT PO_COMMON_UTILITY_PKG.PO_GET_QUERY_STR("+queryId+",'"+queryType+"') FROM DUAL";
		Query query=em.createNativeQuery(sql);
		@SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
		String queryString="";
		
		if(!result.isEmpty())
			queryString=result.get(0).toString();
		
		return queryString;
	}
	 
	@Override
	public Object lookUpIaEaNumnber(Object ob) {
		String[] param=ob.toString().split(",");
		String s="SELECT i FROM ImportExportApplicationViewEBean i " +
				"WHERE i.vcn=?1 " +
				"AND DECODE(i.application_type,'Import','I','Export','E','Transhipment','T')=?2 " +
				"AND i.balance_log_quantity > 0 " +
				"ORDER BY i.ia_ea_no";//this.getQuery("4", "EQL");
		Query query = em.createQuery(s);
		query.setParameter(1, param[0]);
		query.setParameter(2, param[1]);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookUpBgaId(Object ob) {
		String s="SELECT g FROM GangAllocationViewEBean g ORDER BY g.berth_gang_allot_id";//this.getQuery("4", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookUpReason(Object ob) {
		String s="SELECT r FROM ReasonMasterEBean r WHERE r.authorised_by=?1 ORDER BY r.reason_desc";//this.getQuery("4", "EQL");
		Query query = em.createQuery(s);
		query.setParameter(1, ob);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateReasonDescLookup
	* Date of Creation:		19-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To populate the Reason Description.
	*
	********************************************************************/
   	@Override
	public Object populateReasonDescLookup() {
		Query query = em.createQuery(" SELECT r FROM ReasonMasterEBean r WHERE r.del_flag = ?1 AND r.reason_type_cd = ?2 " );
	    query.setParameter(1, "N");
	    query.setParameter(2, "E");
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

	return resultList;
	}

	@Override
	public Object filteredShow(Object ob) {
		
		String[] param = (String[])ob;
		
//		String logSheetNo= param[0].toString();
//		if(logSheetNo.equals(""))
//			logSheetNo=logSheetNo+"%";
//		else
//			logSheetNo="%"+logSheetNo+"%";
		
		String vesselNo= param[0].toString();
		if(vesselNo.equals(""))
			vesselNo=vesselNo+"%";
		else
			vesselNo="%"+vesselNo+"%";
		
		String logSheetDateString= param[1].toString();
		if(logSheetDateString.equals(""))
			logSheetDateString=logSheetDateString+"%";
		else
			logSheetDateString="%"+logSheetDateString+"%";
		
		String shift= param[2].toString();
		if(shift.equals(""))
			shift=shift+"%";
		else
			shift="%"+shift+"%";
		
		String location= param[3].toString();
		if(location.equals(""))
			location=location+"%";
		else
			location="%"+location+"%";
		
		String activity=param[4].toString();
		activity=activity+"%";
		
		String workCommence=param[5].toString();
		if(workCommence.equals(""))
			workCommence=workCommence+"%";
		else
			workCommence="%"+workCommence+"%";
		
		String workFinish=param[6].toString();
		if(workFinish.equals(""))
			workFinish=workFinish+"%";
		else
			workFinish="%"+workFinish+"%";
		
		String vesselName= param[8].toString();
		if(vesselName.equals(""))
			vesselName=vesselName+"%";
		else
			vesselName="%"+vesselName+"%";
		
		Query query = null;
		String q="SELECT c " +
				"FROM CargoLogSheetHdrEBean c " +
				"LEFT JOIN c.shiftBean sh " +
				"LEFT JOIN c.locationBean loc " +
				"LEFT JOIN c.calinvVcn vcn " +
				"WHERE " +
				//"NVL(UPPER(c.log_sheet_no),' ') LIKE ?1 " +
				//"AND " +
				"NVL(UPPER(vcn.vessel_name),' ') LIKE ?9 " +
				"AND NVL(UPPER(vcn.vessel_no),' ') LIKE ?1 " +
				"AND NVL(UPPER(TO_CHAR(c.logsheet_date,'dd-MM-yyyy HH24:mi')),' ') LIKE ?2 " +
				"AND NVL(UPPER(sh.shift_name),' ') LIKE ?3 " +
				"AND NVL(UPPER(loc.location_name),' ') LIKE ?4 " +
				"AND NVL(UPPER(DECODE(c.log_sheet_activity,'Y','Finalize','N','Non Finalize')),' ') LIKE ?5 " +
				"AND NVL(UPPER(TO_CHAR(c.work_commence_time,'dd-MM-yyyy HH24:mi')),' ') LIKE ?6 " +
				"AND NVL(UPPER(TO_CHAR(c.work_finish_time,'dd-MM-yyyy HH24:mi')),' ') LIKE ?7 " +
				"AND c.zone_id LIKE ?8 " +
				"ORDER BY c.logsheet_date,vcn.vessel_no ";
		
			query = em.createQuery(q);
			//query.setParameter("1", logSheetNo.toUpperCase());
			query.setParameter("1", vesselNo.toUpperCase());
			query.setParameter("2", logSheetDateString.toUpperCase());
			query.setParameter("3", shift.toUpperCase());
			query.setParameter("4", location.toUpperCase());
			query.setParameter("5", activity.toUpperCase());
			query.setParameter("6", workCommence.toUpperCase());
			query.setParameter("7", workFinish.toUpperCase());
			query.setParameter("8", param[7].toString());
			query.setParameter("9",vesselName.toUpperCase());
			

			
		//@SuppressWarnings("unchecked")
		//ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		Object[] ret = ModelUtil.getEQLRangeQuery(em, q, new Object[]{vesselNo.toUpperCase(),logSheetDateString.toUpperCase(),shift.toUpperCase(),location.toUpperCase()
				,activity.toUpperCase(),workCommence.toUpperCase(),workFinish.toUpperCase(),param[7].toString(),vesselName.toUpperCase(),param[param.length-2],param[param.length-1]});
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>)ret[0];
	 	resultList.add(ret[1]);
		
		
		return resultList;
	}

	@Override
	public Object deleteEquipment(Object ob) {
		try {
			String[] pk=(String[]) ob;
			CargoLogSheetEquipmentDetailEBean equipment=(CargoLogSheetEquipmentDetailEBean) 
													em.find(CargoLogSheetEquipmentDetailEBean.class, 
														new CargoLogSheetEquipmentDetailPK(pk[0],pk[1]));
			em.remove(equipment);
			em.flush();
			return new String[] {"success", pk[0]};
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object deletePassenger(Object ob) {
		try {
			String[] pk=(String[]) ob;
			CargoLogSheetPassengerDetailEBean passenger=(CargoLogSheetPassengerDetailEBean) 
													em.find(CargoLogSheetPassengerDetailEBean.class, 
														new CargoLogSheetPassengerDetailPK(pk[0],pk[1]));
			em.remove(passenger);
			em.flush();
			return new String[] {"success", pk[0]};
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object deleteTanker(Object ob) {
		try {
			String[] pk=(String[]) ob;
			CargoLogSheetTankerDetailEBean tanker=(CargoLogSheetTankerDetailEBean) 
													em.find(CargoLogSheetTankerDetailEBean.class, 
														new CargoLogSheetTankerDetailPK(pk[0],pk[1]));
			em.remove(tanker);
			em.flush();
			return new String[] {"success", pk[0]};
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}
	
	private String getErrorOracle(Throwable e){
        final String ORACLE = "ORA";
       
        if (e.getCause() != null && e.getCause().toString().contains(ORACLE)){
                return e.getCause().toString();
        } else if(e.getCause() != null){
                return getErrorOracle(e.getCause());
        } else {
                return null;
        }
    }

	@Override
	public Object lookUpExemptedReason(Object ob) {
		String s="SELECT r FROM CargoLogSheetWarfageExemptionViewEBean r ORDER BY r.descript";//this.getQuery("4", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookUpContainerISOCode(Object ob) {
		String s="SELECT r FROM CargoLogSheetContainerISOCodeViewEBean r ORDER BY r.ctr_iso_cd";//this.getQuery("4", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookUpEquipmentNumber(Object ob) {
		String param=ob.toString();
		//String s=this.getQuery("117", "EQL");
		
	//	String eql="SELECT c FROM ResourceEquipmentAllocationDOFDEBean c WHERE c.resource_indent_id = ?1 ORDER BY c.equip_srl_no";
		String eql="SELECT DISTINCT c FROM EquipmentDetailsDetailEBean c,ResourceIndentHeaderEBean d,ResourceIndentEquipmentDetailEBean e " +
	               "WHERE d.vcn = ?1 AND c.del_flag = ?2 AND c.equip_type_cd = e.equip_type_cd AND d.resource_indent_id = e.resource_indent_id ORDER BY c.equip_no";
		Query query = em.createQuery(eql);
		query.setParameter(1, param);
		query.setParameter(2, "N");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	@Override
	public Object lookupResourceIndent(Object ob) {
		String param=ob.toString();
		//String s=this.getQuery("117", "EQL");
//		String eql ="select e "+
//					" from ResourceEquipmentAllocationDOFDEBean e ,ResourceIndentHeaderEBean f "+
//					" where e.resource_indent_id = f.resource_indent_id and f.vcn = ?1 ORDER BY e.equip_srl_no ";
//		String eql ="select f "+
//				" from ResourceEquipmentAllocationDOFDEBean e ,ResourceIndentHeaderEBean f, EquipmentVcnIndentVWEBean g "+
//				" where e.resource_indent_id = f.resource_indent_id and f.vcn = ?1 AND f.vcn = g.calinv_vcn ORDER BY e.equip_srl_no ";

		
//		String eql ="select g "+
//				" from EquipmentHireAssessmentHeaderEBean f, EquipmentUsageEBean g,EquipmentHireAssessmentDetailEBean h "+
//				" where f.vcn = ?1 AND f.eq_hire_assm_id = h.eq_hire_assm_id AND h.eq_hire_assm_id = g.eq_hire_assm_id AND h.hire_assm_srl_no = g.hire_assm_srl_no ORDER BY f.eq_hire_assm_id ";
		
		
//		Query query = em.createQuery(eql);
//		query.setParameter(1, param);
		
		
		
		ResultSet rs = null; 
		Connection con = null;
		ArrayList <ResourceIndentHeaderEBean> holder =new ArrayList <ResourceIndentHeaderEBean>();
		try {
   		con = ModelUtil.getDSConnection();
		Statement st=null;
		st=con.createStatement();
		
			
//		String str= "select g.EQ_HIRE_ASSM_ID,g.RESOURCE_INDENT_ID,f.CFS_NO,i.AGENT_NM,h.VESSEL_NAME "
//				+ " from EQ_TD_EQUIP_HIRE_ASS f, EQ_TH_EQUIP_HIRE_ASS g,EQ_VCN_INDENT_VW h, PO_MH_AGENT i "
//				+ " where  f.eq_hire_assm_id = g.eq_hire_assm_id "
//				+ " AND g.AGENT_CD = i.PARTY_CD "
//				+ " AND g.VCN = h.CALINV_VCN " 				
//				+ " AND g.VCN = '" + param + "' "				
//				+ " ORDER BY f.CFS_NO ";
		
		String str= "select g.RESOURCE_INDENT_ID,i.AGENT_NM,h.VESSEL_NAME "
				+ " from EQ_TH_RESOURCE_INDENT g,EQ_VCN_INDENT_VW h, PO_MH_AGENT i "				
				+ " where g.STEVEDOR_AGENT = i.PARTY_CD "
				+ " AND g.VCN = h.CALINV_VCN " 				
				+ " AND g.VCN = '" + param + "' "				
				+ " ORDER BY g.RESOURCE_INDENT_ID ";
		
		rs= st.executeQuery(str);
		while(rs.next()){
			ResourceIndentHeaderEBean resourceIndentHeaderEBeanTemp = new ResourceIndentHeaderEBean();
		//	equipmentHireAssessmentHeaderEBeaTemp.setEq_hire_assm_id(rs.getString("EQ_HIRE_ASSM_ID"));
			resourceIndentHeaderEBeanTemp.setResource_indent_id(rs.getString("RESOURCE_INDENT_ID"));
		//	equipmentHireAssessmentHeaderEBeaTemp.setCfs_no(rs.getString("CFS_NO"));
			resourceIndentHeaderEBeanTemp.setStevedor_agent_name(rs.getString("AGENT_NM"));
			resourceIndentHeaderEBeanTemp.setVessel_name(rs.getString("VESSEL_NAME"));
			
			holder.add(resourceIndentHeaderEBeanTemp);
		}
		rs.close();
		con.close();
		
		}catch (Exception e) {
			e.printStackTrace();
		}		
				
	//	@SuppressWarnings("unchecked")
	//	ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
		
//		
//		Query query = em.createQuery(eql);
//		query.setParameter(1, param);
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
//		
//		ArrayList<ResourceEquipmentAllocationDOFDEBean> list = new ArrayList<ResourceEquipmentAllocationDOFDEBean>();
//		
//		for(int i=0;i<resultList.size();i++){
//			
//			ResourceEquipmentAllocationDOFDEBean rEBean = new ResourceEquipmentAllocationDOFDEBean();
//			rEBean=(ResourceEquipmentAllocationDOFDEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"resource_indent_id"},ResourceEquipmentAllocationDOFDEBean.class.getName());
//	
//		    list.add(rEBean);
//		}
//		
//		return list;
		
		
	}

	@Override
	public Object lookUpLicence(Object ob) {
		String s="SELECT r FROM PvtEquipmentLicenseEBean r ORDER BY r.license_id";//this.getQuery("4", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	//############################################ modified by Subhajit ##########################################################//
	@Override
	public Object lookUpCargoCode(Object ob) {
		
		String s="";
		Query query = null;
		String[] params=ob.toString().split(",");
		String[] dummyVessel = params[2].split("/");
		if(dummyVessel[1].equals("0000"))
		{
//		 s="SELECT r FROM CargoEBean r " +
//				" WHERE r.cargo_cd IN " +
//				"(" +
//				"  SELECT i.cargo_cd FROM WharfageRateMasterEBean i " +
//			//	"  WHERE i.vcn=?1 " +
//				")";
			s="SELECT w " +
					"FROM WharfageRateMasterEBean w " +
					"WHERE w.sor_slab_id IN " +
					"(" +
						"SELECT MIN(h.sor_slab_id) " +
						"FROM WharfageRateMasterEBean h " +
						"GROUP BY h.cargo_cd " +
					") order by w.cargo_desc " ;
		  query = em.createQuery(s);
		}
		else{
		s="SELECT w " +
				"FROM WharfageRateMasterEBean w " +
				"WHERE w.sor_slab_id IN " +
				"(" +
					"SELECT MIN(h.sor_slab_id) " +
					"FROM WharfageRateMasterEBean h " +
					"GROUP BY h.cargo_cd " +
				") " +
				"AND w.cargo_cd IN " +
				" ( " +
				"  SELECT i.cargo_cd FROM ImportExportApplicationViewEBean i " +
				"  WHERE i.vcn=?1 " +
				"  AND DECODE(i.application_type,'Import','I','Export','E','Transhipment','T')=?2 " +
				" ) " +
				"ORDER BY w.cargo_desc";
		
		query = em.createQuery(s);
		query.setParameter(1, params[0]);
		query.setParameter(2, params[1]);
		}
		
		//this.getQuery("4", "EQL");
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	//############################################ modified by Subhajit ##########################################################//
	@Override
	public Object validateContainer(Object ob) {
		String sql="SELECT PO_PROCESS_PKG.PO_VALIDATE_CONT_NO('"+ob.toString()+"') FROM DUAL";
		Query query=em.createNativeQuery(sql);
		@SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
		String queryString="";
		
		if(!result.isEmpty())
			queryString=result.get(0).toString();
		
		return queryString;
	}
	
	@Override
	public Object lookUpEmployee(Object ob) {
		
		String[] filters=(String[]) ob.toString().split(",");
		
		@SuppressWarnings("unused")
		Date logSheetDate=ModelUtil.stringToDate(filters[0].toString());
		
		//String s="SELECT c FROM CargoLogSheetEmployeeViewEBean c WHERE c.current_shift_date=?1 AND c.shift_id=?2 ORDER BY c.employee_roll";
		
		String s=this.getQuery("187", "EQL");
		Query query = em.createQuery(s);
		
//		query.setParameter(1, logSheetDate);
//		query.setParameter(2, filters[1].toString());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookUpDesignation(Object ob) {
		String s=this.getQuery("188", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object deleteEmployee(Object ob) {
		try {
			String[] pk=(String[]) ob;
			CargoLogSheetEmployeeEBean employee=(CargoLogSheetEmployeeEBean) 
														em.find(CargoLogSheetEmployeeEBean.class, 
															new CargoLogSheetEmployeePK(pk[0],pk[1]));
			em.remove(employee);
			em.flush();
			return new String[] {"success", pk[0]};
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object lookUpContainerLoadType(Object ob) {
		String s="SELECT r FROM ContainerLoadEBean r ORDER BY r.ctr_load_desc";//this.getQuery("4", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookUpGang(Object ob) {
		
		Object[] totalParam=(Object[]) ob;
		
		String[] param=(String[]) totalParam[0].toString().split(",");
		String gangs=totalParam[1].toString();
		
		String s="SELECT r " +
				"FROM CargoLogSheetGangViewEBean r " +
				"WHERE r.vcn=?1 " +
				"AND TO_CHAR(r.actual_date_of_work,'dd-MM-yyyy')  LIKE ?2 " +
				"AND r.shift=?3 " +
				"AND instr(?4,r.berth_gang_allot_id) = 0 " +
				"ORDER BY r.gang_number";
		
		Query query = em.createQuery(s);
		query.setParameter(1, param[0]);
		query.setParameter(2, param[1]);
		query.setParameter(3, param[2]);
		query.setParameter(4, gangs);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder=new ArrayList(); 
		holder =(ArrayList<Object>) query.getResultList();
		if(holder.size() ==0)
		{
			s=" SELECT r " +
			  " FROM CargoLogSheetGangViewEBean r WHERE r.vcn='TUT1200001' " +
			  " AND TO_CHAR(r.actual_date_of_work,'dd-MM-yyyy')='15-02-2012' " +
			  " AND r.shift='1' " ;
			query = em.createQuery(s);
			holder =(ArrayList<Object>) query.getResultList();
		}
		
		return holder;
	}

	@Override
	public Object getActualBerthingDates(Object ob) {
		String s="SELECT a.actual_time_in, a.actual_time_out "+
				 "FROM ActualBerthingDtlEBean a,VesselNoEBean v "+
				 "WHERE a.vessel_no=v.vessel_no "+
				 "AND v.calinv_vcn=?1";
		Query query = em.createQuery(s);
		query.setParameter(1, ob.toString());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	@Override
	public Object lookUpIaEaNumberContainer(Object ob) {
//		Object[] values=(Object[]) ob;
//		
//		String[] param=values[0].toString().split(",");
//		String containers=values[1].toString();
//		
//		String prevCont="SELECT c.container_no FROM CargoLogSheetContainerDetailEBean c WHERE c.vcn=?1";
//		Query qry = em.createQuery(prevCont);
//		qry.setParameter(1, param[0]);
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> contanerList= (ArrayList<Object>) qry.getResultList();
//		
//		for(int i=0;i<contanerList.size();i++)
//		{
//			if(containers.equals(" "))
//				containers="'"+contanerList.get(i).toString()+"'";
//			else
//				containers=containers+",'"+contanerList.get(i).toString()+"'";
//		}
//		
//		String s="SELECT i FROM CargoLogSheetImportExportApplicationContainerViewEBean i " +
//				"WHERE i.vcn=?1 " +
//				"AND DECODE(i.application_type,'Import','I','Export','E','Transhipment','T')=?2 " +
//				"AND instr(?3,i.container_no) = 0 " +
//				"ORDER BY i.container_no";
//		
//		Query query = em.createQuery(s);
//		query.setParameter(1, param[0]);
//		query.setParameter(2, param[1]);
//		query.setParameter(3, containers);
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//		return holder;
		
		String[] param=ob.toString().split(",");
		String s="SELECT i FROM CargoLogSheetImportExportApplicationContainerViewEBean i " +
				 "WHERE i.vcn=?1 " +
				 "AND DECODE(i.application_type,'Import','I','Export','E','Transhipment','T')=?2 " +
				 "ORDER BY i.container_no";

		Query query = em.createQuery(s);
		query.setParameter(1, param[0]);
		query.setParameter(2, param[1]);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
		
	}
	
	@Override
	public Object lookupOperator(Object ob) {
		String sql="SELECT VALUE FROM SYSTEM_PARAMETERS WHERE DESCRIPTION='po.logsheet.operator.designation'";
		Query query=em.createNativeQuery(sql);
		@SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
		String designationCode="";
		
		if(!result.isEmpty())
			designationCode=result.get(0).toString();
		
		String s="SELECT c FROM CHLPEmployeeEBean c WHERE c.designation_id IN (" + designationCode + ") ";
		Query q= em.createQuery(s);
		//q.setParameter(1, designationCode);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) q.getResultList();
		return holder;
		
		
	}

	@Override
	public Object lookUpLiterageLocation(Object ob) {
		String s="SELECT l FROM LocationEBean l ORDER BY l.location_name";
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object getConvertedQuantity(Object ob) 
	{
		Object[] obj=(Object[]) ob;
		String s="SELECT PO_PROCESS_PKG.FUNC_GET_UNIT_CONV_FACTOR('U/1',?1,?2)FROM DUAL";
		Query query = em.createNativeQuery(s);
		query.setParameter(1, obj[0].toString());
		query.setParameter(2, obj[4].toString());
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		double converter=Double.parseDouble(holder.get(0).toString());
		double quantity=1;
		try {
			quantity = Double.parseDouble(obj[1].toString());
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		double quantityMt=1;
		try {
			quantityMt = Double.parseDouble(obj[2].toString());
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		double convertedQuantity=0;
		DecimalFormat df = new DecimalFormat("##############.###");
		
		if(obj[3].toString().equals("1"))
		{
			convertedQuantity=quantity*converter;
		}
		
		if(obj[3].toString().equals("2"))
		{
			convertedQuantity=quantityMt/converter;
		}
		
		return df.format(convertedQuantity);
	}

	@Override
    public String lookupAutoVcn(String[] params) {
        String s="";
        if(params[3].equals("ZONE/2")){
		 s="SELECT vessel_no,vessel_name,vessel_type,vessel_type_code, " +
	                " TO_CHAR(actual_time_in,'dd-MM-yyyy'),TO_CHAR(actual_time_out,'dd-MM-yyyy'),calinv_vcn " +
	                " FROM CargoLogSheetVcnViewEBean c " +
	                " WHERE TO_DATE(:shiftStart,'DD-MM-YYYY HH24:MI') BETWEEN NVL(TO_DATE(c.anchorage_dt,'DD-MM-YYYY HH24:MI'),NULL) " +
	                " AND NVL(TO_DATE(c.sailed_date,'DD-MM-YYYY HH24:MI'),TO_DATE(:shiftEnd,'DD-MM-YYYY HH24:MI')) " +
	                " AND c.zone_id=:zoneId " +
	                " AND UPPER(vessel_no) LIKE UPPER(:vessel_no) "+
	                " ORDER BY c.vessel_no DESC";
        }else{
		 s="SELECT vessel_no,vessel_name,vessel_type,vessel_type_code, " +
                " TO_CHAR(actual_time_in,'dd-MM-yyyy'),TO_CHAR(actual_time_out,'dd-MM-yyyy'),calinv_vcn " +
                " FROM CargoLogSheetVcnViewEBean c " +
                " WHERE c.zone_id=:zoneId " +
                " AND c.vessel_no IN ( " +
                " select b.vessel_no " +
                " FROM " +
                " VesselMovementActualViewEBean b " +
                " where b.movement_type in ('Inward','Shifting') " +
                " and to_date(b.in_time,'dd-mm-rrrr hh24:mi') <=to_date(:shiftEnd,'dd-MM-yyyy HH24:mi') " +
                " and nvl(to_date(b.berth_out_time,'dd-mm-rrrr hh24:mi'), to_date(:shiftStart,'dd-MM-yyyy HH24:mi')) >=to_date(:shiftStart,'dd-MM-yyyy HH24:mi') " +
                " ) " +
                " AND UPPER(vessel_no) LIKE UPPER(:vessel_no) "+
                "ORDER BY c.vessel_no DESC";
        }
        return ModelUtil.getAutoCompleteLOV(em,s,params);
	}

	//############################################ modified by Subhajit ##########################################################//
	@Override
	public String lookupAutoCargoCode(String[] params) {
		
		String s=null;
		String[] dummyVessel = params[6].split("/");
		if(dummyVessel[1].equals("0000"))
		{
			
			    String[] prms={params[0],params[1]};
			  

			s="SELECT cargo.cargo_cd_desc,w.cargo_cd,uom.uom_desc,w.uom_cd " +
					"FROM WharfageRateMasterEBean w " +
					"LEFT JOIN w.cargoBean cargo " +
					"LEFT JOIN w.uomBean uom " +
					"WHERE w.sor_slab_id IN " +
					"(" +
						"SELECT MIN(h.sor_slab_id) " +
						"FROM WharfageRateMasterEBean h " +
						"GROUP BY h.cargo_cd " +
					")" +
					"AND UPPER(w.cargo_desc) LIKE UPPER(:cargo)" +	
					" order by w.cargo_desc " ;
			 
		      return ModelUtil.getAutoCompleteLOV(em,s,prms);
		}
		else
		{
			
			    String[] prms={params[0],params[1],params[2],params[3],params[4],params[5]};
			    
		 s="SELECT cargo.cargo_cd_desc,w.cargo_cd,uom.uom_desc,w.uom_cd " +
				"FROM WharfageRateMasterEBean w " +
				"LEFT JOIN w.cargoBean cargo " +
				"LEFT JOIN w.uomBean uom " +
				"WHERE w.sor_slab_id IN " +
				"(" +
					"SELECT MIN(h.sor_slab_id) " +
					"FROM WharfageRateMasterEBean h " +
					"GROUP BY h.cargo_cd " +
				") " +
				"AND w.cargo_cd IN " +
				"(" +
				"  SELECT i.cargo_cd FROM ImportExportApplicationViewEBean i " +
				"  WHERE i.vcn=:vcn " +
				"  AND DECODE(i.application_type,'Import','I','Export','E','Transhipment','T')=:iaEaFlag " +
				") " +
				"AND UPPER(cargo.cargo_cd_desc) LIKE UPPER(:cargo)" +
				"ORDER BY w.cargo_desc";
		   
		  return ModelUtil.getAutoCompleteLOV(em,s,prms);
		}
		
		
	}
	//############################################ modified by Subhajit ##########################################################//
	@Override
	public String lookupAutoEmployee(String[] params) {
		String s="SELECT employee_roll,employee_name,designation_name,designation_id  " +
				"FROM CargoLogSheetEmployeeViewEBean c " +
				"WHERE UPPER(c.employee_roll) like UPPER(:roll) " +
				" ORDER BY c.employee_roll";
		
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	}

	@Override
	public String lookupAutoGang(String[] params) {
		
		
		String s="SELECT gang_number,type_of_indent,indent_code,agent_name,cargo_cd_desc,berth_gang_allot_id,cargo_cd,type_of_indent " +
				"FROM CargoLogSheetGangViewEBean r " +
				"WHERE r.vcn=:vcn " +
				"AND TO_CHAR(r.actual_date_of_work,'dd-MM-yyyy')  LIKE :act " +
				"AND r.shift=:shift " +
				"AND instr(:gangs,r.berth_gang_allot_id) = 0 " +
				"AND UPPER(r.gang_number) LIKE UPPER(:gang_number) " +
				"ORDER BY r.gang_number";
		
		
		String ret= ModelUtil.getAutoCompleteLOV(em,s,params);
		if(ret.length()==0)
		{
			s=" SELECT gang_number,type_of_indent,indent_code,agent_name,cargo_cd_desc,berth_gang_allot_id,cargo_cd,type_of_indent " +
					  " FROM CargoLogSheetGangViewEBean r WHERE r.vcn=:vcn " +
					  " AND TO_CHAR(r.actual_date_of_work,'dd-MM-yyyy')=:act " +
					  " AND r.shift=:shift " +
					  " AND instr(:gangs,r.berth_gang_allot_id) = 0 " +
					  " AND UPPER(r.gang_number) LIKE UPPER(:gang_number) " +
					  " ORDER BY r.gang_number";
			
			params[3]="TUT1200001";
			params[5]="1";
			params[7]="15-02-2012";
			ret= ModelUtil.getAutoCompleteLOV(em,s,params);
		}
		
		return ret;
		
	}

	@Override
	public String lookupAutoIaEaNumnber(String[] params) {
		String s="SELECT ia_ea_no,item_no,agent_name,cargo_cd_desc,filed_quantity," +
				 "handled_quantity,balance_log_quantity,cargo_cd,party_cd,uom_desc,quantity_uom,pol_flag " +
				 "FROM ImportExportApplicationViewEBean i " +
				 "WHERE i.vcn=:vcn " +
				 "AND DECODE(i.application_type,'Import','I','Export','E','Transhipment','T')=:iet " +
				 "AND i.balance_log_quantity > 0 " +
				 "AND UPPER(i.ia_ea_no) like UPPER(:iaEa) " +
				 "ORDER BY i.ia_ea_no";
		
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	}
	
	@Override
	public String lookupAutoReason(String[] params) {
		String s="SELECT reason_desc,reason_option,reason_cd,reason_option " +
				"FROM ReasonMasterEBean r " +
				"WHERE r.authorised_by=:auth " +
				"AND UPPER(r.reason_desc) like UPPER(:reason) " +
				//"OR UPPER(r.reason_type_cd) like UPPER(:reason) " +
				"ORDER BY r.reason_desc";//this.getQuery("4", "EQL");
		
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	}
	
	@Override
	public String lookupAutoReasonStoppage(String[] params) {
		String s="SELECT reason_desc,reason_type_cd,reason_option,reason_cd,reason_option " +
				"FROM ReasonMasterEBean r " +
				"WHERE r.authorised_by=:auth " +
				"AND UPPER(r.reason_desc) like UPPER(:reason) " +
				//"OR UPPER(r.reason_type_cd) like UPPER(:reason) " +
				"ORDER BY r.reason_desc";//this.getQuery("4", "EQL");
		
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	}

	@Override
	public String lookupAutoOperator(String[] params) {
		String sql="SELECT VALUE FROM SYSTEM_PARAMETERS WHERE DESCRIPTION='po.logsheet.operator.designation'";
		Query query=em.createNativeQuery(sql);
		@SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
		String designationCode="";
		
		if(!result.isEmpty())
			designationCode=result.get(0).toString();
		
		String s="SELECT c.employee_name,c.employee_roll,d.designation_name " +
				"FROM CHLPEmployeeEBean c " +
				"LEFT JOIN c.desigantionEBean d " +
				"WHERE c.designation_id IN (" + designationCode + ") " +
				"AND UPPER(c.employee_name) LIKE UPPER(:op) " +
				"OR UPPER(c.employee_roll) LIKE UPPER(:op) ";
		
		
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	}

	@Override
	public Object checkExistingLogSheet(Object data) {
		Object[] params=(Object[]) data;
		
		String s=" SELECT c " +
				 " FROM CargoLogSheetHdrEBean c " +
				 " WHERE c.logsheet_date=?1 " +
				 " AND c.shift=?2 " +
				 " AND c.vcn=?3 " +
				 " AND c.location=?4 ";

		Query query = em.createQuery(s);
		query.setParameter(1, params[0]);
		query.setParameter(2, params[1]);
		query.setParameter(3, params[2]);
		query.setParameter(4, params[3]);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		if(holder.size()==0)
			return false;
		else
			return true;
	}
	
}
