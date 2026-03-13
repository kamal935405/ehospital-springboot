package com.EhospitalApp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.EhospitalApp.dto.DischargeTemplateDto;
import com.EhospitalApp.dto.TemplateContentDto;
import com.EhospitalApp.dto.TemplateGroupDto;
import com.EhospitalApp.models.DischargeTemplate;
import com.EhospitalApp.repo.DischargeTemplateRepository;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class DischargeTemplateService {

	@Autowired
	private DischargeTemplateRepository dischargeTemplateRepository;

	@Autowired
	private HttpServletRequest request;

	String imagePathBottomLeft = getClass().getResource("/static/images/corner_bottomleft.gif").toExternalForm();

	String imagePathBottomRight = getClass().getResource("/static/images/corner_bottomright.gif").toExternalForm();

	String imagePathTopLeft = getClass().getResource("/static/images/corner_topleft.gif").toExternalForm();
	String imagePathTopRight = getClass().getResource("/static/images/corner_topright.gif").toExternalForm();


	
	private String getContextPath() {
		return request.getContextPath();
	}

	private JdbcTemplate jdbcTemplate;

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public DischargeTemplateDto getDischargeTemplate(Integer hospitalId, Integer templateId) {
		Optional<DischargeTemplate> template = dischargeTemplateRepository.findByHospitalIdAndTemplateId(hospitalId,
				templateId);

		if (!template.isPresent()) {
			return null;
		}

		DischargeTemplate entity = template.get();
		return new DischargeTemplateDto(entity.getTemplateHeader().replace("\r\n", "<br/>"),
				entity.getTemplateSubheader().replace("\r\n", "<br/>"), entity.getIsPrintLogo(),
				entity.getIsPrintHospitalDet(), entity.getIsPrintTempHeader(), entity.getIsPrintTempSubHeader(),
				entity.getTemplateFooter() != null ? entity.getTemplateFooter() : "");
	}

	public String renderDischargeTemplate(int flagPrintOp, String regNo, String admissionId, int hospitalId,
			int templateId, String provDis) {

		// Get template groups
		List<TemplateGroupDto> groups = getTemplateGroups(templateId, flagPrintOp);

		StringBuilder htmlBuilder = new StringBuilder();

		for (TemplateGroupDto group : groups) {
			// Start group table
			htmlBuilder.append("<table width='100%'  cellpadding='1' border='0'>")
		    .append("<tr>")
		    .append("<td width='13px' valign='top' align='left'><img src='")
		    .append(imagePathTopLeft)
		    .append("' width='13' height='22'/></td>")
		    .append("<td style='border-top: 1px solid rgb(0,0,0);'>&#160;</td>")
		    .append("<td width='13px' valign='top' align='right'><img src='")
		    .append(imagePathTopRight)
		    .append("' width='13' height='22'/></td>")
		    .append("</tr>")
		    .append("<tr>")
		    .append("<td valign='top' align='left' style='border-left: 1px solid rgb(0,0,0);'>&#160;</td>")
		    .append("<td align='left' valign='middle'>")
		    .append("<table width='100%'>")
		    .append("<tr>");


			// Left aligned content
			htmlBuilder.append("<td align='left' width='").append(group.getLeftAlign()).append("%' valign='top'>");

			if ("dis".equalsIgnoreCase(provDis)) {
				htmlBuilder.append(getExtraDetailContent(flagPrintOp, hospitalId, regNo, admissionId,
						group.getGroupId(), templateId, "L"));
			} else {
				htmlBuilder.append(getExtraDetailContentNotify(flagPrintOp, hospitalId, regNo, admissionId,
						group.getGroupId(), templateId, "L"));
			}

			htmlBuilder.append(
					"</td><td valign='top' align='right' style='border-right: 1px solid rgb(0,0,0);'>&#160;</td>");

			// Right aligned content
			htmlBuilder.append("<td align='left' width='").append(group.getRightAlign()).append("%' valign='top'>");

			if ("dis".equalsIgnoreCase(provDis)) {
				htmlBuilder.append(getExtraDetailContent(flagPrintOp, hospitalId, regNo, admissionId,
						group.getGroupId(), templateId, "R"));
			} else {
				htmlBuilder.append(getExtraDetailContentNotify(flagPrintOp, hospitalId, regNo, admissionId,
						group.getGroupId(), templateId, "R"));
			}

			// Close group table
			htmlBuilder.append("</td></tr></table></td>").append(
					"<td valign='top' align='right' style='border-right: 1px solid rgb(0,0,0);'>&#160;</td></tr>")
					.append("<tr><td width='13' valign='bottom' align='left'><img width='13' height='22' src='")
					.append(imagePathBottomLeft).append("'/></td>")
					.append("<td style='border-bottom: 1px solid rgb(0,0,0);'>&#160;</td>")
					.append("<td width='13' valign='bottom' align='right'><img width='13' height='22' src='")
					.append(imagePathBottomRight)
					.append("'/></td></tr>")
			        .append("<tr><td valign='middle' align='center' style='height:2px'>&#160;</td></tr>")
					.append("</table>");
		}

		return htmlBuilder.toString();
	}

	@SuppressWarnings("deprecation")
	private List<TemplateGroupDto> getTemplateGroups(int templateId, int flagPrintOp) {
		String query;

		if (flagPrintOp == 0) {
			query = "SELECT DISTINCT g.print_left_align AS left_align, " + "g.print_right_align AS right_align, "
					+ "g.group_id, " + "g.group_name, " + "g.view_order " + "FROM config.template_content c "
					+ "INNER JOIN config.template_group g "
					+ "ON g.template_id = c.template_id AND g.group_id = c.group_id " + "WHERE g.template_id = ? "
					+ "AND c.content_type NOT IN (4,5,6,7,8,9) " + "AND c.content_name NOT LIKE 'Discharge Date' "
					+ "AND c.content_name NOT LIKE 'Discharge Time' " + "AND g.is_print = 'Y' "
					+ "ORDER BY g.view_order";
		} else {
			query = "SELECT DISTINCT g.print_left_align AS left_align, " + "g.print_right_align AS right_align, "
					+ "g.group_id, " + "g.group_name, " + "g.view_order " + "FROM config.template_content c "
					+ "INNER JOIN config.template_group g "
					+ "ON g.template_id = c.template_id AND g.group_id = c.group_id " + "WHERE g.template_id = ? "
					+ "AND c.content_name NOT LIKE 'Discharge Date' " + "AND c.content_name NOT LIKE 'Discharge Time' "
					+ "AND g.is_print = 'Y' " + "ORDER BY g.view_order";
		}

		try {
			return jdbcTemplate.query(query, new Object[] { templateId }, (rs, rowNum) -> {
				TemplateGroupDto dto = new TemplateGroupDto();
				dto.setGroupId(rs.getInt("group_id"));
				dto.setGroupName(rs.getString("group_name"));
				dto.setViewOrder(rs.getInt("view_order"));
				dto.setLeftAlign(rs.getInt("left_align"));
				dto.setRightAlign(rs.getInt("right_align"));
				return dto;
			});
		} catch (DataAccessException e) {
			throw new RuntimeException("Failed to retrieve template groups", e);
		}
	}

	private String getExtraDetailContentNotify(int flagPrintOp, int hospitalId, String regNo, String admissionId,
			int groupId, int templateId, String align) {

		String query = flagPrintOp == 0 ? "SELECT t1.align, t1.view_order, t1.template_id, t1.group_id, t1.content_id, "
				+ "t1.content_type, t1.content_name, COALESCE(t2.fld_value,'') AS fld_value "
				+ "FROM (SELECT align, view_order, template_id, group_id, content_id, content_name, content_type "
				+ "FROM config.template_content WHERE template_id = ? AND group_id = ? AND align = ? "
				+ "AND content_type NOT IN (4,5,6,7,8,9) AND content_name NOT LIKE 'Discharge Date' "
				+ "AND content_name NOT LIKE 'Discharge Time' AND is_print = 'Y') t1 "
				+ "LEFT JOIN (SELECT fld_value, to_number(split_part(temp_grp_cont_id,'_',1),'999') AS template_id, "
				+ "to_number(split_part(temp_grp_cont_id,'_',2),'999') AS group_id, "
				+ "to_number(split_part(temp_grp_cont_id,'_',3),'999') AS content_id, caption_name "
				+ "FROM ipd_patient_discharge_extra_tmp WHERE reg_no = ? AND ipd_admission_id = ? "
				+ "AND caption_name NOT LIKE 'Discharge Date' AND caption_name NOT LIKE 'Discharge Time') t2 "
				+ "ON t1.template_id = t2.template_id AND t1.group_id = t2.group_id AND t1.content_id = t2.content_id "
				+ "ORDER BY t1.group_id, t1.align, t1.view_order"
				: "SELECT string_agg(fld_value, 'Description-') AS fld_value, t3.align, t3.view_order, "
						+ "t3.template_id, t3.group_id, t3.content_id, t3.content_type, t3.content_name "
						+ "FROM (SELECT t1.align, t1.view_order, t1.template_id, t1.group_id, t1.content_id, "
						+ "t1.content_type, t1.content_name, COALESCE(t2.fld_value,'') AS fld_value "
						+ "FROM (SELECT align, view_order, template_id, group_id, content_id, content_name, content_type "
						+ "FROM config.template_content WHERE template_id = ? AND group_id = ? AND align = ? "
						+ "AND content_name NOT LIKE 'Discharge Date' AND content_name NOT LIKE 'Discharge Time' "
						+ "AND is_print = 'Y') t1 LEFT JOIN (SELECT fld_value, "
						+ "to_number(split_part(temp_grp_cont_id,'_',1),'999') AS template_id, "
						+ "to_number(split_part(temp_grp_cont_id,'_',2),'999') AS group_id, "
						+ "to_number(split_part(temp_grp_cont_id,'_',3),'999') AS content_id, caption_name "
						+ "FROM ipd_patient_discharge_extra_tmp WHERE reg_no = ? AND ipd_admission_id = ? "
						+ "AND caption_name NOT LIKE 'Discharge Date' AND caption_name NOT LIKE 'Discharge Time') t2 "
						+ "ON t1.template_id = t2.template_id AND t1.group_id = t2.group_id AND t1.content_id = t2.content_id) t3 "
						+ "GROUP BY t3.align, t3.view_order, t3.template_id, t3.group_id, t3.content_id, t3.content_type, t3.content_name "
						+ "ORDER BY t3.group_id, t3.align, t3.view_order";

		@SuppressWarnings("deprecation")
		List<TemplateContentDto> contents = jdbcTemplate.query(query,
				new Object[] { templateId, groupId, align, regNo, admissionId }, (rs, rowNum) -> {
					TemplateContentDto dto = new TemplateContentDto();
					dto.setContentId(rs.getInt("content_id"));
					dto.setTemplateId(rs.getInt("template_id"));
					dto.setGroupId(rs.getInt("group_id"));
					dto.setContentName(rs.getString("content_name"));
					dto.setContentValue(rs.getString("fld_value"));
					dto.setContentType(rs.getInt("content_type"));
					dto.setAlign(rs.getString("align"));
					dto.setViewOrder(rs.getInt("view_order"));
					return dto;
				});

		return buildContentHtml(contents);
	}

	private String buildContentHtml(List<TemplateContentDto> contents) {
		StringBuilder htmlBuilder = new StringBuilder();
		htmlBuilder.append("<table width='100%' border='0' cellpadding='1'>");

		for (TemplateContentDto content : contents) {
			String val = processContentValue(content);

			htmlBuilder.append("<tr>")
					.append("<td colspan='2' align='left' style='width:30%;' valign='top' class='style4'>")
					.append("<strong>").append(content.getContentName()).append("</strong>").append("</td></tr>")
					.append("<tr>")
					.append("<td colspan='2' align='left' style='width:70%;' class='style4' valign='top'>").append(val)
					.append("</td></tr>");
		}

		htmlBuilder.append("</table>");
		return htmlBuilder.toString();
	}

	@SuppressWarnings("static-access")
	private String processContentValue(TemplateContentDto content) {
		if (content.getContentValue() == null) {
			return "";
		}

		switch (content.getContentType()) {
		case 10: // Type 10
			String[] parts10 = content.getContentValue().split("@");
			return parts10.length > 1 ? parts10[0] + "   " + parts10[1] : content.getContentValue();

		case 12: // Type 12
			String[] parts12 = content.getContentValue().split("@");
			return parts12.length > 1 ? parts12[1] : content.getContentValue();

		case 13: // Type 13
			String[] parts13 = content.getContentValue().split("~");
			return parts13.length > 1 ? parts13[1] : content.getContentValue();

		case 7: // Investigation type 1
		case 8: // Investigation type 2
			return getInvestigationDetails(content.getContentValue());

		case 2: // Boolean type
			return "on".equalsIgnoreCase(content.getContentValue()) ? "Yes" : "No";

		case 9: // Text with newlines
			 return this.replace_car(content.getContentValue().replace("\r\n",""));
			 

		default: // Default case
			return content.getContentValue().replace("\r\n", "<br/>");
		}
	}

	private String getInvestigationDetails(String invStr) {
		if (invStr == null || invStr.isEmpty()) {
			return "";
		}

		String[] items = invStr.split("\\|");
		if (items.length == 0) {
			return "";
		}

		StringBuilder htmlBuilder = new StringBuilder();
		htmlBuilder.append("<table class=\"style4\" width=\"100%\" style=\"border-collapse: collapse;\" border=\"1\">")
				.append("<tr>").append("<td align=\"center\" valign=\"top\" style=\"width:40%;\">Date</td>")
				.append("<td align=\"center\" valign=\"top\" style=\"width:40%;\">Investigation</td>")
				.append("<td align=\"center\" valign=\"top\" style=\"width:40%;\">Result</td>").append("</tr>");

		for (String item : items) {
			String[] parts = item.split("\\~");
			if (parts.length >= 3) {
				htmlBuilder.append("<tr>").append("<td style=\"width:40%;font-size: 12px;\" align=\"center\">")
						.append(parts[0]).append("</td>")
						.append("<td style=\"width:40%; font-size: 12px;\" align=\"center\">").append(parts[1])
						.append("</td>").append("<td style=\"width:40%; font-size: 12px;\" align=\"center\">")
						.append(parts[2]).append("</td>").append("</tr>");
			}
		}

		htmlBuilder.append("</table>");
		return htmlBuilder.toString();
	}

	@SuppressWarnings("deprecation")
	private String getExtraDetailContent(int flagPrintOp, int hospitalId, String regNo, String admissionId, int groupId,
			int templateId, String align) {

		String query;

		if (flagPrintOp == 0) {
			query = "SELECT t1.align, t1.view_order, t1.template_id, t1.group_id, t1.content_id, "
					+ "t1.content_type, t1.content_name AS mas_content_name, COALESCE(t2.fld_value,'') AS fld_value, "
					+ "COALESCE(t2.caption_name,'') AS content_name " + "FROM ("
					+ "   SELECT align, view_order, template_id, group_id, content_id, content_name, content_type "
					+ "   FROM config.template_content " + "   WHERE template_id = " + templateId + "   AND group_id = "
					+ groupId + "   AND align = '" + align + "' " + "   AND content_type NOT IN (4,5,6,7,8,9) "
					+ "   AND content_name NOT LIKE 'Discharge Date' "
					+ "   AND content_name NOT LIKE 'Discharge Time' " + "   AND is_print = 'Y'" + ") t1 "
					+ "LEFT JOIN (" + "   SELECT fld_value, "
					+ "   to_number(split_part(temp_grp_cont_id,'_',1),'999') AS template_id, "
					+ "   to_number(split_part(temp_grp_cont_id,'_',2),'999') AS group_id, "
					+ "   to_number(split_part(temp_grp_cont_id,'_',3),'999') AS content_id, " + "   caption_name "
					+ "   FROM ipd_patient_discharge_verify_extra " + "   WHERE reg_no = '" + regNo + "' "
					+ "   AND ipd_admission_id = '" + admissionId + "' "
					+ "   AND caption_name NOT LIKE 'Discharge Date' " + "   AND caption_name NOT LIKE 'Discharge Time'"
					+ ") t2 "
					+ "ON t1.template_id = t2.template_id AND t1.group_id = t2.group_id AND t1.content_id = t2.content_id "
					+ "ORDER BY t1.group_id, t1.align, t1.view_order";
		} else {
			query = "SELECT string_agg(fld_value, 'Description-') AS fld_value, "
					+ "t3.align, t3.view_order, t3.template_id, t3.group_id, t3.content_id, "
					+ "t3.content_type, t3.content_name " + "FROM ("
					+ "   SELECT t1.align, t1.view_order, t1.template_id, t1.group_id, t1.content_id, "
					+ "   t1.content_type, t1.content_name, COALESCE(t2.fld_value,'') AS fld_value " + "   FROM ("
					+ "       SELECT align, view_order, template_id, group_id, content_id, content_name, content_type "
					+ "       FROM config.template_content " + "       WHERE template_id = " + templateId
					+ "       AND group_id = " + groupId + "       AND align = '" + align + "' "
					+ "       AND content_name NOT LIKE 'Discharge Date' "
					+ "       AND content_name NOT LIKE 'Discharge Time' " + "       AND is_print = 'Y'" + "   ) t1 "
					+ "   LEFT JOIN (" + "       SELECT fld_value, "
					+ "       to_number(split_part(temp_grp_cont_id,'_',1),'999') AS template_id, "
					+ "       to_number(split_part(temp_grp_cont_id,'_',2),'999') AS group_id, "
					+ "       to_number(split_part(temp_grp_cont_id,'_',3),'999') AS content_id, "
					+ "       caption_name " + "       FROM ipd_patient_discharge_verify_extra "
					+ "       WHERE reg_no = '" + regNo + "' " + "       AND ipd_admission_id = '" + admissionId + "' "
					+ "       AND caption_name NOT LIKE 'Discharge Date' "
					+ "       AND caption_name NOT LIKE 'Discharge Time'" + "   ) t2 "
					+ "   ON t1.template_id = t2.template_id AND t1.group_id = t2.group_id AND t1.content_id = t2.content_id"
					+ ") t3 " + "GROUP BY t3.align, t3.view_order, t3.template_id, t3.group_id, t3.content_id, "
					+ "t3.content_type, t3.content_name " + "ORDER BY t3.group_id, t3.align, t3.view_order";
		}

		try {
			List<TemplateContentDto> contents = jdbcTemplate.query(query, (rs, rowNum) -> {
				TemplateContentDto dto = new TemplateContentDto();
				dto.setContentId(rs.getInt("content_id"));
				dto.setTemplateId(rs.getInt("template_id"));
				dto.setGroupId(rs.getInt("group_id"));
				dto.setContentName(flagPrintOp == 0 ? rs.getString("mas_content_name") : rs.getString("content_name"));
				dto.setContentValue(rs.getString("fld_value"));
				dto.setContentType(rs.getInt("content_type"));
				dto.setAlign(rs.getString("align"));
				dto.setViewOrder(rs.getInt("view_order"));
				return dto;
			});

			return buildContentHtml(contents);

		} catch (DataAccessException e) {
			throw new RuntimeException("Failed to retrieve extra detail content for templateId: " + templateId
					+ ", groupId: " + groupId + ", Error: " + e.getMessage(), e);
		}
	}
	
	

	
	public static String replace_car(String inchar) {
	      if (inchar == null) {
	         return null;
	      } else {
	         String message = inchar.replace('^', ' ');
	         return message;
	      }
	   }

}
