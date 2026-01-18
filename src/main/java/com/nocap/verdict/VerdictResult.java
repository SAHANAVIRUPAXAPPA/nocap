package com.nocap.verdict;

public record VerdictResult(
        VerdictType verdict,
        int dealTruthScore,
        int reviewTrustScore,
        String explanation
) {}
