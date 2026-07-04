package com.quickserve.backend.service;

import com.quickserve.backend.entity.Provider;
import com.quickserve.backend.repository.ProviderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProviderService {

    @Autowired
    private ProviderRepository providerRepository;

    public Provider addProvider(Provider provider) {
        provider.setVerified(false);

        if (provider.getRating() == null) {
            provider.setRating(0.0);
        }

        if (provider.getCompletedJobs() == null) {
            provider.setCompletedJobs(0);
        }

        return providerRepository.save(provider);
    }

    public List<Provider> getAllProviders() {
        return providerRepository.findAll();
    }

    public Provider getProviderById(Long id) {
        return providerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Provider not found"));
    }

    public Provider updateProvider(Long id, Provider providerDetails) {

        Provider provider = getProviderById(id);

        provider.setBusinessName(providerDetails.getBusinessName());
        provider.setExperience(providerDetails.getExperience());
        provider.setDescription(providerDetails.getDescription());
        provider.setAvailability(providerDetails.getAvailability());
        provider.setAddress(providerDetails.getAddress());
        provider.setProfileImage(providerDetails.getProfileImage());

        return providerRepository.save(provider);
    }
}