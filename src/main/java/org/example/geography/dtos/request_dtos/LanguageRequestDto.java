package org.example.geography.dtos.request_dtos;

public record LanguageDto (
   String name,
   Long languageBranchId,
   Integer numberOfSpeakers
) {}
