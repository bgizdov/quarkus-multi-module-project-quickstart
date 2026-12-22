package com.github.bgizdov.multimodule.exeptions;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record Error(int status, String code, String message) {}
