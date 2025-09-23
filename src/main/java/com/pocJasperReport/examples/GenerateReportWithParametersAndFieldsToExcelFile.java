package com.pocJasperReport.examples;


import com.pocJasperReport.dto.Student;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimpleXlsxReportConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.util.ResourceUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@ComponentScan("com.pocJasperReport.*")
public class GenerateReportWithParametersAndFieldsToExcelFile {

    public static void main(String[] args) {

        try{
            String filePath = ResourceUtils.getFile("classpath:templates/ReportWithParametersAndFieldsToExcelFile.jrxml").getAbsolutePath();

            //Set up the destination location
            String exportedFilePath = "";

            int index = filePath.indexOf("target\\classes\\");
            if (index != -1) {
                exportedFilePath = filePath.substring(0, index + "target\\classes\\".length());
            }
            exportedFilePath = exportedFilePath + "reports\\ReportWithParametersAndFieldsToExcelFile.xls";

            // use map for parameter ( string for key & object for the value )
            Map<String ,Object> parameters = new HashMap<String,Object>();
            parameters.put("studentName","Sarra");

            // Use JRBeanCollectionDataSource to send fields to the report
            Student student1 = new Student(1L, "Sarra", "Belkhaouas", "Street 1",
                    "city 1");
            Student student2 = new Student(2L, "Sourabh", "Mane", "Street 2",
                    "city 2");

            List<Student> list = new ArrayList<Student>();
            list.add(student1);
            list.add(student2);

            //JRBeanCollectionDataSource is the object used to pass a list to jasper report
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(list);
            //Build & export report in PDF format
            //1/Compile the jrxml file to using the class JasperCompileManager(filePath);
            JasperReport report = JasperCompileManager.compileReport(filePath);
            //2/ Fill the data
            JasperPrint print = JasperFillManager.fillReport(report, parameters,dataSource);
            //3/ Export the report to xls format
            JRXlsxExporter exporter = new JRXlsxExporter();
            exporter.setExporterInput(new SimpleExporterInput(print));
            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(exportedFilePath));
/*
            SimpleXlsxReportConfiguration config = new SimpleXlsxReportConfiguration();
            config.setOnePagePerSheet(false);    // typical Excel layout
            config.setDetectCellType(true);       // better formatting
            config.setCollapseRowSpan(false);
            exporter.setConfiguration(config);*/

            exporter.exportReport();

            System.out.println("Report generated successfully");
        }
        catch(Exception e){
            System.out.println("Exception while creating report! "+ e.getMessage());
        }
    }

}
