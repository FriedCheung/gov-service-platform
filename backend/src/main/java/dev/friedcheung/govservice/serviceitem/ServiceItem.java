package dev.friedcheung.govservice.serviceitem;
public record ServiceItem(Long id, String code, String name, String department, String description, String requiredMaterials, Integer processingDays, Boolean enabled) {}
