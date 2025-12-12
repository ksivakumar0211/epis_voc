CREATE OR REPLACE FORCE VIEW EPISVOC.PO_T_VESSEL_COMPLITION_CR_VW
(VCC_ID, VESSEL_NO, IMP_COMP_DATE, IMP_COMP_DATE_ORI, IMP_COMP_SHIFT, 
 EXP_COMP_DATE, EXP_COMP_DATE_ORI, EXP_COMP_SHIFT, CREATED_BY, CREATED_ON, 
 MODIFIED_BY, MODIFIED_ON, ZONE_ID, IMPORT_CARGO_COMMENCE_DATE, IMPORT_CARGO_COMMENCE_DATE_ORI, 
 IMPORT_COMMENCE_SHIFT, EXPORT_CARGO_COMMENCE_DATE, EXPORT_CARGO_COMMENCE_DATE_ORI, EXPORT_COMMENCE_SHIFT)
AS 
select VCC_ID, VESSEL_NO, 
CASE
   WHEN TO_CHAR (IMP_COMP_DATE_ORI, 'AM') = 'AM'
   AND IMP_COMP_SHIFT = 3
    THEN TRUNC (IMP_COMP_DATE_ORI - 1)
    ELSE TRUNC(IMP_COMP_DATE_ORI)
    END IMP_COMP_DATE,
IMP_COMP_DATE_ORI, IMP_COMP_SHIFT, 
CASE
   WHEN TO_CHAR (EXP_COMP_DATE_ORI, 'AM') = 'AM'
   AND EXP_COMP_SHIFT = 3
    THEN TRUNC (EXP_COMP_DATE_ORI - 1)
    ELSE TRUNC(EXP_COMP_DATE_ORI)
    END EXP_COMP_DATE,
EXP_COMP_DATE_ORI, 
 EXP_COMP_SHIFT, CREATED_BY, CREATED_ON, MODIFIED_BY, MODIFIED_ON, 
 ZONE_ID,
 CASE
   WHEN TO_CHAR (IMPORT_CARGO_COMMENCE_DATE_ORI, 'AM') = 'AM'
   AND IMPORT_COMMENCE_SHIFT = 3
    THEN TRUNC (IMPORT_CARGO_COMMENCE_DATE_ORI - 1)
    ELSE TRUNC(IMPORT_CARGO_COMMENCE_DATE_ORI)
    END IMPORT_CARGO_COMMENCE_DATE, 
 IMPORT_CARGO_COMMENCE_DATE_ORI, IMPORT_COMMENCE_SHIFT,
 CASE
   WHEN TO_CHAR (EXPORT_CARGO_COMMENCE_DATE_ORI, 'AM') = 'AM'
   AND EXPORT_COMMENCE_SHIFT = 3
    THEN TRUNC (EXPORT_CARGO_COMMENCE_DATE_ORI - 1)
    ELSE TRUNC(EXPORT_CARGO_COMMENCE_DATE_ORI)
    END EXPORT_CARGO_COMMENCE_DATE,
  EXPORT_CARGO_COMMENCE_DATE_ORI, EXPORT_COMMENCE_SHIFT
  from(
select 
  VCC_ID                     ,
  VESSEL_NO                  ,
  IMP_COMP_DATE IMP_COMP_DATE_ORI,
   case
        when (IMP_COMP_DATE between  TO_DATE(TRUNC(IMP_COMP_DATE) ||' 06:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(IMP_COMP_DATE) ||'
                                                                              14:00','dd/mm/rrrr hh24:mi')) then 1
        when (IMP_COMP_DATE between  TO_DATE(TRUNC(IMP_COMP_DATE) ||' 14:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(IMP_COMP_DATE) ||'
                                                                              22:00','dd/mm/rrrr hh24:mi')) then 2
        when (IMP_COMP_DATE between  TO_DATE(TRUNC(IMP_COMP_DATE) ||' 22:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(IMP_COMP_DATE) ||'
                                                                              23:59','dd/mm/rrrr hh24:mi')) then 3
       else 3
       end IMP_COMP_SHIFT,
  EXP_COMP_DATE   EXP_COMP_DATE_ORI  ,
   case
        when (EXP_COMP_DATE between  TO_DATE(TRUNC(EXP_COMP_DATE) ||' 06:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(EXP_COMP_DATE) ||'
                                                                              14:00','dd/mm/rrrr hh24:mi')) then 1
        when (EXP_COMP_DATE between  TO_DATE(TRUNC(EXP_COMP_DATE) ||' 14:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(EXP_COMP_DATE) ||'
                                                                              22:00','dd/mm/rrrr hh24:mi')) then 2
        when (EXP_COMP_DATE between  TO_DATE(TRUNC(EXP_COMP_DATE) ||' 22:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(EXP_COMP_DATE) ||'
                                                                              23:59','dd/mm/rrrr hh24:mi')) then 3
        else 3                                                                      
   end EXP_COMP_SHIFT,
  CREATED_BY                 ,
  CREATED_ON                 ,
  MODIFIED_BY                ,
  MODIFIED_ON                ,
  ZONE_ID                    ,
  IMPORT_CARGO_COMMENCE_DATE IMPORT_CARGO_COMMENCE_DATE_ORI,
    case
        when (IMPORT_CARGO_COMMENCE_DATE between  TO_DATE(TRUNC(IMPORT_CARGO_COMMENCE_DATE) ||' 06:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(IMPORT_CARGO_COMMENCE_DATE) ||'
                                                                              14:00','dd/mm/rrrr hh24:mi')) then 1
        when (IMPORT_CARGO_COMMENCE_DATE between  TO_DATE(TRUNC(IMPORT_CARGO_COMMENCE_DATE) ||' 14:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(IMPORT_CARGO_COMMENCE_DATE) ||'
                                                                              22:00','dd/mm/rrrr hh24:mi')) then 2
        when (IMPORT_CARGO_COMMENCE_DATE between  TO_DATE(TRUNC(IMPORT_CARGO_COMMENCE_DATE) ||' 22:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(IMPORT_CARGO_COMMENCE_DATE) ||'
                                                                              23:59','dd/mm/rrrr hh24:mi')) then 3
        else 3
        end IMPORT_COMMENCE_SHIFT ,
  EXPORT_CARGO_COMMENCE_DATE EXPORT_CARGO_COMMENCE_DATE_ORI,
    case
        when (EXPORT_CARGO_COMMENCE_DATE between  TO_DATE(TRUNC(EXPORT_CARGO_COMMENCE_DATE) ||' 06:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(EXPORT_CARGO_COMMENCE_DATE) ||'
                                                                              14:00','dd/mm/rrrr hh24:mi')) then 1
        when (EXPORT_CARGO_COMMENCE_DATE between  TO_DATE(TRUNC(EXPORT_CARGO_COMMENCE_DATE) ||' 14:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(EXPORT_CARGO_COMMENCE_DATE) ||'
                                                                              22:00','dd/mm/rrrr hh24:mi')) then 2
        when (EXPORT_CARGO_COMMENCE_DATE between  TO_DATE(TRUNC(EXPORT_CARGO_COMMENCE_DATE) ||' 22:00','dd/mm/rrrr hh24:mi') and  TO_DATE(TRUNC(EXPORT_CARGO_COMMENCE_DATE) ||'
                                                                              23:59','dd/mm/rrrr hh24:mi')) then 3
        else 3
        end EXPORT_COMMENCE_SHIFT
  from 
  PO_T_VESSEL_COMPLITION_CR)
/



