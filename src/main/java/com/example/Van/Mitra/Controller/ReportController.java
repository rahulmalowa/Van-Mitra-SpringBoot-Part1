//package com.example.Van.Mitra.Controller;
//
//
//import com.example.Van.Mitra.Service.ReportService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.*;
//
//import com.example.Van.Mitra.entity.Report;
//
//
//import java.util.List;
//
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/reports")
//public class ReportController {
//
//    private final ReportService reportService;
//
//    @PostMapping("/{userId}")
//    public Report createReport(@PathVariable Long userId,
//                               @RequestBody Report report) {
//        return reportService.createReport(userId, report);
//    }
//
//    @GetMapping("/user/{userId}")
//    public List<Report> getReportsByUserId(@PathVariable Long userId) {
//        return reportService.getReportsByUserId(userId);
//    }
//}
