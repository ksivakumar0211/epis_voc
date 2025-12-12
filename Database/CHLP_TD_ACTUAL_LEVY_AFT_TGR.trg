CREATE OR REPLACE TRIGGER EPISVOC."CHLP_TD_ACTUAL_LEVY_AFT_TGR" 
   AFTER INSERT
   ON EPISVOC.CHLP_TD_ACTUAL_LEVY    FOR EACH ROW
DECLARE
   l_transaction_no   gn_th_invoice.transaction_no%TYPE;
   l_cfs_date         chlp_th_actual_levy.tran_dt%TYPE;
   l_ley_cd           chlp_th_adv_levy_chg.tran_no%TYPE;
   l_cnt              NUMBER;
   PRAGMA AUTONOMOUS_TRANSACTION;
BEGIN
   SELECT tran_dt,levy_cd
     INTO l_cfs_date,l_ley_cd
     FROM chlp_th_actual_levy_st
    WHERE tran_no = :NEW.tran_no;

   SELECT gn_invoice_no_gen_func (TO_DATE (NVL (l_cfs_date, SYSDATE),'dd/mm/rrrr'),'TRN')
     INTO l_transaction_no
     FROM DUAL;

select count(*) into l_cnt from CHLP_TD_ADV_LEVY_CHG where TRAN_No = l_ley_cd and GL_CODE = :new.GL_CODE;


if l_cnt > 0 then
   INSERT INTO gn_th_invoice
             (
	   		  transaction_no, transaction_dt, vcn, vessel_no, vessel_name,
              ref_assessment_no, ref_assessment_date, ref_cfs_no,
              ref_cfs_amend_no, ref_assess_amt, ref_assess_st,
              ref_assess_edu_cess, ref_assess_h_edu_cess, ref_assess_tds,ref_assess_tot_amt,
              payment_mode, agent_category, agent_customer_id,
              agent_customer_name, bill_to_party_id, bill_to_party_desc,
              bank_name, bank_branch_name, bank_ac_no, gl_code,
              ports_bank_ac_no, type_of_transaction, created_by, created_on,
              ports_bank_name, ports_bank_branch_name,ref_endorsement_no, ref_endorsement_date,
              ref_actual_amt, ref_actual_st, ref_actual_edu_cess, ref_actual_h_edu_cess, ref_actual_tds,
              ref_actual_tot_amt,ref_refund_amt, ref_refund_st, ref_refund_edu_cess, ref_refund_h_edu_cess
              , ref_refund_tds, ref_refund_tot_amt
		      )
      SELECT l_transaction_no, SYSDATE, a.calinv_vcn, a.vessel_no,a.vessel_name,
	  		 g.tran_no, g.tran_dt, g.tran_no,
			 0, f.amt,f.s_tax,
			 f.EDU_CESS,f.H_EDU_CESS, f.tds, ((f.amt + f.s_tax) - f.tds),
             c.payment_mode, e.agent_category, d.party_cd,
			 d.agent_nm,d.party_cd, d.agent_nm,
			 e.bank_name, e.branch_name,e.account_number,:new.gl_code,
			 e.port_account_number, 'E',:new.created_by, :new.created_on,
			 e.port_bank_name,e.port_branch_name,c.tran_no,l_cfs_date,
			 :new.amt,:new.s_tax,:new.EDU_CESS, :new.H_EDU_CESS, :new.tds,
			 ((:new.amt + :new.s_tax + :new.EDU_CESS + :new.H_EDU_CESS) /*- :new.tds*/),f.amt-:new.amt,
            f.s_tax - :new.s_tax, f.EDU_CESS - :new.EDU_CESS, f.H_EDU_CESS - :new.H_EDU_CESS,
             f.tds - :new.tds, ((f.amt + f.s_tax + f.EDU_CESS + f.H_EDU_CESS) /*- f.tds*/)-((:new.amt + :new.s_tax + :new.EDU_CESS + :new.H_EDU_CESS) /*- :new.tds*/)
        FROM CHLP_ACTUAL_LEVY_E_VW a,
             CHLP_TH_ACTUAL_LEVY_ST c,
             CHLP_TD_ADV_LEVY_CHG f,
             CHLP_TH_ADV_LEVY_CHG g,
             po_mh_agent d,
             po_md_agent_bank e
       WHERE a.tran_no = c.levy_cd
       and c.levy_cd = f.tran_no
       and c.levy_cd = g.tran_no
         AND a.stevedore_agent = d.party_cd
         AND a.stevedore_agent = e.party_cd
         --AND e.agent_category = 'SV'
         AND c.tran_no = :NEW.tran_no
         and f.gl_code = :new.gl_code;
 else
  INSERT INTO gn_th_invoice
           (transaction_no, transaction_dt, vcn, vessel_no, vessel_name,
            ref_assess_amt, ref_assess_st,
            ref_assess_edu_cess, ref_assess_h_edu_cess, ref_assess_tds,ref_assess_tot_amt,
            payment_mode, agent_category, agent_customer_id,
            agent_customer_name, bill_to_party_id, bill_to_party_desc,
            bank_name, bank_branch_name, bank_ac_no, gl_code,
            ports_bank_ac_no, type_of_transaction, created_by, created_on,
            ports_bank_name, ports_bank_branch_name,ref_endorsement_no, ref_endorsement_date,
            ref_actual_amt, ref_actual_st, ref_actual_edu_cess, ref_actual_h_edu_cess, ref_actual_tds,
            ref_actual_tot_amt,ref_refund_amt, ref_refund_st, ref_refund_edu_cess, ref_refund_h_edu_cess
            , ref_refund_tds, ref_refund_tot_amt,ref_cfs_no)
      SELECT l_transaction_no, SYSDATE, a.calinv_vcn, a.vessel_no,
             a.vessel_name, 0,
            0, 0, 0, 0, 0,
             c.payment_mode, e.agent_category, d.party_cd, d.agent_nm,
             d.party_cd, d.agent_nm, e.bank_name, e.branch_name,
             e.account_number,:new.gl_code, e.port_account_number, 'E',
             :new.created_by, :new.created_on, e.port_bank_name,
             e.port_branch_name,c.tran_no,l_cfs_date, :new.amt,
            :new.s_tax,:new.EDU_CESS, :new.H_EDU_CESS, :new.tds, ((:new.amt + :new.s_tax + :new.EDU_CESS + :new.H_EDU_CESS) /*- :new.tds*/),:new.amt,
            :new.s_tax, :new.EDU_CESS, :new.H_EDU_CESS, :new.tds, ((:new.amt + :new.s_tax + :new.EDU_CESS + :new.H_EDU_CESS) /*- :new.tds*/),c.tran_no
        FROM CHLP_ACTUAL_LEVY_E_VW a,
             CHLP_TH_ACTUAL_LEVY_ST c,
             po_mh_agent d,
             po_md_agent_bank e
       WHERE a.tran_no = c.levy_cd
         AND a.stevedore_agent = d.party_cd
         AND a.stevedore_agent = e.party_cd
         --AND e.agent_category = 'SV'
         AND c.tran_no = :NEW.tran_no;
end if;

   COMMIT;
END chlp_td_actual_levy_aft_tgr;
/

ALTER TRIGGER EPISVOC.CHLP_TD_ACTUAL_LEVY_AFT_TGR DISABLE
/




