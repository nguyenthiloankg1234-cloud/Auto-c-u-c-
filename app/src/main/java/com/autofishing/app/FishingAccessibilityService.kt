package com.autofishing.app

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

/**
 * Service nền ban đầu.
 * Chưa tự nhận diện cá cắn câu hoặc tự chạm màn hình.
 * Phần xử lý sẽ được bổ sung sau khi xác định giao diện game mục tiêu.
 */
class FishingAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // TODO: Add safe, game-specific state handling.
    }

    override fun onInterrupt() {
        // No ongoing operation to interrupt in the starter version.
    }
}
