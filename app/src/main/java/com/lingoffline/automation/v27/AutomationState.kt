package com.lingoffline.automation.v27

object AutomationState {
    @Volatile
    var autoExecutionEnabled: Boolean = false

    @Volatile
    var statusText: String = "idle"

    @Volatile
    var lastDetectorSummary: String = "belum ada frame"
}
