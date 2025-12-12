CREATE OR REPLACE PROCEDURE "RPT_PO440_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           f_from_date IN VARCHAR2,
           f_to_date IN VARCHAR2
                           )
IS
BEGIN
 OPEN P_RECORDSET FOR
  select Consignee,Cargo,sum(Tonnage_Current_Year)
    Tonnage_Current_Year,sum(Tonnage_Previous_Year) Tonnage_Previous_Year
    from( select (select CONSIGN_NAME from PO_M_CONSIGNEE_EXPORT
    where CONSIGNEE_CODE=CONSIGNEE_EXPORTER_CODE) Consignee,
    (select CARGO_CD_DESC from vs_m_cargomst where CARGO_CD=CARGO_CODE)
    Cargo, APPLICATION_TYPE IE_flag,QUANTITY_IN_TONS Tonnage_Current_Year,
    nvl((select sum(QUANTITY_IN_TONS) from
    PO_T_WHARFAGE_CHARGE_CR y
    where to_date(REF_ASSESSMENT_DATE,'dd-mm-rrrr')
    between add_months(to_date(f_from_date,'dd-mm-rrrr'),-12) and
    add_months(to_date(f_to_date,'dd-mm-rrrr'),-12) and
    CONSIGNEE_EXPORTER_CODE=x.CONSIGNEE_EXPORTER_CODE and
    CARGO_CODE=x.CARGO_CODE ),0) Tonnage_Previous_Year
    from PO_T_WHARFAGE_CHARGE_CR x
    where to_date(REF_ASSESSMENT_DATE,'dd-mm-rrrr') between
    to_date(f_from_date,'dd-mm-rrrr') and to_date(f_to_date,'dd-mm-rrrr'))
    where Consignee is not null
    group by Consignee,Cargo
    order by Consignee,Cargo;   
 
END; 
/

