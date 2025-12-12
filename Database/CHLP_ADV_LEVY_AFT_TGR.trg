CREATE OR REPLACE TRIGGER EPISVOC."CHLP_ADV_LEVY_AFT_TGR" 
   AFTER INSERT
   ON EPISVOC.CHLP_TD_ADV_LEVY_CHG    FOR EACH ROW
DECLARE
   l_transaction_no   gn_th_invoice.transaction_no%TYPE;
   l_cfs_date         chlp_th_adv_levy_chg.tran_dt%TYPE;
   l_agent_category   chlp_th_adv_levy_chg.agent_category%TYPE;
   --PRAGMA AUTONOMOUS_TRANSACTION;
BEGIN
   SELECT tran_dt,agent_category
     INTO l_cfs_date,l_agent_category
     FROM chlp_th_adv_levy_chg_st
    WHERE tran_no = :NEW.tran_no;

   SELECT gn_invoice_no_gen_func (TO_DATE (NVL (l_cfs_date, SYSDATE),'dd/mm/rrrr'),'TRN')
     INTO l_transaction_no
     FROM DUAL;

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
             ports_bank_name, ports_bank_branch_name,zone_id
             )
      SELECT l_transaction_no, SYSDATE, a.calinv_vcn, a.vessel_no,
             a.vessel_name, a.tran_no, a.tran_dt, c.cfs_no, 0, :NEW.amt,
             :NEW.s_tax, :new.EDU_CESS, :new.H_EDU_CESS, :NEW.tds, ((:NEW.amt + :NEW.s_tax + :new.H_EDU_CESS + :new.EDU_CESS) /*- :NEW.tds*/),
             c.payment_mode, e.agent_category, d.party_cd, d.agent_nm,
             d.party_cd, d.agent_nm, e.bank_name, e.branch_name,
             e.account_number, :NEW.gl_code, e.port_account_number, 'A',
             :NEW.created_by, :NEW.created_on, e.port_bank_name,
             e.port_branch_name,NULL zone_id
        FROM chlp_vcn_for_indent_vw_st a,
             chlp_th_adv_levy_chg_st c,
             po_mh_agent d,
             po_md_agent_bank e
       WHERE a.tran_no = c.tran_no
         AND a.stevedore_agent = d.party_cd
         AND a.stevedore_agent = e.party_cd
         AND e.agent_category = l_agent_category
         AND c.tran_no = :NEW.tran_no;

END chlp_adv_levy_aft_tgr;
/




