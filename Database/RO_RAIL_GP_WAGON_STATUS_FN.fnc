CREATE OR REPLACE FUNCTION EPISVOC.RO_RAIL_GP_WAGON_STATUS_FN(
   p_rake_no         VARCHAR2,
   p_agent_cd        VARCHAR2
)
   RETURN VARCHAR2
IS
     l_no_of_wagon                        NUMBER(10) ;
     l_total_wg_in_gp                     NUMBER(10); 
     l_total_msg                          VARCHAR2 (100);
     l_gate_pass_no                       VARCHAR2 (100);
     l_wagon_in_gate_pass                 NUMBER (10);
     l_wagon_inside                       NUMBER(10);
     l_wagon_load                         NUMBER(10);
     l_wagon_unload                       NUMBER(10); 
     l_total_inside                       NUMBER(10);
     l_wagon_return                       NUMBER(10);
     
     cursor c1 is  select GATE_PASS_NO from RO_TD_REQ_GATE_PASS_RAKE  where RAKE_NO =p_rake_no;
     
     
     
BEGIN
   BEGIN
     
        SELECT NO_OF_WAGON into l_no_of_wagon  from RO_TH_RAKE_GENERATION where RAKE_NO = p_rake_no and AGENT_CD = p_agent_cd ;
        
      
        select count(WAGON_NO) into l_wagon_load  from RO_TD_WAGON_PLACE_LOAD where RAKE_NO = p_rake_no  and RELEASE_FLAG = 'Y' ;
        
        select count(WAGON_NO) into l_wagon_unload  from RO_TD_WAGON_PLACE_UNLOAD where RAKE_NO = p_rake_no  and RELEASE_FLAG = 'Y' ;
        
        
        l_total_inside := l_wagon_load + l_wagon_unload ;
        
        IF l_total_inside = 0
          THEN
          
              BEGIN
                      l_total_wg_in_gp :=0  ;
                      l_wagon_in_gate_pass :=0;
                     
                     
                      
                      for gate_pass_rec in c1
                      loop
                      
                       select NO_OF_WAGON into l_wagon_in_gate_pass from RO_TH_REQ_GATE_PASS_RAKE  where GATE_PASS_NO = gate_pass_rec.GATE_PASS_NO ;
                       
                       l_total_wg_in_gp := l_total_wg_in_gp + l_wagon_in_gate_pass ;
                      
                      
                      end loop;
                      
                     l_wagon_return := l_no_of_wagon - l_total_wg_in_gp ;
              
              
              
               EXCEPTION
                  WHEN NO_DATA_FOUND
                  THEN
                     raise_application_error
                                 (-20001,
                                  'Rate is not present in the Rate Master...'
                                 );
                  
              END;
          ELSE 
              BEGIN
                
               -- l_wagon_return := l_no_of_wagon - l_total_inside ;
               
                      l_total_wg_in_gp :=0  ;
                      l_wagon_in_gate_pass :=0;
                     
                     
                      
                      for gate_pass_rec in c1
                      loop
                      
                       select NO_OF_WAGON into l_wagon_in_gate_pass from RO_TH_REQ_GATE_PASS_RAKE  where GATE_PASS_NO = gate_pass_rec.GATE_PASS_NO ;
                       
                       l_total_wg_in_gp := l_total_wg_in_gp + l_wagon_in_gate_pass ;
                      
                      
                      end loop;
                      
                     l_wagon_return := l_no_of_wagon - l_total_wg_in_gp ;
               
               
                
                EXCEPTION
                  WHEN NO_DATA_FOUND
                  THEN
                     raise_application_error
                                 (-20001,
                                  'Rate is not present in the Rate Master...'
                                 );
              
              END;
            
        END IF;
      
        
        
       
   EXCEPTION
      WHEN NO_DATA_FOUND
      THEN
         raise_application_error
                     (-20001,
                      'Agent Code is not present in the System Parameters...'
                     );
   END;

    
  
   RETURN (l_wagon_return);
END; 
/

