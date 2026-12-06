package com.awesomeqa.utils;

import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ITestResult;
import org.testng.SkipException;

/**
 * Marks documented defects as skipped in the default suite so they remain visible in reports with their
 * BUG-ID instead of disappearing behind a group exclusion. The full suite does not register this listener,
 * so the same tests still execute there for defect triage.
 */
public class KnownDefectSkipListener implements IInvokedMethodListener {

    @Override
    public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {
        if (!method.isTestMethod()) {
            return;
        }

        for (String group : method.getTestMethod().getGroups()) {
            if ("known-defect".equals(group)) {
                String description = method.getTestMethod().getDescription();
                String reason = description == null || description.isBlank()
                        ? "documented defect"
                        : description;
                throw new SkipException("Known defect: " + reason);
            }
        }
    }
}
