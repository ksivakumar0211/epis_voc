CREATE OR REPLACE PROCEDURE "RPT_PO206_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date varchar2,
p_to_date varchar2)
IS
BEGIN
     OPEN P_RECORDSET FOR
        select
         to_date(a.LOGSHEET_DATE,'dd/mm/rrrr') logDate,
         a.LOCATION Berth,
         a.vcn,Vessel_No,Vessel_Name, c.CARGO_DESC Cargo,decode(c.IMP_EXP_TRANS_FLG,'I','Import','E','Export')
         ImpExp, c.QTY_MT Quantity,
         c.GANG_NO Gang,
         c.HOOK_NUM Hook,
         c.HATCH_NUM Hatch,
         OPERATOR_ID Operator,
         SV_AGENT Stevedore,
         SHIFT_CRANE_DERRIK ModeofOperation,
         decode(SLING_GRAB,'S','Sling','G','Grab','B','Bulk','O','Other','Other') SlingGrab,
         EQUIPMENT_NO EquipmentNo
         from PO_TH_LOGSHEET_TR a,
         PO_TD_LOGSHEET_CAR_TR c,
        vs_vsinfo_vw v
         where a.LOG_SHEET_NO=c.LOG_SHEET_NO
         and a.VCN=v.CALINV_VCN
        and to_date(a.LOGSHEET_DATE,'dd/mm/rrrr') between
         to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');
END; 
/

