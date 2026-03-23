package io.sentry.transport

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertSame
import kotlin.test.assertTrue

class TransportResultTest {

  @Test
  fun `success returns result with isSuccess true`() {
    val result = TransportResult.success()
    assertTrue(result.isSuccess)
  }

  @Test
  fun `success returns singleton instance`() {
    val first = TransportResult.success()
    val second = TransportResult.success()
    assertSame(first, second)
  }

  @Test
  fun `success returns responseCode of negative one`() {
    val result = TransportResult.success()
    assertEquals(-1, result.responseCode)
  }

  @Test
  fun `error with status code returns result with isSuccess false`() {
    val result = TransportResult.error(500)
    assertFalse(result.isSuccess)
  }

  @Test
  fun `error with status code returns the given response code`() {
    val result = TransportResult.error(429)
    assertEquals(429, result.responseCode)
  }

  @Test
  fun `error without status code defaults responseCode to negative one`() {
    val result = TransportResult.error()
    assertEquals(-1, result.responseCode)
  }

  @Test
  fun `error without status code returns result with isSuccess false`() {
    val result = TransportResult.error()
    assertFalse(result.isSuccess)
  }

  @Test
  fun `error returns new instance each time`() {
    val first = TransportResult.error(500)
    val second = TransportResult.error(500)
    assertFalse(first === second)
  }
}
