package com.github.bgizdov.multimodule.exeptions;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record ErrorResponse(Error error) {}
