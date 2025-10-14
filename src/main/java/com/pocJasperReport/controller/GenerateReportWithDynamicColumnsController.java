package com.pocJasperReport.controller;

import com.pocJasperReport.dto.Student;
import com.pocJasperReport.dto.Subject;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
@RequestMapping("/api/table")
public class GenerateReportWithDynamicColumnsController {

	@GetMapping("/report")
	public ResponseEntity<byte[]> getReport() {

		try {
			String filePath = ResourceUtils.getFile("classpath:templates/ReportWithDynamicColumn.jrxml").getAbsolutePath();

			Subject subject1 = new Subject("Java", 80);
			Subject subject2 = new Subject("Angular", 70);
			Subject subject3 = new Subject("React", 50);
			Subject subject4 = new Subject("MongoDB", 40);
			Subject subject5 = new Subject("SQL", 60);
			
			List<Subject> list = new ArrayList<Subject>();
			list.add(subject1);
			list.add(subject2);
			list.add(subject3);
			list.add(subject4);
			list.add(subject5);
			
			JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(list);

			JRBeanCollectionDataSource chartDataSource =  new JRBeanCollectionDataSource(list);
			
			Map<String, Object> parameters = new HashMap<String, Object>();
			parameters.put("tableData", dataSource);
			parameters.put("display", true);
			parameters.put("subReport", getSubReport());
			parameters.put("subDataSource", getSubDataSource());

			JasperReport report = JasperCompileManager.compileReport(filePath);
			// Set field properties

			JasperPrint print = JasperFillManager.fillReport(report, parameters, chartDataSource);

			byte[] byteArray = JasperExportManager.exportReportToPdf(print);

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_PDF);
			headers.setContentDispositionFormData("filename", "ReportWithDynamicColumn.pdf");

			return new ResponseEntity<byte[]>(byteArray, headers, HttpStatus.OK);

		} catch(Exception e) {
			System.out.println("Exception while creating report"+ e.getMessage());
			return new ResponseEntity<byte[]>(HttpStatus.INTERNAL_SERVER_ERROR);

		}
		
	}

	public static JasperReport getSubReport () {

		JasperReport report;
		try {
			String filePath = ResourceUtils.getFile("classpath:templates/SubReportColumn.jrxml").getAbsolutePath();
			report = JasperCompileManager.compileReport(filePath);
			return report;
		} catch (Exception e) {
			return null;
		}
	}

	public static JRBeanCollectionDataSource getSubDataSource () {
		Student student1 = new Student(3L, "Imed", "Ben Yahia", "Street 3",
				"city 3");
		Student student2 = new Student(4L, "Aloui", "Khalil", "Street 4",
				"city 4");

		List<Student> list = new ArrayList<Student>();
		list.add(student1);
		list.add(student2);

		JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(list);
		return dataSource;
	}

}
