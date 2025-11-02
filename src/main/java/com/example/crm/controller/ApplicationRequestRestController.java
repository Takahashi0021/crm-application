package com.example.crm.controller;

import com.example.crm.entity.ApplicationRequest;
import com.example.crm.service.ApplicationRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
@RequiredArgsConstructor
public class ApplicationRequestRestController {
    private final ApplicationRequestService requestService;

    @GetMapping
    public List<ApplicationRequest> getAllRequests() {
        return requestService.getAllRequests();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApplicationRequest> getRequestById(@PathVariable Long id) {
        ApplicationRequest request = requestService.getRequestById(id);
        return request != null ? ResponseEntity.ok(request) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ApplicationRequest createRequest(@RequestBody ApplicationRequest request) {
        return requestService.saveRequest(request);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApplicationRequest> updateRequest(@PathVariable Long id,
                                                            @RequestBody ApplicationRequest requestDetails) {
        ApplicationRequest request = requestService.getRequestById(id);
        if (request != null) {
            request.setUserName(requestDetails.getUserName());
            request.setCommentary(requestDetails.getCommentary());
            request.setPhone(requestDetails.getPhone());
            request.setHandled(requestDetails.isHandled());
            return ResponseEntity.ok(requestService.saveRequest(request));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRequest(@PathVariable Long id) {
        requestService.deleteRequest(id);
        return ResponseEntity.ok().build();
    }
}