//package com.example.Van.Mitra.Service;
//
//import com.example.Van.Mitra.Repository.ReportRepository;
//import com.example.Van.Mitra.Repository.UserRepository;
//import com.example.Van.Mitra.entity.Report;
//import com.example.Van.Mitra.entity.User;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class ReportService {
//
//    private final ReportRepository reportRepository;
//    private final UserRepository userRepository;
//
//    public Report createReport(Long userId, Report report) {
//
//        User user = userRepository.findById(userId)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//       // Sets the foreign key (user_id) in the report table
//        report.setUser(user);
//        return reportRepository.save(report);
//    }
//
//    public List<Report> getReportsByUserId(Long userId) {
//        return reportRepository.findByUserId(userId);
//    }
//}
