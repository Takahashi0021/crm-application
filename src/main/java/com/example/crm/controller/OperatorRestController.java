package com.example.crm.controller;

import com.example.crm.entity.ApplicationRequest;
import com.example.crm.entity.Operator;
import com.example.crm.service.ApplicationRequestService;
import com.example.crm.service.OperatorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/operators")
@RequiredArgsConstructor
public class OperatorRestController {
    private final OperatorService operatorService;
    private final ApplicationRequestService requestService;

    @GetMapping
    public List<Operator> getAllOperators() {
        return operatorService.getAllOperators();
    }

    @PostMapping
    public Operator createOperator(@RequestBody Operator operator) {
        return operatorService.saveOperator(operator);
    }

    @PutMapping("/{operatorId}/assign/{requestId}")
    public ResponseEntity<ApplicationRequest> assignOperator(@PathVariable Long operatorId,
                                                             @PathVariable Long requestId) {
        Operator operator = operatorService.getOperatorById(operatorId);
        ApplicationRequest request = requestService.getRequestById(requestId);

        if (operator != null && request != null) {
            request.getOperators().add(operator);
            request.setHandled(true);
            return ResponseEntity.ok(requestService.saveRequest(request));
        }
        return ResponseEntity.notFound().build();
    }
}