package io.legado.web

import io.legado.web.webview.isMobileUserAgent
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/** 远程浏览器打开时的版式：按用户浏览器的 User-Agent */
class RemoteBrowserViewTest {
    @Test
    fun `phone user agents use the mobile view`() {
        assertTrue(isMobileUserAgent("Mozilla/5.0 (Linux; Android 15; Pixel 9) AppleWebKit/537.36 Chrome/140.0 Mobile Safari/537.36"))
        assertTrue(isMobileUserAgent("Mozilla/5.0 (iPhone; CPU iPhone OS 18_0 like Mac OS X) AppleWebKit/605.1.15"))
    }

    @Test
    fun `desktop or missing user agents use the desktop view`() {
        assertFalse(isMobileUserAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 Chrome/140.0 Safari/537.36"))
        assertFalse(isMobileUserAgent(null))
    }
}
