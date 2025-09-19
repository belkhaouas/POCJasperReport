package com.pocJasperReport;

import com.pocJasperReport.dto.Student;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.base.JRBaseTextField;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SpringBootApplication
@ComponentScan("com.pocJasperReport.*")
public class PocJasperReportApplication {

    public static void main(String[] args) {
        SpringApplication.run(PocJasperReportApplication.class, args);

        try{
            String filePath = "D:\\Bachmann\\POC\\PocJasperReport\\src\\main\\resources\\FirstReport.jrxml";
            String generatedFilePath = "D:\\Bachmann\\POC\\PocJasperReport\\src\\main\\resources\\generatedReport\\firstReport.pdf";

            //to use to compile jasper report file
            // use map for parameter ( string for key & object for the value )
            Map<String ,Object> parameters = new HashMap<String,Object>();
            parameters.put("studentName","Sarra");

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
            // Set field properties
            JRBaseTextField textField = (JRBaseTextField) report.getTitle().getElementByKey("studentName");
            textField.setForecolor(Color.RED);
            //You can play with other element properties

            //2/ Fill the data
            JasperPrint print = JasperFillManager.fillReport(report, parameters, dataSource);
            //3/ Export the report to particular format
            JasperExportManager.exportReportToPdfFile(print, generatedFilePath);

            System.out.println("Report generated successfully");
        }
        catch(Exception e){
            e.printStackTrace();
            //System.out.println("Exception while creating report! "+ e.getMessage());
        }*/
    }

}
