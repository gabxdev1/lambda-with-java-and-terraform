package br.com.gabxdev.runtime;

public record Context(String requestId, long deadlineMs, String invokedArn, String traceId) {
}

