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
    }

}
