package com.selfwise.controller;

import com.selfwise.model.Issue;
import com.selfwise.service.BookService;
import com.selfwise.service.IssueService;
import com.selfwise.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class DashboardController {

    @Autowired
    private BookService bookService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private IssueService issueService;

    @GetMapping("/")
    public String dashboard(Model model) {

        // Dashboard counts
        model.addAttribute("totalBooks", bookService.getAllBooks().size());
        model.addAttribute("availableBooks", bookService.getAvailableBooks().size());
        model.addAttribute("totalStudents", studentService.getAllStudents().size());
        model.addAttribute("activeIssues", issueService.findIssuesByStatus(com.selfwise.model.Issue.IssueStatus.ISSUED).size());
        model.addAttribute("overdueBooks", issueService.findOverdueIssues().size());

        // Recent issues - sorted by issueDate descending, limit 5
        List<Issue> recentIssues = issueService.getAllIssues()
                .stream()
                .sorted(Comparator.comparing(Issue::getIssueDate).reversed())
                .limit(5)
                .collect(Collectors.toList());

        model.addAttribute("recentIssues", recentIssues);

        return "dashboard"; // your Thymeleaf template name
    }
}
