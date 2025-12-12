CREATE OR REPLACE FUNCTION EPISVOC.RO_RAIL_WAGON_RETURN_FN(
   p_rake_no         VARCHAR2,
   p_agent_cd        VARCHAR2,
   p_gate_pass_type  VARCHAR2
)
   RETURN VARCHAR2
IS
cursor c1 is  select GATE_PASS_NO from RO_TD_REQ_GATE_PASS_RAKE  where RAKE_NO = p_rake_no and substr(GATE_PASS_NO,7,1) = p_gate_pass_type;
l_no_of_wagon                        NUMBER(3) ;
l_total_wg_in_gp                     NUMBER(3);
l_wagon_in_gate_pass                 NUMBER (10);
l_wagon_return                       NUMBER(3);
BEGIN
   select NVL(NO_OF_WAGON,0) into l_no_of_wagon
   from RO_TH_RAKE_GENERATION
   where RAKE_NO = p_rake_no
   and AGENT_CD = p_agent_cd ;

   if p_gate_pass_type = 'I' THEN
     l_total_wg_in_gp :=0  ;
     l_wagon_in_gate_pass :=0;
     for gate_pass_rec in c1
     loop
       select NVL(NO_OF_WAGON,0) into l_wagon_in_gate_pass from RO_TH_REQ_GATE_PASS_RAKE  where GATE_PASS_NO = gate_pass_rec.GATE_PASS_NO;
       l_total_wg_in_gp := l_total_wg_in_gp + l_wagon_in_gate_pass ;
     end loop;

    elsif p_gate_pass_type = 'O' THEN
       l_total_wg_in_gp :=0  ;
       l_wagon_in_gate_pass :=0;
       for gate_pass_rec in c1
       loop
         select NVL(NO_OF_WAGON,0) into l_wagon_in_gate_pass from RO_TH_REQ_GATE_PASS_RAKE  where GATE_PASS_NO = gate_pass_rec.GATE_PASS_NO  ;
         l_total_wg_in_gp := l_total_wg_in_gp + l_wagon_in_gate_pass ;
       end loop;
    end if;

     if  l_no_of_wagon = l_total_wg_in_gp   then
         l_wagon_return := 0 ;
     else
         l_wagon_return := l_no_of_wagon - l_total_wg_in_gp ;
     end if;
  return (l_wagon_return);
END RO_RAIL_WAGON_RETURN_FN; 
/

