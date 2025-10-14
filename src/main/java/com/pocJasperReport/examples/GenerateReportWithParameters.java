package com.pocJasperReport.examples;


import net.sf.jasperreports.engine.*;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.util.ResourceUtils;


import java.util.HashMap;
import java.util.Map;


@ComponentScan("com.pocJasperReport.*")
public class GenerateReportWithParameters {

    public static void main(String[] args) {

        try{
            String filePath = ResourceUtils.getFile("classpath:templates/ReportWithParameters.jrxml").getAbsolutePath();

            //Set up the destination location
            String exportedFilePath = "";

            int index = filePath.indexOf("target\\classes\\");
            if (index != -1) {
                exportedFilePath = filePath.substring(0, index + "target\\classes\\".length());
            }
            exportedFilePath = exportedFilePath + "reports\\ReportWithParameters.pdf";

            // use map for parameter ( string for key & object for the value )
            Map<String ,Object> parameters = new HashMap<String,Object>();
            parameters.put("studentName","Sarra");
            parameters.put("lastName","Belkhaouas");

            //Build & export report in PDF format
            //1/Compile the jrxml file to using the class JasperCompileManager(filePath);
            JasperReport report = JasperCompileManager.compileReport(filePath);
            //2/ Fill the data
            JasperPrint print = JasperFillManager.fillReport(report, parameters,new JREmptyDataSource());
            //3/ Export the report to particular format
            JasperExportManager.exportReportToPdfFile(print, exportedFilePath);

            System.out.println("Report generated successfully");
        }
        catch(Exception e){
            System.out.println("Exception while creating report! "+ e.getMessage());
        }
    }

}
