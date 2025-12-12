/*********************************************************************
*
* File Name:				CHLPEmployeeEBean.java
* Date of Creation:		    10-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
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
package model.chlp.master.employee;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.chlp.master.department.CHLPDepartmentEBean;
import model.chlp.master.designation.CHLPDesignationEBean;
import model.chlp.transaction.incentive.IncentiveEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetCargoDetailEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetEmployeeEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="CHLP_M_EMPLOYEE")
public class CHLPEmployeeEBean implements IAuditEBean, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -873813774752677316L;
	@Id private String employee_roll; //PK
	    
	    private String employee_name;
	    
	    private String designation_id;
	    
	    @Transient
	    private String designation_name;
	    
	    private String department_id;
	    
	    @Transient
	    private String department_name;
	    
	    @Temporal(TemporalType.TIMESTAMP)
	    private Date date_of_birth;
	    
	    @Temporal(TemporalType.TIMESTAMP)
	    private Date date_of_joining;
	    
	    private String gpf_no;
	    private String sb_account_no;
	    private String blood_group;
	    
	    private String present_address1;
	    private String present_address2;
	    private String present_district;
	    private String present_state;
	    private String present_country;
	    private String present_postal_code;

	    private String parmanent_address1;
	    private String parmanent_address2;
	    private String parmanent_district;
	    private String parmanent_state;
	    private String parmanent_country;
	    private String parmanent_postal_code;    

	    private String panel_hospital;
	    private String act_deact_flag;
	    private String created_by;
	    
	    @Temporal(TemporalType.TIMESTAMP)
	    private Date created_on;
	    
	    private String modified_by;
	    
	    @Temporal(TemporalType.TIMESTAMP)
	    private Date modified_on;	
	    
	    private String roll_no;
	    
		@Transient
		private String actDeactFlagDesc;
		
		@NotFound(action=NotFoundAction.IGNORE)
	    @JoinColumn(name = "department_id", referencedColumnName = "department_id",insertable=false, updatable=false)
	    @ManyToOne
	    private CHLPDepartmentEBean  departmentEBean;

		@NotFound(action=NotFoundAction.IGNORE)
	    @JoinColumn(name = "designation_id", referencedColumnName = "designation_id",insertable=false, updatable=false)
	    @ManyToOne
	    private CHLPDesignationEBean  desigantionEBean;	    
	    
	    // Ayan Start
	    
	    @OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "employee_roll")
		@Transient private CargoLogSheetEmployeeEBean emp;

	    @OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "employee_roll")
		@Transient private CargoLogSheetCargoDetailEBean empCargo;
	    
	    // Ayan End
	    
	/**
		 * @return the employee_roll
		 */
		public String getEmployee_roll() {
			return employee_roll;
		}

		/**
		 * @param employee_roll the employee_roll to set
		 */
		public void setEmployee_roll(String employee_roll) {
			this.employee_roll = employee_roll;
		}

	/**
		 * @return the employee_name
		 */
		public String getEmployee_name() {
			return employee_name;
		}

		/**
		 * @param employee_name the employee_name to set
		 */
		public void setEmployee_name(String employee_name) {
			this.employee_name = employee_name;
		}

	/**
		 * @return the departmentEBean
		 */
		public CHLPDepartmentEBean getDepartmentEBean() {
			return departmentEBean;
		}

		/**
		 * @param departmentEBean the departmentEBean to set
		 */
		public void setDepartmentEBean(CHLPDepartmentEBean departmentEBean) {
			this.departmentEBean = departmentEBean;
		}

		/**
		 * @return the desigantionEBean
		 */
		public CHLPDesignationEBean getDesigantionEBean() {
			return desigantionEBean;
		}

		/**
		 * @param desigantionEBean the desigantionEBean to set
		 */
		public void setDesigantionEBean(CHLPDesignationEBean desigantionEBean) {
			this.desigantionEBean = desigantionEBean;
		}

	/**
		 * @return the designation_id
		 */
		public String getDesignation_id() {
			return designation_id;
		}

		/**
		 * @param designation_id the designation_id to set
		 */
		public void setDesignation_id(String designation_id) {
			this.designation_id = designation_id;
		}

		/**
		 * @return the designation_name
		 */
		public String getDesignation_name() {
			if(this.desigantionEBean != null)
			return this.desigantionEBean.getDesignation_name();
			else
			return designation_name;
		}

		/**
		 * @param designation_name the designation_name to set
		 */
		public void setDesignation_name(String designation_name) {
			this.designation_name = designation_name;
		}

	/**
		 * @return the department_id
		 */
		public String getDepartment_id() {
			return department_id;
		}

		/**
		 * @param department_id the department_id to set
		 */
		public void setDepartment_id(String department_id) {
			this.department_id = department_id;
		}

		/**
		 * @return the department_name
		 */
		public String getDepartment_name() {
			if(this.departmentEBean != null)
			return this.departmentEBean.getDepartment_name();
			else
			return department_name;
		}

		/**
		 * @param department_name the department_name to set
		 */
		public void setDepartment_name(String department_name) {
			this.department_name = department_name;
		}

	/**
		 * @return the date_of_birth
		 */
		public Date getDate_of_birth() {
			return date_of_birth;
		}

		/**
		 * @param date_of_birth the date_of_birth to set
		 */
		public void setDate_of_birth(Date date_of_birth) {
			this.date_of_birth = date_of_birth;
		}

		public String getDate_of_birth_s() {
			return ModelUtil.dateYYYYToString(this.date_of_birth);
		}

		public void setDate_of_birth_s(String date_of_birth_s) {
			this.date_of_birth=ModelUtil.stringToDateYYYY(date_of_birth_s);
		}
		
		/**
		 * @return the date_of_joining
		 */
		public Date getDate_of_joining() {
			return date_of_joining;
		}

		/**
		 * @param date_of_joining the date_of_joining to set
		 */
		public void setDate_of_joining(Date date_of_joining) {
			this.date_of_joining = date_of_joining;
		}

		public String getDate_of_joining_s() {
			return ModelUtil.dateYYYYToString(this.date_of_joining);
		}

		public void setDate_of_joining_s(String date_of_joining_s) {
			this.date_of_joining=ModelUtil.stringToDateYYYY(date_of_joining_s);
		}

	/**
		 * @return the gpf_no
		 */
		public String getGpf_no() {
			return gpf_no;
		}

		/**
		 * @param gpf_no the gpf_no to set
		 */
		public void setGpf_no(String gpf_no) {
			this.gpf_no = gpf_no;
		}

		/**
		 * @return the sb_account_no
		 */
		public String getSb_account_no() {
			return sb_account_no;
		}

		/**
		 * @param sb_account_no the sb_account_no to set
		 */
		public void setSb_account_no(String sb_account_no) {
			this.sb_account_no = sb_account_no;
		}

	/**
		 * @return the blood_group
		 */
		public String getBlood_group() {
			return blood_group;
		}

		/**
		 * @param blood_group the blood_group to set
		 */
		public void setBlood_group(String blood_group) {
			this.blood_group = blood_group;
		}

		/**
		 * @return the present_address1
		 */
		public String getPresent_address1() {
			return present_address1;
		}

		/**
		 * @param present_address1 the present_address1 to set
		 */
		public void setPresent_address1(String present_address1) {
			this.present_address1 = present_address1;
		}

		/**
		 * @return the present_address2
		 */
		public String getPresent_address2() {
			return present_address2;
		}

		/**
		 * @param present_address2 the present_address2 to set
		 */
		public void setPresent_address2(String present_address2) {
			this.present_address2 = present_address2;
		}

		/**
		 * @return the present_district
		 */
		public String getPresent_district() {
			return present_district;
		}

		/**
		 * @param present_district the present_district to set
		 */
		public void setPresent_district(String present_district) {
			this.present_district = present_district;
		}

		/**
		 * @return the present_state
		 */
		public String getPresent_state() {
			return present_state;
		}

		/**
		 * @param present_state the present_state to set
		 */
		public void setPresent_state(String present_state) {
			this.present_state = present_state;
		}

		/**
		 * @return the present_country
		 */
		public String getPresent_country() {
			return present_country;
		}

		/**
		 * @param present_country the present_country to set
		 */
		public void setPresent_country(String present_country) {
			this.present_country = present_country;
		}

		/**
		 * @return the present_postal_code
		 */
		public String getPresent_postal_code() {
			return present_postal_code;
		}

		/**
		 * @param present_postal_code the present_postal_code to set
		 */
		public void setPresent_postal_code(String present_postal_code) {
			this.present_postal_code = present_postal_code;
		}

	/**
		 * @return the parmanent_address1
		 */
		public String getParmanent_address1() {
			return parmanent_address1;
		}

		/**
		 * @param parmanent_address1 the parmanent_address1 to set
		 */
		public void setParmanent_address1(String parmanent_address1) {
			this.parmanent_address1 = parmanent_address1;
		}

		/**
		 * @return the parmanent_address2
		 */
		public String getParmanent_address2() {
			return parmanent_address2;
		}

		/**
		 * @param parmanent_address2 the parmanent_address2 to set
		 */
		public void setParmanent_address2(String parmanent_address2) {
			this.parmanent_address2 = parmanent_address2;
		}

		/**
		 * @return the parmanent_district
		 */
		public String getParmanent_district() {
			return parmanent_district;
		}

		/**
		 * @param parmanent_district the parmanent_district to set
		 */
		public void setParmanent_district(String parmanent_district) {
			this.parmanent_district = parmanent_district;
		}

		/**
		 * @return the parmanent_state
		 */
		public String getParmanent_state() {
			return parmanent_state;
		}

		/**
		 * @param parmanent_state the parmanent_state to set
		 */
		public void setParmanent_state(String parmanent_state) {
			this.parmanent_state = parmanent_state;
		}

		/**
		 * @return the parmanent_country
		 */
		public String getParmanent_country() {
			return parmanent_country;
		}

		/**
		 * @param parmanent_country the parmanent_country to set
		 */
		public void setParmanent_country(String parmanent_country) {
			this.parmanent_country = parmanent_country;
		}

		/**
		 * @return the parmanent_postal_code
		 */
		public String getParmanent_postal_code() {
			return parmanent_postal_code;
		}

		/**
		 * @param parmanent_postal_code the parmanent_postal_code to set
		 */
		public void setParmanent_postal_code(String parmanent_postal_code) {
			this.parmanent_postal_code = parmanent_postal_code;
		}

	/**
		 * @return the panel_hospital
		 */
		public String getPanel_hospital() {
			return panel_hospital;
		}

		/**
		 * @param panel_hospital the panel_hospital to set
		 */
		public void setPanel_hospital(String panel_hospital) {
			this.panel_hospital = panel_hospital;
		}

	/**
		 * @return the act_deact_flag
		 */
		public String getAct_deact_flag() {
			return act_deact_flag;
		}

		/**
		 * @param act_deact_flag the act_deact_flag to set
		 */
		public void setAct_deact_flag(String act_deact_flag) {
			this.act_deact_flag = act_deact_flag;
		}

		/**
		 * @return the actDeactFlagDesc
		 */
		public String getActDeactFlagDesc() {
			
			if(this.act_deact_flag != null)
			{
				if(this.act_deact_flag.equals("N"))
					return "Yes";
				else 
					if(this.act_deact_flag.equals("Y"))
						return "No";
					else 
						if(this.act_deact_flag.equals("S"))
							return "Suspended";
						else 
							if(this.act_deact_flag.equals("R"))
								return "Retired";
				
					else
						return "...";
			}
			
			return actDeactFlagDesc;
		}

		/**
		 * @param actDeactFlagDesc the actDeactFlagDesc to set
		 */
		public void setActDeactFlagDesc(String actDeactFlagDesc) {
			this.actDeactFlagDesc = actDeactFlagDesc;
		}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getCreated_by()
	 */
	@Override
	public String getCreated_by() {
		// TODO Auto-generated method stub
		return created_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setCreated_by(java.lang.String)
	 */
	@Override
	public void setCreated_by(String created_by) {
		// TODO Auto-generated method stub
		this.created_by = created_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getModified_by()
	 */
	@Override
	public String getModified_by() {
		// TODO Auto-generated method stub
		return modified_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setModified_by(java.lang.String)
	 */
	@Override
	public void setModified_by(String modified_by) {
		// TODO Auto-generated method stub
		this.modified_by = modified_by;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getCreated_on()
	 */
	@Override
	public Date getCreated_on() {
		// TODO Auto-generated method stub
		return created_on;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setCreated_on(java.util.Date)
	 */
	@Override
	public void setCreated_on(Date created_on) {
		// TODO Auto-generated method stub
		this.created_on = created_on;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#getModified_on()
	 */
	@Override
	public Date getModified_on() {
		// TODO Auto-generated method stub
		return modified_on;
	}

	/* (non-Javadoc)
	 * @see model.util.IAuditEBean#setModified_on(java.util.Date)
	 */
	@Override
	public void setModified_on(Date modified_on) {
		// TODO Auto-generated method stub
		this.modified_on = modified_on;
	}
	
	/**
	 * @return the roll_no
	 */
	public String getRoll_no() {
		return roll_no;
	}

	/**
	 * @param roll_no the roll_no to set
	 */
	public void setRoll_no(String roll_no) {
		this.roll_no = roll_no;
	}

	//Dipika added the following //
	public CargoLogSheetEmployeeEBean getEmp() {
		return emp;
	}

	public void setEmp(CargoLogSheetEmployeeEBean emp) {
		this.emp = emp;
	}

	public CargoLogSheetCargoDetailEBean getEmpCargo() {
		return empCargo;
	}

	public void setEmpCargo(CargoLogSheetCargoDetailEBean empCargo) {
		this.empCargo = empCargo;
	}

	
	

}
