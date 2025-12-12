CREATE OR REPLACE PROCEDURE EPISVOC.RPT_RL020_PROC (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_month              varchar2 default null,
p_year               varchar2 default null)
is
begin
 OPEN P_RECORDSET FOR
 select cargo,CURR_QTY,CURR_RAKES,PREV_RAKES,PREV_QTY,(nvl(CURR_QTY,0) + nvl(PREV_QTY,0)) tot_qty,(nvl(CURR_RAKES,0) + 

nvl(PREV_RAKES,0)) tot_rakes
from
(select NVL(p.cargo,q.cargo) cargo,p.cargo_qty CURR_QTY,p.no_of_rakes CURR_RAKES,q.cargo_qty PREV_QTY,q.no_of_rakes PREV_RAKES
from
(
select CARGO, sum(CARGO_QTY) CARGO_QTY, sum(NO_OF_RAKES) NO_OF_RAKES
from RO_CARGO_RAKE_VW
where to_char(RR_RECV_DT,'MM') = P_MONTH 
AND to_char(RR_RECV_DT,'RRRR') = P_YEAR 
group by CARGO 
) p,
(select CARGO, sum(CARGO_QTY) CARGO_QTY, sum(NO_OF_RAKES) NO_OF_RAKES
from RO_CARGO_RAKE_VW
where RR_RECV_DT between to_date('01-04'||decode(P_MONTH,'01',P_YEAR - 1,'02',P_YEAR - 1,'03',P_YEAR - 1,P_YEAR),'dd-mm-rrrr')
and last_day(to_date('01-'||to_char(P_MONTH - 1)||'-'||P_YEAR,'dd-mm-rrrr'))
group by CARGO
) q
where p.cargo = q.cargo(+)
UNION
select NVL(p.cargo,q.cargo) cargo,p.cargo_qty CURR_QTY,p.no_of_rakes CURR_RAKES,q.cargo_qty PREV_QTY,q.no_of_rakes PREV_RAKES
from
(
select CARGO, sum(CARGO_QTY) CARGO_QTY, sum(NO_OF_RAKES) NO_OF_RAKES
from RO_CARGO_RAKE_VW
where to_char(RR_RECV_DT,'MM') = P_MONTH 
AND to_char(RR_RECV_DT,'RRRR') = P_YEAR 
group by CARGO
) p,
(select CARGO, sum(CARGO_QTY) CARGO_QTY, sum(NO_OF_RAKES) NO_OF_RAKES
from RO_CARGO_RAKE_VW
where RR_RECV_DT between to_date('01-04'||decode(P_MONTH,'01',P_YEAR - 1,'02',P_YEAR - 1,'03',P_YEAR - 1,P_YEAR),'dd-mm-rrrr')
and last_day(to_date('01-'||to_char(P_MONTH - 1)||'-'||P_YEAR,'dd-mm-rrrr'))
group by CARGO
) q
where p.cargo(+) = q.cargo
);
end ; 
/

