package com.utsuk.ems.controller;

import com.utsuk.ems.dto.LeaveApplyRequest;
import com.utsuk.ems.entity.LeaveRequest;
import com.utsuk.ems.entity.LeaveStatus;
import com.utsuk.ems.service.LeaveService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class LeaveController {

    private final LeaveService leaveService;

    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    // ✅ Apply leave (clean URL)
    @PostMapping("/employees/{employeeId}/leaves")
    public LeaveRequest applyLeave(
            @PathVariable Long employeeId,
            @Valid @RequestBody LeaveApplyRequest request
    ) {
        return leaveService.applyLeave(employeeId, request);
    }

    // ✅ View employee leaves
    @GetMapping("/employees/{employeeId}/leaves")
    public List<LeaveRequest> getEmployeeLeaves(@PathVariable Long employeeId) {
        return leaveService.getEmployeeLeaves(employeeId);
    }

    // ✅ Approve/Reject leave (ADMIN only via security)
    @PutMapping("/leaves/{id}/status")
    public LeaveRequest updateStatus(
            @PathVariable Long id,
            @RequestParam LeaveStatus status
    ) {
        return leaveService.updateLeaveStatus(id, status);
    }
}
