package com.EhospitalApp.repo;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.dto.MicrobiologyReportDTO;
import com.EhospitalApp.dto.MicrobiologyReportView;
import com.EhospitalApp.models.LabObservationEntryMain;

@Repository
public interface MicrobiologyRepository extends JpaRepository<LabObservationEntryMain, Long>{
	
	
	/*
	 * @Query(""" SELECT new com.EhospitalApp.dto.MicrobiologyReportDTO( lom.regNo,
	 * lom.pname, lom.age, lom.psex, lom.pContactDetails, lom.templateUsed,
	 * lom.subTestName, mst.id.testId, mst.id.subTestId,
	 * to_char(lom.sampleCollectionDatetime, 'DD/MM/YYYY HH:MI PM'),
	 * to_char(lom.sampleCollectionDatetime, 'DD/MM/YYYY'), to_char(lom.verifyDate,
	 * 'DD/MM/YYYY HH:MI PM'), get_emp_user_name(cast(lom.entUser as integer),
	 * lom.id.hospitalId), get_emp_user_name(cast(lom.verifyBy as integer),
	 * lom.id.hospitalId) ) FROM LabObservationEntryMain lom JOIN MasSubtest mst ON
	 * mst.id.testId = lom.testId AND mst.id.subTestId = lom.subTestId AND
	 * mst.id.hospitalId = lom.id.hospitalId JOIN MasHospital mh ON mh.hospitalId =
	 * lom.id.hospitalId WHERE lom.reportId = :reportId AND lom.reportYear =
	 * :reportYear AND lom.regNo = :regNo AND lom.dailySamplenoStr =
	 * :dailySampleNoStr AND (lom.isConfidential IS NULL OR lom.isConfidential <>
	 * 'Y') AND lom.id.hospitalId = :hospitalId ORDER BY lom.templateUsed DESC,
	 * lom.slno, lom.slYear, lom.template_sl_no, mst.displayOrder """)
	 * List<MicrobiologyReportDTO> getMicrobiologyReport(
	 * 
	 * @Param("reportId") BigDecimal reportId,
	 * 
	 * @Param("reportYear") Integer reportYear,
	 * 
	 * @Param("regNo") String regNo,
	 * 
	 * @Param("dailySampleNoStr") String dailySampleNoStr,
	 * 
	 * @Param("hospitalId") Integer hospitalId);
	 */
	
	
	/*
	 * @Query(""" SELECT lom.regNo AS regNo, lom.pname AS pname, lom.age AS age,
	 * lom.psex AS psex, lom.pContactDetails AS contactDetails, lom.templateUsed AS
	 * templateUsed, lom.subTestName AS subTestName, mst.id.testId AS testId,
	 * mst.id.subTestId AS subTestId, to_char(lom.sampleCollectionDatetime,
	 * 'DD/MM/YYYY HH:MI PM') AS sampleCollectionDateTime,
	 * to_char(lom.sampleCollectionDatetime, 'DD/MM/YYYY') AS
	 * sampleCollectionDateOnly, to_char(lom.verifyDate, 'DD/MM/YYYY HH:MI PM') AS
	 * verifyDateTime, get_emp_user_name(cast(lom.entUser as integer),
	 * lom.id.hospitalId) AS enteredBy, get_emp_user_name(cast(lom.verifyBy as
	 * integer), lom.id.hospitalId) AS verifiedBy FROM LabObservationEntryMain lom
	 * JOIN MasSubtest mst ON mst.id.testId = lom.testId AND mst.id.subTestId =
	 * lom.subTestId AND mst.id.hospitalId = lom.id.hospitalId WHERE lom.reportId =
	 * :reportId AND lom.reportYear = :reportYear AND lom.regNo = :regNo AND
	 * lom.dailySampleNoStr = :dailySampleNoStr AND (lom.isConfidential IS NULL OR
	 * lom.isConfidential <> 'Y') AND lom.id.hospitalId = :hospitalId """)
	 * List<MicrobiologyReportView> getMicrobiologyReport(@Param("reportId")
	 * BigDecimal reportId,
	 * 
	 * @Param("reportYear") Integer reportYear,
	 * 
	 * @Param("regNo") String regNo,
	 * 
	 * @Param("dailySampleNoStr") String dailySampleNoStr,
	 * 
	 * @Param("hospitalId") Integer hospitalId);
	 */
	
	@Query("""
		    SELECT 
		        lom.regNo AS regNo,
		        lom.pname AS pname,
		        lom.age AS age,
		        lom.psex AS psex,
		        lom.pContactDetails AS contactDetails,
		        lom.templateUsed AS templateUsed,
		        lom.subTestName AS subTestName,
		        lom.testName AS testName,
		        mst.id.testId AS testId,
		        mst.id.subTestId AS subTestId,
		        COALESCE(mst.displayOrder, 0) AS subTestDisplayOrder,
		        mst.loincCode AS loincCode,
		        to_char(lom.sampleCollectionDatetime, 'DD/MM/YYYY HH:MI PM') AS sampleCollectionDateTime,
		        to_char(lom.sampleCollectionDatetime, 'DD/MM/YYYY') AS sampleDate,
		        to_char(lom.verifyDate, 'DD/MM/YYYY HH:MI PM') AS verifyDateTime,
		        to_char(lom.entDate, 'DD/MM/YYYY') AS entryDate,
		        to_char(lom.requiDate, 'DD/MM/YYYY') AS requiDate,
		        to_char(lom.regDate, 'DD/MM/YYYY HH:MI PM') AS pregDate,
		        to_char(lom.sampleReceivedTime, 'DD/MM/YYYY HH:MI PM') AS sampleReceivedTime,
		        to_char(lom.finalVerifyDateTime, 'DD/MM/YYYY HH:MI AM') AS finalVerifyDateTime,
		        lom.isDescriptiveTemplate AS isDescriptiveTemplate,
		        lom.templateSlNo AS templateSlNo,
		        lom.templateCaption AS templateCaption,
		        lom.descriptiveContents AS descriptiveContents,
		        lom.subtestResult AS subtestResult,
		        lom.subtestResultUnit AS subtestResultUnit,
		        lom.normalLowerRange AS normalLowerRange,
		        lom.normalUpperRange AS normalUpperRange,
		        lom.dailySampleNoStr AS dailySampleNoStr,
		        lom.sampleNo AS sampleNo,
		        lom.sampleYear AS sampleYear,
		        lom.sampleTypeDesc AS sampleTypeDesc,
		        lom.sampleComment AS sampleComment,
		        lom.sampleTypeId AS sampleTypeId,
		        lom.labId AS labId,
		        lom.labName AS labName,
		        lom.packageTestId AS packageTestId,
		        lom.packageSubTestId AS packageSubTestId,
		        lom.labReferenceNo AS labReferenceNo,
		        lom.obsIndicator AS obsIndicator,
		        lom.requiId AS requiId,
		        lom.requiYear AS requiYear,
		        mh.hospitalName AS hospitalName,
		        mh.address1 AS hospitalAddress1,
		        mh.address2 AS hospitalAddress2,
		        mh.pin AS hospitalPin,
		        lom.pAddress AS pAddress,
		        lom.mrdNo AS mrdNo,
		        lom.patientId AS patientId,
		        lom.pFilePosition AS pFilePosition,
		        lom.wardName AS wardName,
		        lom.ipdAdmissionId AS ipdAdmissionId,
		        lom.bedNo AS bedNo,
		        get_emp_user_name(cast(lom.entUser as integer), lom.id.hospitalId) AS enteredBy,
		        get_emp_user_name(cast(lom.verifyBy as integer), lom.id.hospitalId) AS verifiedBy,
		        lom.verificationComment AS verificationComment,
		        lom.verifyDoctor AS verifyDoctor,
		        lom.verifyDoctorEmpId AS verifyDoctorEmpId,
		        lom.level1DoctId AS level1DoctId,
		        lom.level1DoctComment AS level1DoctComment,
		        lom.level2DoctId AS level2DoctId,
		        lom.level2DoctComment AS level2DoctComment,
		        lom.isMicrobiology AS isMicrobiology,
		        lom.displayColNameMicroBioType2 AS displayColNameMicroBioType2,
		        lom.displayAntibioticsNameMicroBioType2 AS displayAntibioticsNameMicroBioType2,
		        laboratory.get_mas_lab_centres_name(lom.labCentreId, lom.id.hospitalId) AS labSubCentre,
		        laboratory.get_mas_sample_collection_centres_name(lom.collectionCentreId, lom.id.hospitalId) AS collectionCenter,
		        lom.processStepId AS processStepId,
		        lom.verifyYn AS verifyYn,
		        lom.orderByName AS orderByName,
		        lom.examinationDate AS examinationDate,
		        lom.unitName AS unitName,
                lom.unitIncharge AS unitIncharge,
                lom.department AS department,
                lom.specimenSite As specimenSite,
		        lom.id.slno AS slNo,
		        lom.id.slYear AS slYear,
		        lom.psexId AS psexId,
		        lom.pVisitNo AS pVisitNo,
		        lom.requiComments AS requiComments,
		        lom.labCentreId AS labCentreId
		    FROM LabObservationEntryMain lom
		       JOIN MasSubtest mst 
		            ON mst.id.testId = lom.testId
		           AND mst.id.subTestId = lom.subTestId
		           AND mst.id.hospitalId = lom.id.hospitalId
		       JOIN MasHospital mh
		            ON mh.hospitalId = lom.id.hospitalId
		    WHERE lom.reportId = :reportId
		      AND lom.reportYear = :reportYear
		      AND lom.regNo = :regNo
		      AND lom.dailySampleNoStr = :dailySampleNoStr
		      AND (lom.isConfidential IS NULL OR lom.isConfidential <> 'Y')
		      AND lom.id.hospitalId = :hospitalId
		    ORDER BY lom.templateUsed DESC, 
		             lom.id.slno, lom.id.slYear, 
		             lom.templateSlNo, 
		             subTestDisplayOrder ASC
		""")
		List<MicrobiologyReportView> getMicrobiologyReport(
		        @Param("reportId") BigDecimal reportId,
		        @Param("reportYear") Integer reportYear,
		        @Param("regNo") String regNo,
		        @Param("dailySampleNoStr") String dailySampleNoStr,
		        @Param("hospitalId") Integer hospitalId);


	
	
	

}
