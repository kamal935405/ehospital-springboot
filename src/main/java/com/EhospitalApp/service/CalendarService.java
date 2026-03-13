package com.EhospitalApp.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.EhospitalApp.repo.CalendarRepository;

@Service
public class CalendarService {
	
	
	private final CalendarRepository repository;

    @Autowired
    public CalendarService(CalendarRepository repository) {
        this.repository = repository;
    }
	
	
	
	public Map<String,Object> prepareAppointmentCalendar(int hospitalId, int deptId, int unitId, int clinicId, int roomId, int docId, int appType, int appCat, String isAutoDoc, int calMonth, int isPAUser, int isPADoc) {
        Map<String,Object> outerData = new HashMap<>();

        // 1) event calendar (holidays + employee_event_calender)
        List<Map<String,Object>> eventCalendar = repository.fetchEventCalendar(hospitalId, calMonth, clinicId, docId);

        // 2) first month first day / clinic info
        List<Map<String,Object>> startDay = repository.fetchStartDay(hospitalId, deptId, calMonth);

        // 3) calendar data (big SQL)
        List<Map<String,Object>> calendarData = repository.fetchCalendarData(hospitalId, deptId, unitId, clinicId, docId, appType, appCat, isAutoDoc, calMonth, isPAUser, isPADoc);

        outerData.put("eventCalender", eventCalendar);
        outerData.put("startDay", startDay);
        outerData.put("calenderData", calendarData);

        return outerData;
    }

}
