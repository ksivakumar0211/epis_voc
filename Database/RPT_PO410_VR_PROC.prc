CREATE OR REPLACE PROCEDURE "RPT_PO410_VR_PROC" (
   p_recordset   OUT      sys_refcursor,
   p_from_date   IN       VARCHAR2
)
IS
--MONTHLY OCCUPANCY OPEN AREA VR 
BEGIN
   OPEN p_recordset FOR
   select WAREHOUSE_TYPE,occupancy_date_desc,area
    --,capacity,ROUND ((area /capacity) * 100) pct
   from(
      SELECT   TO_CHAR (a.occupancy_date, 'dd/mm/rrrr') occupancy_date_desc,
               WAREHOUSE_TYPE, SUM (a.area) area,sum(b.total_area) capacity
          FROM po_td_rental_occupancy a, po_mh_store_position_tr b
         WHERE a.warehouse_location = b.warehouse_id
           AND TO_CHAR (a.occupancy_date, 'mm/yyyy')=TO_CHAR (to_date(p_from_date,'dd/mm/rrrr'), 'mm/yyyy')
           AND WAREHOUSE_TYPE in ('WTV','TV','WHV') 
      GROUP BY TO_CHAR (a.occupancy_date, 'dd/mm/rrrr'), WAREHOUSE_TYPE);
END; 
/

