CREATE OR REPLACE FORCE VIEW EPISVOC.PO_TH_IA_EA_TO_VW
(IA_EA_NO, APPLICATION_TYPE, AGENT_NAME, PARTY_CD, VCN, 
 ITEM_NO, CARGO_CD, CARGO_CD_DESC, QUANTITY_UOM, UOM_DESC, 
 QUANTITY_WEIGHT, POL_FLAG, NO_OF_PACKAGES, VESSEL_NO, QTY_TONS, 
 FILED_QUANTITY, BALANCE_QUANTITY, ENTERED_QUANTITY, VESSEL_NAME, TRANSIT_IN_CHIT_NO)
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
            i.ITEM_NO,
            CARGO_CD,
            (SELECT   CARGO_CD_DESC
               FROM   VS_M_CARGOMST
              WHERE   CARGO_CD = i.CARGO_CD)
               CARGO_CD_DESC,
            i.QUANTITY_UOM,
            (SELECT   UOM_DESC
               FROM   vs_m_uom
              WHERE   UOM_CD = i.QUANTITY_UOM)
               UOM_DESC,
            po_process_pkg.ROUNDPOINT5((case when nvl(i.QTY_TONS,0) = 0 then i.QUANTITY_WEIGHT else i.QTY_TONS end)) QUANTITY_WEIGHT,
            (SELECT   CASE
                         WHEN UPPER (TRIM (CARGO_TYPE_DESC)) LIKE 'POL%'
                         THEN
                            'Y'
                         ELSE
                            'N'
                      END
               FROM   VS_M_CARGOTYPE
              WHERE   CARGO_TYPE_CD = (SELECT   CARGO_TYPE_CD
                                         FROM   VS_M_CARGOMST
                                        WHERE   CARGO_CD = i.CARGO_CD))
               POL_FLAG,
               NO_OF_PACKAGES,VESSEL_NO,
               QTY_TONS,
               QTY_TONS filed_quantity,
              QTY_TONS-nvl((select sum(QTY)
                from PO_T_TRANSIT_MOVEMENT_CR B
                 where IN_OUT_FLAG='O'
                 AND b.IA_EA_NO=a.IA_EA_NO),0) balance_quantity,
              nvl((select sum(QTY)
                from PO_T_TRANSIT_MOVEMENT_CR B
                 where IN_OUT_FLAG='O'
                 AND b.IA_EA_NO=a.IA_EA_NO),0) entered_quantity ,
                 (select VESSEL_NAME from VS_VSINFO_ENDR_VW  where VESSEL_NO=a.VESSEL_NO) VESSEL_NAME,
               (select min(TRANSIT_MOVE_ID)
          from PO_T_TRANSIT_MOVEMENT_CR where IN_OUT_FLAG='I' and IA_EA_NO=i.IA_EA_NO ) TRANSIT_IN_CHIT_NO
     FROM   PO_TH_IA_EA A, PO_TD_IA_EA_CONV_CARGO i
    WHERE   a.IA_EA_NO = i.IA_EA_NO 
    and i.ITEM_NO=1
    --and a.zone_id =nvl((select ZONE_ID from GN_ACTIVE_SESSION where rownum=1),a.zone_id)
    and status_flag in('A','S')
and  (i.IA_EA_NO) in 
         (select IA_EA_NO 
          from PO_T_TRANSIT_MOVEMENT_CR where IN_OUT_FLAG='I')
   --       and TRANSIT_MOVE_ID not in (select CHIT_NO from PO_T_TRANSIT_MOVEMENT_CR where IN_OUT_FLAG='O'))
    order by VESSEL_NO,a.CREATED_ON,ITEM_NO
/



