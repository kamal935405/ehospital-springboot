select case 
         when app_date <= current_date then 4 
         else sum(flag)  
       end as flag,
       string_agg(on_mouse,'') as on_mouse,
       app_date,
       to_char(app_date,'dd/MM/yyyy') as app_date_,
       to_char(app_date,'MM') as mon_,
       to_char(app_date,'dd') as day_,
       to_char(app_date,'yyyy') as yr_
from (
       select flag,on_mouse,app_date 
       from (
              select 
                     /* FLAG CASE (depends on app_cat) */
                     case when counter_remaning <= 0 then 2 
                          else case when counter_actual_remaning <= 0 then 3 else 1 end 
                     end as flag ,

                     ''''||case when counter_remaning <0 then 0 else counter_remaning end||'/'||counter_total||''','''||
                     case when web_remaning<0 then 0 else web_remaning end||'/'||web_total||''','''||
                     phone_remaning||'/'||phone_total||''','''||
                     email_remaning||'/'||email_total||''','''||
                     other_remaning||'/'||other_total||''','''||
                     to_char(app_date,'dd/MM/yyyy')||'''' 
                     as on_mouse,

                     app_date,
                     counter_total,counter_given,counter_remaning,
                     web_total,web_given,web_remaning,
                     phone_total,phone_given,phone_remaning,
                     email_total,email_given,email_remaning,
                     other_total,other_given,other_remaning

              from (
                     select 
                             app_date,
                             counter_actual - counter_given as counter_actual_remaning,
                             web_actual - web_given as web_actual_remaning,
                             phone_actual - phone_given as phone_actual_remaning,
                             email_actual - email_given as email_actual_remaning,
                             other_actual - other_given as other_actual_remaning,

                             counter_total,
                             counter_given,
                             counter_total - counter_given as counter_remaning,

                             web_total,
                             web_given,
                             web_total - web_given as web_remaning,

                             phone_total,
                             phone_given,
                             phone_total - phone_given as phone_remaning,

                             email_total,
                             email_given,
                             email_total - email_given as email_remaning,

                             other_total,
                             other_given,
                             other_total - other_given as other_remaning

                     from (
                             select 
                                     app_date,
                                     sum(coalesce(counter_actual,0)) as counter_actual,
                                     sum(coalesce(web_actual,0)) as web_actual,
                                     sum(coalesce(phone_actual,0)) as phone_actual,
                                     sum(coalesce(email_actual,0)) as email_actual,
                                     sum(coalesce(other_actual,0)) as other_actual,

                                     case 
                                           when app_date=current_date then sum(coalesce(counter_overbook,0)) 
                                           when app_date>current_date  then sum(coalesce(counter_advance,0)) 
                                     end as counter_total,

                                     sum(coalesce(counter_given,0)) as counter_given,

                                     case 
                                           when app_date=current_date then sum(coalesce(web_overbook,0)) 
                                           when app_date>current_date then sum(coalesce(web_advance,0)) 
                                     end as web_total,

                                     sum(coalesce(web_given,0)) as web_given,

                                     case 
                                           when app_date=current_date then sum(coalesce(phone_overbook,0)) 
                                           when app_date>current_date  then sum(coalesce(phone_advance,0)) 
                                     end as phone_total,

                                     sum(coalesce(phone_given,0)) as phone_given,

                                     case 
                                           when app_date=current_date then sum(coalesce(email_overbook,0)) 
                                           when app_date>current_date then sum(coalesce(email_advance,0)) 
                                     end as email_total,

                                     sum(coalesce(email_given,0)) as email_given,

                                     case 
                                           when app_date=current_date then sum(coalesce(other_overbook,0))  
                                           when app_date>current_date then sum(coalesce(other_advance,0)) 
                                     end as other_total,

                                     sum(coalesce(other_given,0)) as other_given

                             from (
                                     select 
                                            app_date,dept_id,unit_id,clinic_id,doc_id,
                                            counter_actual,web_actual,phone_actual,email_actual,other_actual,

                                            case when app_date=current_date 
                                                 then counter_overbook 
                                                 else counter_overbook 
                                            end as counter_overbook,

                                            counter_advance,

                                            case when app_date=current_date 
                                                 then counter_given 
                                                 else counter_given 
                                            end as counter_given,

                                            case when app_date=current_date 
                                                 then web_overbook 
                                                 else web_overbook 
                                            end as web_overbook,

                                            web_advance,

                                            case when app_date=current_date 
                                                 then web_given 
                                                 else web_given 
                                            end as web_given,

                                            phone_overbook,
                                            phone_advance,
                                            phone_given,

                                            email_overbook,
                                            email_advance,
                                            email_given,

                                            other_overbook,
                                            other_advance,
                                            other_given

                                     from appointment.doctor_slot_availability_sub
                                     where hospital_id = :hospitalId
                                       and app_type = :appType
                                       and dept_id = :deptId
                                       and is_available = true
                                       and app_date < valid_upto
                                       -- (unit and clinic conditions filled dynamically)
                                   ) f

                             group by app_date,
                                      case when app_date=current_date then counter_overbook else counter_overbook end,
                                      case when app_date=current_date then counter_given else counter_given end,
                                      case when app_date=current_date then web_overbook else web_overbook end,
                                      case when app_date=current_date then web_given else web_given end,
                                      dept_id,unit_id,clinic_id,doc_id,
                                      counter_actual,web_actual,phone_actual,email_actual,other_actual,
                                      counter_advance,web_advance,phone_overbook,phone_advance,
                                      phone_given,email_overbook,email_advance,email_given,
                                      other_overbook,other_advance,other_given
                           ) f

                     group by app_date
              ) t
       ) t1
     ) t2

union

select 0 as flag,
       '' as on_mouse,
       dt::date as app_date
from generate_series(
       date_trunc('month', (current_date + interval ':calMonth month')::date),
       (date_trunc('month', (current_date + interval ':calMonth month')::date)+'1month'::interval-'1day'::interval)::date,
       '1 day'::interval
     ) dt

group by app_date
order by app_date;
