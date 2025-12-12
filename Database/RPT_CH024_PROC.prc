CREATE OR REPLACE PROCEDURE "RPT_CH024_PROC" (
P_RECORDSET  OUT     SYS_REFCURSOR,
p_date               varchar2 default null,
p_shift              varchar2 default null,
p_indent_no     varchar2 default null)
is

begin
OPEN P_RECORDSET FOR
    select max(srlno) srlno,MAX(TC) TC,MAX(WM) WM,MAX(SM) SM,MAX(OBS) OBS
    from
    (
    select 1 srlno,'' TC,'' WM,'' SM,'' OBS,'' DESIGNATION_SHORT_NAME
    from dual
    union
    SELECT 1 srlno,E.ROLL_NO TC,'' WM,'' SM,'' OBS,
    --Decode(F.DESIGNATION_NAME,'Tally Clerk','1.TC','Winch Man','2.WM','Signal Man','3.SM') DESIGNATION_SHORT_NAME
    SHORT_DESG DESIGNATION_SHORT_NAME
     FROM
    CHLP_TD_BRTHWSE_GNG_ALTMNT_ROL C,
    CHLP_TH_BRTH_WISE_GNG_ALTMNT D,
    CHLP_M_EMPLOYEE E,
    CHLP_M_DESIGNATION F
    WHERE
    C.BERTH_GANG_ALLOT_ID = D.BERTH_GANG_ALLOT_ID
    AND C.EMPLOYEE_ROLL = E.EMPLOYEE_ROLL
    AND C.DESIG_ID_IN_OPERATION = F.DESIGNATION_ID
    AND to_date(D.DATE_OF_ALLOTMENT,'DD/MM/RRRR') = to_date(p_date,'DD/MM/RRRR')/************ PARAMETER GIVEN BY USER******************/
    AND D.SHIFT_ID = p_shift                               /************ PARAMETER GIVEN BY USER******************/
    AND D.INDENT_CODE = p_indent_no                 /************ PARAMETER  COME FROM HEADER QUERY ******************/
    AND C.WORK_LEVEL = 'V'
    AND C.IS_RELIEVER = 'Y'
    and SHORT_DESG='TC'
    union
    SELECT 1 srlno,'' TC,E.ROLL_NO  WM,'' SM,'' OBS,
    --Decode(F.DESIGNATION_NAME,'Tally Clerk','1.TC','Winch Man','2.WM','Signal Man','3.SM') DESIGNATION_SHORT_NAME
     SHORT_DESG DESIGNATION_SHORT_NAME
     FROM
    CHLP_TD_BRTHWSE_GNG_ALTMNT_ROL C,
    CHLP_TH_BRTH_WISE_GNG_ALTMNT D,
    CHLP_M_EMPLOYEE E,
    CHLP_M_DESIGNATION F
    WHERE
    C.BERTH_GANG_ALLOT_ID = D.BERTH_GANG_ALLOT_ID
    AND C.EMPLOYEE_ROLL = E.EMPLOYEE_ROLL
    AND C.DESIG_ID_IN_OPERATION = F.DESIGNATION_ID
    AND to_date(D.DATE_OF_ALLOTMENT,'DD/MM/RRRR') = to_date(p_date,'DD/MM/RRRR')/************ PARAMETER GIVEN BY USER******************/
    AND D.SHIFT_ID = p_shift                               /************ PARAMETER GIVEN BY USER******************/
    AND D.INDENT_CODE = p_indent_no                 /************ PARAMETER  COME FROM HEADER QUERY ******************/
    AND C.WORK_LEVEL = 'V'
    AND C.IS_RELIEVER = 'Y'
    and SHORT_DESG='WM'
    union
    SELECT 1 srlno,'' TC,'' WM,E.ROLL_NO  SM,'' OBS,
    --Decode(F.DESIGNATION_NAME,'Tally Clerk','1.TC','Winch Man','2.WM','Signal Man','3.SM') DESIGNATION_SHORT_NAME
     SHORT_DESG DESIGNATION_SHORT_NAME
     FROM
    CHLP_TD_BRTHWSE_GNG_ALTMNT_ROL C,
    CHLP_TH_BRTH_WISE_GNG_ALTMNT D,
    CHLP_M_EMPLOYEE E,
    CHLP_M_DESIGNATION F
    WHERE
    C.BERTH_GANG_ALLOT_ID = D.BERTH_GANG_ALLOT_ID
    AND C.EMPLOYEE_ROLL = E.EMPLOYEE_ROLL
    AND C.DESIG_ID_IN_OPERATION = F.DESIGNATION_ID
    AND to_date(D.DATE_OF_ALLOTMENT,'DD/MM/RRRR') = to_date(p_date,'DD/MM/RRRR')/************ PARAMETER GIVEN BY USER******************/
    AND D.SHIFT_ID = p_shift                               /************ PARAMETER GIVEN BY USER******************/
    AND D.INDENT_CODE = p_indent_no                 /************ PARAMETER  COME FROM HEADER QUERY ******************/
    AND C.WORK_LEVEL = 'V'
    AND C.IS_RELIEVER = 'Y'
    and SHORT_DESG='SM'
    union
    SELECT 1 srlno,'' TC,'' WM,'' SM,E.ROLL_NO  OBS,
    --Decode(F.DESIGNATION_NAME,'Tally Clerk','TC','Winch Man','WM','Signal Man','SM') DESIGNATION_SHORT_NAME 
    SHORT_DESG DESIGNATION_SHORT_NAME  FROM
    CHLP_TD_BRTHWSE_GNG_ALTMNT_ROL C,
    CHLP_TH_BRTH_WISE_GNG_ALTMNT D,
    CHLP_M_EMPLOYEE E,
    CHLP_M_DESIGNATION F
    WHERE
    C.BERTH_GANG_ALLOT_ID = D.BERTH_GANG_ALLOT_ID
    AND C.EMPLOYEE_ROLL = E.EMPLOYEE_ROLL
    AND C.DESIG_ID_IN_OPERATION = F.DESIGNATION_ID
    AND to_date(D.DATE_OF_ALLOTMENT,'DD/MM/RRRR') = to_date(p_date,'DD/MM/RRRR')/************ PARAMETER GIVEN BY USER******************/
    AND D.SHIFT_ID = p_shift                               /************ PARAMETER GIVEN BY USER******************/
    AND D.VCN =  (SELECT DISTINCT A.VCN FROM CHLP_TH_BRTH_WISE_GNG_ALTMNT A WHERE A.INDENT_CODE = p_indent_no)               /************ PARAMETER  COME FROM HEADER QUERY ******************/
    AND C.WORK_LEVEL = 'V'
    AND C.IS_RELIEVER IS NULL
    AND C.DESIG_ID_IN_OPERATION = '00005000'
    );
end; 
/

