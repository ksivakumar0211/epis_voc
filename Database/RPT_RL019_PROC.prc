CREATE OR REPLACE PROCEDURE EPISVOC.RPT_RL019_PROC (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null)
is
begin
 OPEN P_RECORDSET FOR
 select IMPORT_EXPORT, sum(empty_20) empty_20,sum(empty_40) empty_40,sum(Load_20) Load_20,sum(Load_40) Load_40,sum(tot_nos) tot_nos,sum(tot_teus) tot_teus
from( 
select decode(nvl(a.IMPORT_EXPORT_FLAG,nvl(b.IMPORT_EXPORT_FLAG,nvl(c.IMPORT_EXPORT_FLAG,d.IMPORT_EXPORT_FLAG))) ,'I','Inward','E','Outward') IMPORT_EXPORT, 
nvl(empty_20,0) empty_20,nvl(empty_40,0) empty_40,nvl(Load_20,0) Load_20,nvl(Load_40,0) Load_40,
(nvl(empty_20,0)+nvl(empty_40,0)+nvl(Load_20,0)+nvl(Load_40,0)) tot_nos,
(nvl(empty_20,0)+(2*nvl(empty_40,0))+nvl(Load_20,0)+(2*nvl(Load_40,0))) tot_teus
from 
(SELECT IMPORT_EXPORT_FLAG, CONT_SIZE , CONT_TYPE, TOT_NO_OF_CONT empty_20 
FROM RO_CONTAINER_VW
WHERE TRUNC(PLACE_DATE) BETWEEN to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr')
and CONT_SIZE = 20
and CONT_TYPE ='Empty') a,
(SELECT IMPORT_EXPORT_FLAG, CONT_SIZE , CONT_TYPE, TOT_NO_OF_CONT empty_40 
FROM RO_CONTAINER_VW
WHERE TRUNC(PLACE_DATE) BETWEEN to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr')
and CONT_SIZE = 40
and CONT_TYPE ='Empty') b,
(SELECT IMPORT_EXPORT_FLAG, CONT_SIZE , CONT_TYPE, TOT_NO_OF_CONT Load_20 
FROM RO_CONTAINER_VW
WHERE TRUNC(PLACE_DATE) BETWEEN to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr')
and CONT_SIZE = 20
and CONT_TYPE ='Load') c,
(SELECT IMPORT_EXPORT_FLAG, CONT_SIZE , CONT_TYPE, TOT_NO_OF_CONT Load_40 
FROM RO_CONTAINER_VW
WHERE TRUNC(PLACE_DATE) BETWEEN to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr')
and CONT_SIZE = 40
and CONT_TYPE ='Load') d
where a.IMPORT_EXPORT_FLAG  = b.IMPORT_EXPORT_FLAG(+)
and b.IMPORT_EXPORT_FLAG  = c.IMPORT_EXPORT_FLAG(+)
and c.IMPORT_EXPORT_FLAG  = d.IMPORT_EXPORT_FLAG(+)
UNION
select decode(nvl(a.IMPORT_EXPORT_FLAG,nvl(b.IMPORT_EXPORT_FLAG,nvl(c.IMPORT_EXPORT_FLAG,d.IMPORT_EXPORT_FLAG))) ,'I','Inward','E','Outward') IMPORT_EXPORT, 
empty_20,empty_40,Load_20,Load_40,
(nvl(empty_20,0)+nvl(empty_40,0)+nvl(Load_20,0)+nvl(Load_40,0)) tot_nos,
(nvl(empty_20,0)+(2*nvl(empty_40,0))+nvl(Load_20,0)+(2*nvl(Load_40,0))) tot_teus
from 
(SELECT IMPORT_EXPORT_FLAG, CONT_SIZE , CONT_TYPE, TOT_NO_OF_CONT empty_20 
FROM RO_CONTAINER_VW
WHERE TRUNC(PLACE_DATE) BETWEEN to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr')
and CONT_SIZE = 20
and CONT_TYPE ='Empty') a,
(SELECT IMPORT_EXPORT_FLAG, CONT_SIZE , CONT_TYPE, TOT_NO_OF_CONT empty_40 
FROM RO_CONTAINER_VW
WHERE TRUNC(PLACE_DATE) BETWEEN to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr')
and CONT_SIZE = 40
and CONT_TYPE ='Empty') b,
(SELECT IMPORT_EXPORT_FLAG, CONT_SIZE , CONT_TYPE, TOT_NO_OF_CONT Load_20 
FROM RO_CONTAINER_VW
WHERE TRUNC(PLACE_DATE) BETWEEN to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr')
and CONT_SIZE = 20
and CONT_TYPE ='Load') c,
(SELECT IMPORT_EXPORT_FLAG, CONT_SIZE , CONT_TYPE, TOT_NO_OF_CONT Load_40 
FROM RO_CONTAINER_VW
WHERE TRUNC(PLACE_DATE) BETWEEN to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr')
and CONT_SIZE = 40
and CONT_TYPE ='Load') d
where a.IMPORT_EXPORT_FLAG(+)  = b.IMPORT_EXPORT_FLAG
and b.IMPORT_EXPORT_FLAG(+)  = c.IMPORT_EXPORT_FLAG
and c.IMPORT_EXPORT_FLAG(+)  = d.IMPORT_EXPORT_FLAG
)
group by IMPORT_EXPORT;
end ; 
/

