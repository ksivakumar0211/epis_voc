CREATE OR REPLACE FORCE VIEW EPISVOC.PO_IAEA_TO_BILL_VW
(IA_EA_NO, PURPOSE, APPLICATION_DATE, VESSEL_NO, VESSEL_NAME, 
 SAIL_OUT_DATE, CH_AGENT, CONSIGNEE, FOB_CIF, CARGO, 
 QUANTITY_WEIGHT, CARGO_CATEGORY, NO_OF_PACKAGES, PORT, COUNTRY, 
 ACTUAL_QUANTITY, ACTUAL_QTY_MT, ACTUAL_FOB_CIF, REF_ASSESSMENT_NO, REF_CFS_NO, 
 REF_ASSESS_AMT, TOT_TDS_AMT_AS, REF_ASSESS_TOT_AMT, ENDORSEMENT_NO, ENDORSEMENT_DATE, 
 TOT_ENDORSE_AMOUNT, TOT_SERVICE_TAX_EN, TOT_TDS_AMT_EN, NET_ENDORSE_AMOUNT, TOT_REFUND_AMT, 
 BILL_NO, BILL_DT, REF_REFUND_NO, GL_CODE)
AS 
( SELECT   a.IA_EA_NO,
             DECODE (a.PURPOSE, 'I', 'Import', 'Export') AS purpose,
             TO_DATE (a.APPLICATION_DATE, 'dd-mm-yyyy') AS APPLICATION_DATE,
             a.VESSEL_NO,(select vessel_name from vs_vsinfo_vw where calinv_vcn=a.VESSEL_NO) as vessel_name,
             (SELECT   TO_DATE (SAILED_DATE, 'dd-mm-yyyy')
                FROM   VS_T_SAIL_OUT
               WHERE   VESSEL_NO = a.VESSEL_NO)
                AS sail_out_date,
             (SELECT   AGENT_NM
                FROM   po_mh_agent
               WHERE   party_cd = a.PARTY_CD)
                AS ch_agent,
             (SELECT   CONSIGN_NAME
                FROM   PO_M_CONSIGNEE_EXPORT
               WHERE   CONSIGNEE_CODE = a.CONSIGNEE)
                AS consignee,
             b.FOB_CIF,
             (SELECT   CARGO_CD_DESC
                FROM   vs_m_cargomst
               WHERE   cargo_cd = b.CARGO_CD)
                AS cargo,B.QUANTITY_WEIGHT,
             DECODE (b.CARGO_CATEGORY,
                     'D', 'Dry Bulk',
                     'B', 'Break Bulk',
                     'Liquid Bulk')
                AS CARGO_CATEGORY,
             b.NO_OF_PACKAGES,
             (SELECT   PORT_NM
                FROM   vs_m_port
               WHERE   port_cd = b.ORG_DES_PORT)
                AS port,
             (SELECT   COUNTRY_NAME
                FROM   vs_m_country
               WHERE   COUNTRY_cd = b.ORG_DES_COUNTRY)
                AS country,
             c.ACTUAL_QUANTITY,
             c.ACTUAL_QTY_MT,
             c.ACTUAL_FOB_CIF,
             e.REF_ASSESSMENT_NO,
             e.REF_CFS_NO,
             e.REF_ASSESS_AMT,
             (  e.REF_ASSESS_ST
              + e.REF_ASSESS_EDU_CESS
              + e.REF_ASSESS_H_EDU_CESS)
                AS TOT_TDS_AMT_AS,
             e.REF_ASSESS_TOT_AMT,
             d.ENDORSEMENT_NO,
             d.ENDORSEMENT_DATE,
             d.TOT_ENDORSE_AMOUNT,
             d.TOT_SERVICE_TAX_EN,
             d.TOT_TDS_AMT_EN,
             d.NET_ENDORSE_AMOUNT,
             d.TOT_REFUND_AMT,
             f.BILL_NO,G.BILL_DT,
             f.REF_REFUND_NO,
             f.GL_CODE
      FROM   PO_TH_IA_EA a,
             PO_TD_IA_EA_CONV_CARGO b,
             PO_T_IA_EA_CLOSURE_CR c,
             PO_TH_ENDORSEMENT d,
             PO_TH_ASSESSMENT e,
             gn_th_invoice f,
             gn_th_bill g
     WHERE       A.IA_EA_NO = B.IA_EA_NO(+)
             AND A.IA_EA_NO = C.IA_EA_NO
             AND A.IA_EA_NO = e.APPL_NO
             AND e.APPL_NO = d.IA_EA_NO(+)
             AND D.ENDORSEMENT_NO = F.REF_ENDORSEMENT_NO(+)
             and G.BILL_NO(+)=F.BILL_NO)
/



