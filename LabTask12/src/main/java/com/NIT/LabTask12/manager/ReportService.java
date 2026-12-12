package com.NIT.LabTask12.manager;

import com.NIT.LabTask12.service.ReportGenerator;
import com.NIT.LabTask12.validation.BeanValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class ReportService {

    private ReportGenerator reportGenerator;

    @Autowired
    @Qualifier("excelReportGenerator")
    public void setReportGenerator(ReportGenerator reportGenerator) {
        this.reportGenerator = BeanValidator.requireNonNull(reportGenerator, "reportGenerator");
    }

    public String generate() {
        return BeanValidator.requireNonNull(reportGenerator, "reportGenerator").generateReport();
    }
}
