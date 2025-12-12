CREATE OR REPLACE FORCE VIEW EPISVOC.PO_TH_IA_EA_CONT_VW
(IA_EA_NO, APPLICATION_TYPE, AGENT_NAME, PARTY_CD, VCN, 
 CONTAINER_SRL_NO, CTR_LOAD_CD, CTR_LOAD, CONTAINER_NO, CTR_ISO_CD, 
 CTR_ISO, NUMBER_OF_CONTAINER)
AS 
SELECT   a.IA_EA_NO,
            DECODE (a.PURPOSE,
                    'I',
                    'Import',
                    'E',
                    'Export',
                    'T',
                    'Transhipment')
               Application_type,
            (SELECT   AGENT_NM
               FROM   PO_MH_AGENT
              WHERE   PARTY_CD = a.PARTY_CD)
               AGENT_NAME,
            a.PARTY_CD,
            vcn,
            CONTAINER_SRL_NO,
            CTR_LOAD_CD,
            (SELECT   CTR_LOAD_DESC
               FROM   CT_M_CONTAINER_LOAD
              WHERE   CTR_LOAD_CD = i.CTR_LOAD_CD)
               CTR_LOAD,
            CONTAINER_NO,
            CTR_ISO_CD,
            (SELECT   CTR_DESC
               FROM   CT_M_CONTAINER_ISO
              WHERE   CTR_ISO_CD = i.CTR_ISO_CD)
               CTR_ISO,QTY_TONS Number_of_container
     FROM   PO_TH_IA_EA A, PO_TD_IA_EA_CONT i
    WHERE   a.IA_EA_NO = i.IA_EA_NO order by IA_EA_NO desc,CONTAINER_SRL_NO
/



