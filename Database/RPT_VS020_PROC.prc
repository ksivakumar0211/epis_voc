CREATE OR REPLACE PROCEDURE           "RPT_VS020_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_VESSEL_NO          varchar2    default  null,
p_CLR_CERTF_NO       varchar2    default  null
)
is
begin

 OPEN P_RECORDSET FOR 
    select a.VESSEL_NO,a.CLR_CERTF_NO, to_char(a.CLEARANCE_DT,'dd/mm/rrrr')CLEARANCE_DT,to_char(a.CLEARANCE_DT,'hh:mm')CLEARANCE_TM, a.CAPTAIN_NAME, b.MT_MV, b.VESSEL_NAME , b.GRT_MT, b.NRT_MT, a.BOUND_TO, a.REMARKS, a.NO_OF_CREW
  from  VS_T_CLEARANCE_CERTF  a, VS_VSINFO_VW b
  where a.VESSEL_NO = b.VESSEL_NO
  and a.VESSEL_NO =p_VESSEL_NO
  and a.CLR_CERTF_NO=p_CLR_CERTF_NO
  order by a.CLR_CERTF_NO desc;

end ; 
/

