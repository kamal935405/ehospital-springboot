package com.EhospitalApp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.EhospitalApp.dto.DistrictMasterDTO;
import com.EhospitalApp.models.StateMaster;
import com.EhospitalApp.service.DistrictMasterService;
import com.EhospitalApp.service.StateMasterService;

@RestController
@RequestMapping("/api/lgd")
public class LGDController {
	
	
	    private final StateMasterService stateMasterService;
	    
	    private final DistrictMasterService districtMasterService;

	    public LGDController(StateMasterService stateMasterService,DistrictMasterService districtMasterService) {
	        this.stateMasterService = stateMasterService;
	        this.districtMasterService=districtMasterService;
	    }

	    @GetMapping("/states")
	    public List<StateMaster> getStates() {
	        return stateMasterService.getAllStates();
	    }
	    
	    @GetMapping("/districts")
	    public ResponseEntity<List<DistrictMasterDTO>> getDistrictsByStateCode(@RequestParam Integer stateCode) {
	        List<DistrictMasterDTO> districts = districtMasterService.getDistrictsByStateCode(stateCode);
	        if (districts.isEmpty()) {
	            return ResponseEntity.notFound().build();
	        } else {
	            return ResponseEntity.ok(districts);
	        }
	    }


}
