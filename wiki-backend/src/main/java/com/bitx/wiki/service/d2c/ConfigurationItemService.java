package com.bitx.wiki.service.d2c;

import com.bitx.wiki.model.business.d2c.ConfigurationItem;
import com.bitx.wiki.model.business.enums.ConfigurationItemStatus;
import com.bitx.wiki.repository.d2c.ConfigurationItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
@Transactional
public class ConfigurationItemService {

    private final ConfigurationItemRepository configurationItemRepository;

    public ConfigurationItemService(ConfigurationItemRepository configurationItemRepository) {
        this.configurationItemRepository = configurationItemRepository;
    }

    public List<ConfigurationItem> getAll(String workspaceId) {
        return configurationItemRepository.findByWorkspaceId(workspaceId);
    }

    public Optional<ConfigurationItem> getById(String workspaceId, String id) {
        return configurationItemRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    public List<ConfigurationItem> getByStatus(String workspaceId, ConfigurationItemStatus status) {
        return configurationItemRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    public List<ConfigurationItem> getByCiType(String workspaceId, String ciType) {
        return configurationItemRepository.findByWorkspaceIdAndCiType(workspaceId, ciType);
    }

    public List<ConfigurationItem> search(String workspaceId, String query) {
        return configurationItemRepository.searchByQuery(workspaceId, query);
    }

    public ConfigurationItem create(String workspaceId, ConfigurationItem ci) {
        ci.setId(generateId());
        ci.setCiNumber(generateCiNumber());
        ci.setWorkspaceId(workspaceId);
        ci.setCreatedAt(LocalDateTime.now());
        ci.setUpdatedAt(LocalDateTime.now());
        if (ci.getStatus() == null) ci.setStatus(ConfigurationItemStatus.PLANNED);
        return configurationItemRepository.save(ci);
    }

    public Optional<ConfigurationItem> update(String workspaceId, String id, ConfigurationItem updates) {
        return configurationItemRepository.findByWorkspaceIdAndId(workspaceId, id).map(existing -> {
            if (updates.getName() != null) existing.setName(updates.getName());
            if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
            if (updates.getStatus() != null) existing.setStatus(updates.getStatus());
            if (updates.getCiType() != null) existing.setCiType(updates.getCiType());
            if (updates.getCiClass() != null) existing.setCiClass(updates.getCiClass());
            if (updates.getManufacturer() != null) existing.setManufacturer(updates.getManufacturer());
            if (updates.getModel() != null) existing.setModel(updates.getModel());
            if (updates.getVersion() != null) existing.setVersion(updates.getVersion());
            if (updates.getLocation() != null) existing.setLocation(updates.getLocation());
            if (updates.getEnvironment() != null) existing.setEnvironment(updates.getEnvironment());
            if (updates.getOwner() != null) existing.setOwner(updates.getOwner());
            if (updates.getCriticality() != null) existing.setCriticality(updates.getCriticality());
            if (updates.getTags() != null) existing.setTags(updates.getTags());
            existing.setUpdatedAt(LocalDateTime.now());
            existing.setUpdatedBy(updates.getUpdatedBy());
            return configurationItemRepository.save(existing);
        });
    }

    public boolean delete(String workspaceId, String id) {
        if (configurationItemRepository.findByWorkspaceIdAndId(workspaceId, id).isPresent()) {
            configurationItemRepository.deleteByWorkspaceIdAndId(workspaceId, id);
            return true;
        }
        return false;
    }

    public Map<String, Object> getStatistics(String workspaceId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", configurationItemRepository.countByWorkspaceId(workspaceId));
        for (ConfigurationItemStatus status : ConfigurationItemStatus.values()) {
            stats.put(status.name().toLowerCase(), configurationItemRepository.countByWorkspaceIdAndStatus(workspaceId, status));
        }
        return stats;
    }

    private String generateId() {
        return "CI-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private String generateCiNumber() {
        return "CI" + System.currentTimeMillis();
    }
}
