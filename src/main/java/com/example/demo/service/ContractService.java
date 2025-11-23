package com.example.demo.service;

import com.example.demo.model.Contract;
import com.example.demo.repository.ContractRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContractService {
    private final ContractRepository contractRepository;

    public ContractService(ContractRepository contractRepository) {
        this.contractRepository = contractRepository;
    }

    public List<Contract> getAllContracts() {
        return contractRepository.findAll();
    }

    public Optional<Contract> getContractById(Long id) {
        return contractRepository.findById(id);
    }

    public Contract createContract(Contract contract) {
        return contractRepository.save(contract);
    }

    public Contract updateContract(Long id, Contract updatedContract) {
        return contractRepository.findById(id)
                .map(contract -> {
                    contract.setContractName(updatedContract.getContractName());
                    contract.setClient(updatedContract.getClient());
                    contract.setAmount(updatedContract.getAmount());
                    return contractRepository.save(contract);
                })
                .orElse(null);
    }

    public void deleteContract(Long id) {
        contractRepository.deleteById(id);
    }
}
