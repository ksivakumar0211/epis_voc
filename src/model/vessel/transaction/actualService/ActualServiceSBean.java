package model.vessel.transaction.actualService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.transaction.calinv.CALINVEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoEndorsementViewEBean;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.common.VslServiceViewEBean;
import model.vessel.master.serviceType.ServiceTypeEBean;
import model.vessel.transaction.servicePlan.ServicePlanDtlEBean;
import model.vessel.transaction.servicePlan.ServicePlanDtlOfDtlEBean;
import model.vessel.transaction.servicePlan.ServicePlanDtlPK;

@Stateless
public class ActualServiceSBean implements ActualServiceSBeanRemote,ActualServiceSBeanLocal{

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

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}}
