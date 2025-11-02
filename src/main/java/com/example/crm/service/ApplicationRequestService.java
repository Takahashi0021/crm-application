package com.example.crm.service;

import com.example.crm.entity.ApplicationRequest;
import com.example.crm.entity.Operator;
import com.example.crm.repository.ApplicationRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationRequestService {
    private final ApplicationRequestRepository requestRepository;

    public List<ApplicationRequest> getAllRequests() {
        return requestRepository.findAll();
    }

    public List<ApplicationRequest> getNewRequests() {
        return requestRepository.findByHandledFalse();
    }

    public List<ApplicationRequest> getProcessedRequests() {
        return requestRepository.findByHandledTrue();
    }

    public ApplicationRequest getRequestById(Long id) {
        return requestRepository.findById(id).orElse(null);
    }

    public ApplicationRequest saveRequest(ApplicationRequest request) {
        return requestRepository.save(request);
    }

    public void deleteRequest(Long id) {
        requestRepository.deleteById(id);
    }

    public ApplicationRequest handleRequest(Long id, List<Operator> operators) {
        ApplicationRequest request = getRequestById(id);
        if (request != null) {
            request.setHandled(true);
            request.getOperators().addAll(operators);
            return requestRepository.save(request);
        }
        return null;
    }
}