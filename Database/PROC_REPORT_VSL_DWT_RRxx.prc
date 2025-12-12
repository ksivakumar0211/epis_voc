CREATE OR REPLACE PROCEDURE "PROC_REPORT_VSL_DWT_RRXX" (
P_RECORDSET OUT SYS_REFCURSOR,
p varchar2 default null)
is
-------------------------------------------------------------------------------------------------------------------------------
 --Version:-1.0 intial creation -Sample procedure for creation of complex web reports in BIRT through Back-end PL/SQL procedure 
 --Version:-1.1 Designed to handle dynamic row and column group generation with cross-tab feature for matrix reports. 
--------------------------------------------------------------------------------------------------------------------------------
 STR_SQLSTRING VARCHAR2(4000);
begin

 OPEN P_RECORDSET FOR 
 /*select 1000 DWT_size,100 dwt,'V1' vsl_type,10 no_of_vsl from dual;*/
select '1 to 10000' DWT_size,sum(DWT) dwt,vsl_type,sum(cnt) no_of_vsl
from
(
select a.DWT_MT DWT,c.VSL_TYPE_NAME vsl_type, count(*) cnt
from VS_TH_VESPRO_VESSEL_DETAILS a,PO_TH_CALINF_PCS b,VS_M_VESSELTYPE c
where a.IMO_NUMBER = b.IMO_NUMBER
and b.VESSEL_TYPE = c.VSL_TYPE_CD
and c.VSL_TYPE_CD in ('VT/3','VT/10','VT/15','VT/21')
group by a.DWT_MT,c.VSL_TYPE_NAME
union
select a.DWT_MT DWT,'others1' vsl_type, count(*) cnt
from VS_TH_VESPRO_VESSEL_DETAILS a,PO_TH_CALINF_PCS b,VS_M_VESSELTYPE c
where a.IMO_NUMBER = b.IMO_NUMBER
and b.VESSEL_TYPE = c.VSL_TYPE_CD
and c.VSL_TYPE_CD not in ('VT/3','VT/10','VT/15','VT/21')
group by a.DWT_MT,c.VSL_TYPE_NAME
)
where DWT between 1 and 10000
group by vsl_type
union
select '10001 to 20000' DWT_type,sum(DWT),vsl_type,sum(cnt)
from
(
select a.DWT_MT DWT,c.VSL_TYPE_NAME vsl_type, count(*) cnt
from VS_TH_VESPRO_VESSEL_DETAILS a,PO_TH_CALINF_PCS b,VS_M_VESSELTYPE c
where a.IMO_NUMBER = b.IMO_NUMBER
and b.VESSEL_TYPE = c.VSL_TYPE_CD
and c.VSL_TYPE_CD in ('VT/3','VT/10','VT/15','VT/21')
group by a.DWT_MT,c.VSL_TYPE_NAME
union
select a.DWT_MT DWT,'others2' vsl_type, count(*) cnt
from VS_TH_VESPRO_VESSEL_DETAILS a,PO_TH_CALINF_PCS b,VS_M_VESSELTYPE c
where a.IMO_NUMBER = b.IMO_NUMBER
and b.VESSEL_TYPE = c.VSL_TYPE_CD
and c.VSL_TYPE_CD not in ('VT/3','VT/10','VT/15','VT/21')
group by a.DWT_MT,c.VSL_TYPE_NAME
)
where DWT between 10001 and 20000
group by vsl_type
union
select '20001 to 30000' DWT_type,sum(DWT),vsl_type,sum(cnt)
from
(
select a.DWT_MT DWT,c.VSL_TYPE_NAME vsl_type, count(*) cnt
from VS_TH_VESPRO_VESSEL_DETAILS a,PO_TH_CALINF_PCS b,VS_M_VESSELTYPE c
where a.IMO_NUMBER = b.IMO_NUMBER
and b.VESSEL_TYPE = c.VSL_TYPE_CD
and c.VSL_TYPE_CD in ('VT/3','VT/10','VT/15','VT/21')
group by a.DWT_MT,c.VSL_TYPE_NAME
union
select a.DWT_MT DWT,'others3' vsl_type, count(*) cnt
from VS_TH_VESPRO_VESSEL_DETAILS a,PO_TH_CALINF_PCS b,VS_M_VESSELTYPE c
where a.IMO_NUMBER = b.IMO_NUMBER
and b.VESSEL_TYPE = c.VSL_TYPE_CD
and c.VSL_TYPE_CD not in ('VT/3','VT/10','VT/15','VT/21')
group by a.DWT_MT,c.VSL_TYPE_NAME
)
where DWT between 20001 and 30000
group by vsl_type
union
select '30001 to 40000' DWT_type,sum(DWT),vsl_type,sum(cnt)
from
(
select a.DWT_MT DWT,c.VSL_TYPE_NAME vsl_type, count(*) cnt
from VS_TH_VESPRO_VESSEL_DETAILS a,PO_TH_CALINF_PCS b,VS_M_VESSELTYPE c
where a.IMO_NUMBER = b.IMO_NUMBER
and b.VESSEL_TYPE = c.VSL_TYPE_CD
and c.VSL_TYPE_CD in ('VT/3','VT/10','VT/15','VT/21')
group by a.DWT_MT,c.VSL_TYPE_NAME
union
select a.DWT_MT DWT,'others4' vsl_type, count(*) cnt
from VS_TH_VESPRO_VESSEL_DETAILS a,PO_TH_CALINF_PCS b,VS_M_VESSELTYPE c
where a.IMO_NUMBER = b.IMO_NUMBER
and b.VESSEL_TYPE = c.VSL_TYPE_CD
and c.VSL_TYPE_CD not in ('VT/3','VT/10','VT/15','VT/21')
group by a.DWT_MT,c.VSL_TYPE_NAME
)
where DWT between 30001 and 40000
group by vsl_type
union
select '40001 to 50000' DWT_type,sum(DWT),vsl_type,sum(cnt)
from
(
select a.DWT_MT DWT,c.VSL_TYPE_NAME vsl_type, count(*) cnt
from VS_TH_VESPRO_VESSEL_DETAILS a,PO_TH_CALINF_PCS b,VS_M_VESSELTYPE c
where a.IMO_NUMBER = b.IMO_NUMBER
and b.VESSEL_TYPE = c.VSL_TYPE_CD
and c.VSL_TYPE_CD in ('VT/3','VT/10','VT/15','VT/21')
group by a.DWT_MT,c.VSL_TYPE_NAME
union
select a.DWT_MT DWT,'others5' vsl_type, count(*) cnt
from VS_TH_VESPRO_VESSEL_DETAILS a,PO_TH_CALINF_PCS b,VS_M_VESSELTYPE c
where a.IMO_NUMBER = b.IMO_NUMBER
and b.VESSEL_TYPE = c.VSL_TYPE_CD
and c.VSL_TYPE_CD not in ('VT/3','VT/10','VT/15','VT/21')
group by a.DWT_MT,c.VSL_TYPE_NAME
)
where DWT between 40001 and 50000
group by vsl_type
union
select '50001 to 80000' DWT_type,sum(DWT),vsl_type,sum(cnt)
from
(
select a.DWT_MT DWT,c.VSL_TYPE_NAME vsl_type, count(*) cnt
from VS_TH_VESPRO_VESSEL_DETAILS a,PO_TH_CALINF_PCS b,VS_M_VESSELTYPE c
where a.IMO_NUMBER = b.IMO_NUMBER
and b.VESSEL_TYPE = c.VSL_TYPE_CD
and c.VSL_TYPE_CD in ('VT/3','VT/10','VT/15','VT/21')
group by a.DWT_MT,c.VSL_TYPE_NAME
union
select a.DWT_MT DWT,'others6' vsl_type, count(*) cnt
from VS_TH_VESPRO_VESSEL_DETAILS a,PO_TH_CALINF_PCS b,VS_M_VESSELTYPE c
where a.IMO_NUMBER = b.IMO_NUMBER
and b.VESSEL_TYPE = c.VSL_TYPE_CD
and c.VSL_TYPE_CD not in ('VT/3','VT/10','VT/15','VT/21')
group by a.DWT_MT,c.VSL_TYPE_NAME
)
where DWT between 50001 and 80000
group by vsl_type
union
select '80001 to 100000' DWT_type,sum(DWT),vsl_type,sum(cnt)
from
(
select a.DWT_MT DWT,c.VSL_TYPE_NAME vsl_type, count(*) cnt
from VS_TH_VESPRO_VESSEL_DETAILS a,PO_TH_CALINF_PCS b,VS_M_VESSELTYPE c
where a.IMO_NUMBER = b.IMO_NUMBER
and b.VESSEL_TYPE = c.VSL_TYPE_CD
and c.VSL_TYPE_CD in ('VT/3','VT/10','VT/15','VT/21')
group by a.DWT_MT,c.VSL_TYPE_NAME
union
select a.DWT_MT DWT,'others7' vsl_type, count(*) cnt
from VS_TH_VESPRO_VESSEL_DETAILS a,PO_TH_CALINF_PCS b,VS_M_VESSELTYPE c
where a.IMO_NUMBER = b.IMO_NUMBER
and b.VESSEL_TYPE = c.VSL_TYPE_CD
and c.VSL_TYPE_CD not in ('VT/3','VT/10','VT/15','VT/21')
group by a.DWT_MT,c.VSL_TYPE_NAME
)
where DWT between 80001 and 100000
group by vsl_type
union
select 'above one lakk' DWT_type,sum(DWT),vsl_type,sum(cnt)
from
(
select a.DWT_MT DWT,c.VSL_TYPE_NAME vsl_type, count(*) cnt
from VS_TH_VESPRO_VESSEL_DETAILS a,PO_TH_CALINF_PCS b,VS_M_VESSELTYPE c
where a.IMO_NUMBER = b.IMO_NUMBER
and b.VESSEL_TYPE = c.VSL_TYPE_CD
and c.VSL_TYPE_CD in ('VT/3','VT/10','VT/15','VT/21')
group by a.DWT_MT,c.VSL_TYPE_NAME
union
select a.DWT_MT DWT,'others8' vsl_type, count(*) cnt
from VS_TH_VESPRO_VESSEL_DETAILS a,PO_TH_CALINF_PCS b,VS_M_VESSELTYPE c
where a.IMO_NUMBER = b.IMO_NUMBER
and b.VESSEL_TYPE = c.VSL_TYPE_CD
and c.VSL_TYPE_CD not in ('VT/3','VT/10','VT/15','VT/21')
group by a.DWT_MT,c.VSL_TYPE_NAME
)
where DWT > 100000
group by vsl_type;

 end EPISVOC.PROC_REPORT_VSL_DWT_RRxx; 
/

