package com.utsuk.ems.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.utsuk.ems.dto.LeaveApplyRequest;
import com.utsuk.ems.entity.Employee;
import com.utsuk.ems.entity.LeaveRequest;
import com.utsuk.ems.entity.LeaveStatus;
import com.utsuk.ems.repository.EmployeeRepository;
import com.utsuk.ems.repository.LeaveRequestRepository;

@Service
public class LeaveService {

    private final LeaveRequestRepository leaveRepository;
    private final EmployeeRepository employeeRepository;
    private final NotificationProducer notificationProducer;

    public LeaveService(LeaveRequestRepository leaveRepository,
                        EmployeeRepository employeeRepository,
                        NotificationProducer notificationProducer) {
        this.leaveRepository = leaveRepository;
        this.employeeRepository = employeeRepository;
        this.notificationProducer = notificationProducer;
    }

    //Apply leave using DTO
    public LeaveRequest applyLeave(Long employeeId, LeaveApplyRequest req) {

        Employee employee = employeeRepository.findById(employeeId)
        		.orElseThrow(() -> new com.utsuk.ems.exception.ResourceNotFoundException("Employee not found"));


        //Date validation
        if (req.getEndDate().isBefore(req.getStartDate())) {
        	throw new IllegalArgumentException("endDate cannot be before startDate");

        }

        LeaveRequest leave = new LeaveRequest();
        leave.setEmployee(employee);
        leave.setStartDate(req.getStartDate());
        leave.setEndDate(req.getEndDate());
        leave.setReason(req.getReason());

        // ✅ Always set default status
        leave.setStatus(LeaveStatus.PENDING);

        return leaveRepository.save(leave);
    }

    public LeaveRequest updateLeaveStatus(Long leaveId, LeaveStatus status) {

        LeaveRequest leave = leaveRepository.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setStatus(status);

        LeaveRequest updated = leaveRepository.save(leave);

        // ✅ RabbitMQ message
        String message =
                "Leave Status Updated\n" +
                "Employee: " + updated.getEmployee().getFullName() +
                "\nLeave ID: " + updated.getId() +
                "\nFrom: " + updated.getStartDate() +
                "\nTo: " + updated.getEndDate() +
                "\nStatus: " + updated.getStatus();

        notificationProducer.sendNotification(message);

        return updated;
    }

    public List<LeaveRequest> getEmployeeLeaves(Long employeeId) {
        return leaveRepository.findByEmployeeId(employeeId);
    }
}
