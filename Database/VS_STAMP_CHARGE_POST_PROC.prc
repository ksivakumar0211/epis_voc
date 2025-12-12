CREATE OR REPLACE procedure EPISVOC.VS_STAMP_CHARGE_POST_PROC (
p_endorse_no                VS_TH_BILL_ENDR.BILL_ENDR_NO%TYPE,
p_refund_no                 GN_TH_INVOICE.REF_REFUND_NO%TYPE,
p_refund_date               GN_TH_INVOICE.REF_REFUND_DATE%TYPE,                 
p_created_by                VS_TH_BILL_ENDR.CREATED_BY%TYPE,
p_created_on                VS_TH_BILL_ENDR.CREATED_ON%TYPE,
p_bill_no                   GN_TH_INVOICE.BILL_NO%TYPE
) IS
l_transaction_no            GN_TH_INVOICE.TRANSACTION_NO%TYPE;
l_agent_customer_name       PO_MH_AGENT.AGENT_NM%TYPE;
l_sap_party_code            PO_MH_AGENT.SAP_PARTY_CODE%TYPE;
l_vessel_no                 VS_VSINFO_VW.VESSEL_NO%TYPE;
l_vessel_name               VS_VSINFO_VW.VESSEL_NAME%TYPE;
l_agent_account_type        PO_MD_AGENT_BANK.ACCOUNT_TYPE%TYPE;
l_agent_account_number      PO_MD_AGENT_BANK.ACCOUNT_NUMBER%TYPE;
l_agent_bank_name           PO_MD_AGENT_BANK.BANK_NAME%TYPE;
l_agent_branch_name         PO_MD_AGENT_BANK.BRANCH_NAME%TYPE;
l_agent_micr_code           PO_MD_AGENT_BANK.MICR_CODE%TYPE;
l_port_account_type         PO_MD_AGENT_BANK.PORT_ACCOUNT_TYPE%TYPE;
l_port_account_number       PO_MD_AGENT_BANK.PORT_ACCOUNT_NUMBER%TYPE;
l_port_bank_name            PO_MD_AGENT_BANK.PORT_BANK_NAME%TYPE;
l_port_branch_name          PO_MD_AGENT_BANK.PORT_BRANCH_NAME%TYPE;
l_port_micr_code            PO_MD_AGENT_BANK.PORT_MICR_CODE%TYPE;
l_h_vcn                     VS_TH_BILL_ENDR.CALINV_VCN%TYPE;
l_agent_cd                  VS_TH_BILL_ENDR.PARTY_CD%TYPE;
l_zone_id                   VS_TH_BILL_ENDR.ZONE_ID%TYPE;
l_endorse_date              VS_TH_BILL_ENDR.BILL_ENDR_DT%TYPE;
l_end_service_type          VARCHAR2 (3);
l_ass_service_cd            VS_TD_BILL_ASST.SERVICE_CD%TYPE;
l_stamp_charge_value        GN_M_ADJUST_PARAMS.PVAL%TYPE;
l_stamp_charge_gl_code      GN_M_ADJUST_PARAMS.PVAL%TYPE;
l_agent_category            GN_TH_INVOICE.AGENT_CATEGORY%TYPE;

--l_adjust_cfs_refund_amt     number(14,2);
--l_adj_count                 number;
l_adj_count_refund          number;
l_adj_count_normal_refund   number;
l_refund_sum                number(14,2);
l_bill_no                   GN_TH_INVOICE.BILL_NO%TYPE;                   
l_refund_sum_without_tds    number (14,2);

BEGIN

SELECT SUBSTR(p_endorse_no,-3) INTO l_end_service_type FROM DUAL;
 
 if l_end_service_type in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE','MSE') then
 
     select distinct AGENT_CATEGORY into l_agent_category from gn_th_invoice where ref_endorsement_no = p_endorse_no;

    
   if l_end_service_type in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') then
     SELECT BILL_ENDR_DT,PARTY_CD,VESSEL_NO,CALINV_VCN,ZONE_ID
     INTO l_endorse_date,l_agent_cd,l_vessel_no,l_h_vcn,l_zone_id
     FROM VS_TH_BILL_ENDR
     WHERE BILL_ENDR_NO = p_endorse_no;
   elsif l_end_service_type in ('MSE') then
     SELECT ENDORSE_DATE,AGENT_CD,VESSEL_NO,ZONE_ID
     INTO l_endorse_date,l_agent_cd,l_vessel_no,l_zone_id
     FROM VS_TH_MISC_END
     WHERE ENDR_NO = p_endorse_no and MARINE_TRAFIC_FLAG ='M';  
     
          BEGIN
             SELECT DISTINCT CALINV_VCN 
             INTO l_h_vcn
             FROM VS_VSINFO_ENDR_VW
             WHERE VESSEL_NO = l_vessel_no;
         EXCEPTION
         WHEN NO_DATA_FOUND THEN
         l_h_vcn := NULL;
     END;
   end if;
 
     BEGIN
         SELECT AGENT_NM,SAP_PARTY_CODE 
         INTO l_agent_customer_name,l_sap_party_code
         FROM PO_MH_AGENT
         WHERE PARTY_CD = l_agent_cd
         AND DEL_FLAG = 'N';
         EXCEPTION
         WHEN NO_DATA_FOUND THEN
         l_agent_customer_name := NULL;
         l_sap_party_code := NULL;
     END;
 
 
     BEGIN
         SELECT DISTINCT VESSEL_NO,VESSEL_NAME
         INTO l_vessel_no,l_vessel_name
         FROM VS_VSINFO_ENDR_VW
         WHERE CALINV_VCN = l_h_vcn;
         EXCEPTION
         WHEN NO_DATA_FOUND THEN
         l_vessel_no := NULL;
         l_vessel_name := NULL;
     END;

     BEGIN
         SELECT ACCOUNT_TYPE,ACCOUNT_NUMBER, BANK_NAME, BRANCH_NAME, MICR_CODE,
         PORT_ACCOUNT_TYPE,PORT_ACCOUNT_NUMBER,PORT_BANK_NAME, PORT_BRANCH_NAME,PORT_MICR_CODE
         INTO l_agent_account_type,l_agent_account_number, l_agent_bank_name,l_agent_branch_name, l_agent_micr_code,
         l_port_account_type,l_port_account_number, l_port_bank_name,l_port_branch_name, l_port_micr_code
         FROM PO_MD_AGENT_BANK
         WHERE PARTY_CD = l_agent_cd
         AND AGENT_CATEGORY = l_agent_category
         AND NVL(DEL_FLAG,'N') = 'N';
         EXCEPTION
         WHEN NO_DATA_FOUND THEN
         l_agent_account_number := NULL;
         l_agent_bank_name := NULL;
         l_agent_branch_name := NULL;
         l_agent_micr_code := NULL;
         l_port_account_number := NULL;
         l_port_bank_name := NULL;
         l_port_branch_name := NULL;
         l_port_micr_code := NULL;
     END;
 
     IF l_end_service_type = 'PLE' THEN

         BEGIN
             SELECT distinct SERVICE_CD into l_ass_service_cd
             FROM VS_TH_BILL_ASST a,VS_TD_BILL_ASST b
             WHERE SUBSTR(b.SERV_REQ_ID, -3) = ( SELECT DECODE(l_end_service_type,'PDE','PDS','PLE','PLT','BHE','BHC','ANE','ANC','LGE','LGT','POE','PLO','TGE','TUG','WTE','WTS','MSE','MSC') FROM dual)
             AND A.BILL_ASST_NO = B.BILL_ASST_NO
             AND A.VESSEL_NO = l_vessel_no
             AND A.PARTY_CD = l_agent_cd
             and rownum = 1;
         EXCEPTION
         WHEN NO_DATA_FOUND THEN
             SELECT distinct SERVICE_CD into l_ass_service_cd
             FROM VS_TH_BILL_ENDR a,VS_TD_BILL_ENDR b
             WHERE SUBSTR(a.BILL_ENDR_NO,-3) = l_end_service_type
             AND A.BILL_ENDR_NO = B.BILL_ENDR_NO
             AND A.VESSEL_NO = l_vessel_no
             AND A.PARTY_CD = l_agent_cd
             and rownum = 1;
         END;
     ELSE
         BEGIN
             SELECT distinct SERVICE_CD into l_ass_service_cd
             FROM VS_TH_BILL_ENDR a,VS_TD_BILL_ENDR b
             WHERE SUBSTR(a.BILL_ENDR_NO,-3) = l_end_service_type
             AND A.BILL_ENDR_NO = B.BILL_ENDR_NO
             AND A.VESSEL_NO = l_vessel_no
             AND A.PARTY_CD = l_agent_cd
             and rownum = 1;
         EXCEPTION
         WHEN NO_DATA_FOUND THEN
            l_ass_service_cd := NULL;
         END;
     END IF;

     SELECT Gn_Invoice_No_Gen_Func(TO_DATE(NVL(l_endorse_date,SYSDATE),'dd/mm/rrrr'),'TRN')
     INTO l_transaction_no
     FROM dual;
 
 
        BEGIN
            SELECT pval INTO l_stamp_charge_value
            FROM GN_M_ADJUST_PARAMS
            WHERE pkey = 'gn.refundStampCharge.Value'
            AND TRUNC(TO_DATE(NVL(l_endorse_date,SYSDATE),'dd/mm/rrrr')) 
            BETWEEN EFFECTIVE_FROM AND NVL(EFFECTIVE_TO,TO_DATE('31/12/2025','DD/MM/RRRR'));
        EXCEPTION
        WHEN NO_DATA_FOUND THEN
           l_stamp_charge_value := 0;
        END;
     
        BEGIN
     
            SELECT pval INTO l_stamp_charge_gl_code
            FROM GN_M_ADJUST_PARAMS
            WHERE pkey = 'gn.refundStampCharge.Glcode'
            AND TRUNC(TO_DATE(NVL(l_endorse_date,SYSDATE),'dd/mm/rrrr')) 
            BETWEEN EFFECTIVE_FROM AND NVL(EFFECTIVE_TO,TO_DATE('31/12/2025','DD/MM/RRRR'));

        EXCEPTION
        WHEN NO_DATA_FOUND THEN
           l_stamp_charge_gl_code := null;
        END;
        
       select count(*) into l_adj_count_refund
       from VS_T_ADJUSTMENT_CFS_END
       where END_NO = p_endorse_no
       and DBN_CRN_FLAG = 'C';
   
       select count(*) into l_adj_count_normal_refund
       from VS_T_ADJUSTMENT_CFS_END
       where END_NO = p_endorse_no;
    
     if l_adj_count_refund > 0 then
         begin
             select NVL(ADJUST_CFS_REFUND_AMT,0) - NVL(ADJ_CFS_REFUND_TDS_AMT,0),NVL(ADJUST_CFS_REFUND_AMT,0)  
             into l_refund_sum_without_tds,l_refund_sum
             from VS_T_ADJUSTMENT_CFS_END
             where END_NO = p_endorse_no
             and DBN_CRN_FLAG = 'C';
         exception
            when no_data_found then 
              l_refund_sum_without_tds  := 0;
              l_refund_sum              := 0;
         end;

      elsif l_adj_count_normal_refund = 0 then
         begin 
             select sum(nvl(REF_REFUND_TOT_AMT,0)) - sum(nvl(REF_REFUND_TDS,0)) ,sum(nvl(REF_REFUND_TOT_AMT,0)) 
             into l_refund_sum_without_tds,l_refund_sum
             from gn_th_invoice 
             where ref_endorsement_no = p_endorse_no;
          exception
            when no_data_found then 
              l_refund_sum_without_tds  := 0;
              l_refund_sum              := 0;
         end;    

      end if;
     
     if l_refund_sum >= 5001 then  

         INSERT INTO GN_TH_INVOICE
         (
         /*Line 1*/ TRANSACTION_NO, TRANSACTION_DT, VCN, VESSEL_NO, VESSEL_NAME, BILL_NO,REF_ASSESSMENT_NO, REF_ASSESSMENT_DATE,
         /*Line 2*/ REF_CFS_NO, REF_CFS_AMEND_NO, REF_ENDORSEMENT_NO,REF_ENDORSEMENT_DATE, REF_REFUND_NO, REF_REFUND_DATE,
         /*Line 3*/ REF_ASSESS_AMT, REF_ASSESS_ST, REF_ASSESS_EDU_CESS,REF_ASSESS_H_EDU_CESS, REF_ASSESS_TDS, REF_ASSESS_TOT_AMT,
         /*Line 4*/ REF_ASSESS_DD_CASH_CHQ_FLG, REF_ASSESS_INST_NO, REF_ASSESS_INST_DATE,
         /*Line 5*/ REF_ACTUAL_AMT, REF_ACTUAL_ST, REF_ACTUAL_EDU_CESS,REF_ACTUAL_H_EDU_CESS, REF_ACTUAL_TDS, REF_ACTUAL_TOT_AMT,
         /*Line 6*/ REF_ACTUAL_DD_CASH_CHQ_FLG, REF_ACTUAL_INST_NO, REF_ACTUAL_INST_DATE,
         /*Line 7*/ REF_REFUND_AMT, REF_REFUND_ST, REF_REFUND_EDU_CESS,REF_REFUND_H_EDU_CESS, REF_REFUND_TDS, REF_REFUND_TOT_AMT,
         /*Line 8*/ REF_REFUND_DD_CASH_CHQ_FLG, REF_REFUND_INST_NO, REF_REFUND_INST_DATE,
         /*Line 9*/ REFERENCE_NO, REFERENCE_DT, REFERENCE_AMT, REFERENCE_ST,REFERENCE_EDU_CESS, REFERENCE_H_EDU_CESS, REFERENCE_TDS, REFERENCE_TOT_AMT,
         /*Line 10*/ REFERENCE_DD_CASH_CHQ_FLG, REFERENCE_INST_NO, REFERENCE_INST_DATE,
         /*Line 11*/ PAYMENT_MODE, AGENT_CATEGORY, AGENT_CUSTOMER_ID, AGENT_CUSTOMER_NAME,BILL_TO_PARTY_ID, BILL_TO_PARTY_DESC,
         /*Line 12*/ SERVICE_CODE, SUB_SERVICE_CODE, BANK_NAME, BANK_BRANCH_NAME,BANK_CODE_IFSC, BANK_AC_NO, GL_CODE,
         /*Line 13*/ PORTS_BANK_AC_NO, CURRENCY_EXCHANGE_RATE, EXCHANGE_DT,TYPE_OF_TRANSACTION, MSG_GENERATED_ON,
         /*Line 14*/ MSG_FILE_NAME, PAYMENT_REALISED_FLAG, PAYMENT_REALISED_ON,PAYMENT_ACK_RECEIVED_ON, TRANSACTION_SEND_TO_SAP,
         /*Line 15*/ TRANSACTION_SEND_ON, ZONE_ID, CREATED_BY, CREATED_ON,
         /*Line 16*/ BANK_ACCOUNT_TYPE, PORTS_BANK_NAME, PORTS_BANK_BRANCH_NAME,PORTS_BANK_CODE_IFSC, PORTS_BANK_ACCOUNT_TYPE
         )
         VALUES
         (
         /*Line 1*/ l_transaction_no,SYSDATE,l_h_vcn,l_vessel_no,l_vessel_name,p_bill_no,NULL,NULL,
         /*Line 2*/ NULL,NULL,p_endorse_no,l_endorse_date,p_refund_no,p_refund_date,
         /*Line 3*/ l_stamp_charge_value,0,0,0,0,l_stamp_charge_value,
         /*Line 4*/ NULL,NULL,NULL,
         /*Line 5*/ NULL,NULL,NULL,NULL,NULL,NULL,
         /*Line 6*/ NULL,NULL,NULL,
         /*Line 7*/ NULL, NULL,NULL,NULL,NULL,NULL,
         /*Line 8*/ NULL,NULL,NULL,
         /*Line 9*/ NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,
         /*Line 10*/ NULL,NULL,NULL,
         /*Line 11*/ 'E',l_agent_category,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,NVL(l_sap_party_code,l_agent_cd),l_agent_customer_name,
         /*Line 12*/ l_ass_service_cd,NULL,l_agent_bank_name,l_agent_branch_name,l_agent_micr_code,l_agent_account_number,l_stamp_charge_gl_code,
         /*Line 13*/ l_port_account_number,NULL,NULL,'E',NULL,
         /*Line 14*/ NULL,NULL,NULL,NULL,NULL,
         /*Line 15*/ NULL,l_zone_id,p_created_by, p_created_on,
         /*Line 16*/ l_agent_account_type, l_port_bank_name, l_port_branch_name,l_port_micr_code, l_port_account_type
         );
    end if;
 
       
     if l_adj_count_refund > 0 then
        if l_refund_sum >= 5001 then  
             update gn_th_invoice set CURRENCY_EXCHANGE_RATE = l_refund_sum_without_tds - l_stamp_charge_value 
             where ref_endorsement_no = p_endorse_no;
        else
             update gn_th_invoice set CURRENCY_EXCHANGE_RATE = l_refund_sum_without_tds
             where ref_endorsement_no = p_endorse_no;        
        
        end if;
      elsif l_adj_count_normal_refund = 0 then
         if l_refund_sum >= 5001 then      
             update gn_th_invoice set CURRENCY_EXCHANGE_RATE = l_refund_sum_without_tds - l_stamp_charge_value 
             where ref_endorsement_no = p_endorse_no;
         else
             update gn_th_invoice set CURRENCY_EXCHANGE_RATE = l_refund_sum_without_tds 
             where ref_endorsement_no = p_endorse_no;         
         end if;
      end if;
    
    /*begin
        select distinct bill_no into l_bill_no from gn_th_invoice where ref_endorsement_no = p_endorse_no;
    exception
    when no_data_found then
      l_bill_no := null;
    end;
     if l_bill_no is not null then
        update gn_th_invoice set bill_no = l_bill_no where ref_endorsement_no = p_endorse_no;
     else
       null;
     end if;*/
     
     commit;
  end if;
 
 END VS_STAMP_CHARGE_POST_PROC; 
/

