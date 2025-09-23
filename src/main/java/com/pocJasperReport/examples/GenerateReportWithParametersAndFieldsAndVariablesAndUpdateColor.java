package com.pocJasperReport.examples;


import com.pocJasperReport.dto.Student;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.base.JRBaseTextField;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.type.HorizontalTextAlignEnum;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.util.ResourceUtils;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@ComponentScan("com.pocJasperReport.*")
public class GenerateReportWithParametersAndFieldsAndVariablesAndUpdateColor {

    public static void main(String[] args) {

        try{
            String filePath = ResourceUtils.getFile("classpath:templates/ReportWithParametersAndFieldsAndVariablesAndUpdateColor.jrxml").getAbsolutePath();

            //Set up the destination location
            String exportedFilePath = "";

            int index = filePath.indexOf("target\\classes\\");
            if (index != -1) {
                exportedFilePath = filePath.substring(0, index + "target\\classes\\".length());
            }
            exportedFilePath = exportedFilePath + "reports\\ReportWithParametersAndFieldsAndVariablesAndUpdateColor.pdf";

            // use map for parameter ( string for key & object for the value )
            Map<String ,Object> parameters = new HashMap<String,Object>();
            parameters.put("studentName","Sarra");

            // Use JRBeanCollectionDataSource to send fields to the report
            Student student1 = new Student(1L, "Sarra", "Belkhaouas", "Street 1",
                    "city 1", 10.5);
            Student student2 = new Student(2L, "Sourabh", "Mane", "Street 2",
                    "city 2", 15.7);

            List<Student> list = new ArrayList<Student>();
            list.add(student1);
            list.add(student2);

            //JRBeanCollectionDataSource is the object used to pass a list to jasper report
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(list);
            //Build & export report in PDF format
            //1/Compile the jrxml file to using the class JasperCompileManager(filePath);
            JasperReport report = JasperCompileManager.compileReport(filePath);

            // Set fields properties
            JRBaseTextField name = (JRBaseTextField) report.getPageHeader().getElementByKey("name");
            name.setForecolor(Color.red);

            JRBaseTextField sum = (JRBaseTextField) report.getColumnFooter().getElementByKey("sum");
            sum.setForecolor(Color.blue);
            sum.setHorizontalTextAlign(HorizontalTextAlignEnum.LEFT);
            //You can play with other element properties

            //2/ Fill the data
            JasperPrint print = JasperFillManager.fillReport(report, parameters,dataSource);
            //3/ Export the report to particular format
            JasperExportManager.exportReportToPdfFile(print, exportedFilePath);

            System.out.println("Report generated successfully");
        }
        catch(Exception e){
            System.out.println("Exception while creating report! "+ e.getMessage());
        }
    }

}
