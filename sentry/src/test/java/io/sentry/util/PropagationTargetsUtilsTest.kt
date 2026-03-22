package io.sentry.util

import java.net.URI
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class PropagationTargetsUtilsTest {

  @Test
  fun `returns false when origins list is empty`() {
    assertFalse(PropagationTargetsUtils.contain(emptyList(), "https://example.com/api"))
  }

  @Test
  fun `returns true when URL contains origin as substring`() {
    val origins = listOf("example.com")
    assertTrue(PropagationTargetsUtils.contain(origins, "https://example.com/api/v1"))
  }

  @Test
  fun `returns false when URL does not match any origin`() {
    val origins = listOf("other.com")
    assertFalse(PropagationTargetsUtils.contain(origins, "https://example.com/api"))
  }

  @Test
  fun `returns true when URL matches a regex origin`() {
    val origins = listOf("https://.*\\.example\\.com/.*")
    assertTrue(PropagationTargetsUtils.contain(origins, "https://api.example.com/v1"))
  }

  @Test
  fun `returns false when regex origin does not match`() {
    val origins = listOf("https://.*\\.example\\.com/.*")
    assertFalse(PropagationTargetsUtils.contain(origins, "https://other.com/api"))
  }

  @Test
  fun `returns true when invalid regex matches as substring`() {
    // "[invalid" is not valid regex but is a substring of the URL
    val origins = listOf("[invalid")
    assertTrue(PropagationTargetsUtils.contain(origins, "url-with-[invalid-in-it"))
  }

  @Test
  fun `returns false when invalid regex does not match as substring`() {
    val origins = listOf("[invalid")
    assertFalse(PropagationTargetsUtils.contain(origins, "https://example.com"))
  }

  @Test
  fun `returns true when any of multiple origins matches`() {
    val origins = listOf("no-match.com", "example.com", "also-no-match.com")
    assertTrue(PropagationTargetsUtils.contain(origins, "https://example.com/api"))
  }

  @Test
  fun `returns false when none of multiple origins matches`() {
    val origins = listOf("no-match.com", "also-no-match.com")
    assertFalse(PropagationTargetsUtils.contain(origins, "https://example.com/api"))
  }

  @Test
  fun `returns true for exact full URL match`() {
    val origins = listOf("https://example.com/api/v1")
    assertTrue(PropagationTargetsUtils.contain(origins, "https://example.com/api/v1"))
  }

  @Test
  fun `URI overload delegates to string-based method`() {
    val origins = listOf("example.com")
    val uri = URI("https://example.com/api/v1")
    assertTrue(PropagationTargetsUtils.contain(origins, uri))
  }

  @Test
  fun `URI overload returns false for non-matching URI`() {
    val origins = listOf("other.com")
    val uri = URI("https://example.com/api")
    assertFalse(PropagationTargetsUtils.contain(origins, uri))
  }

  @Test
  fun `returns true when origin matches beginning of URL`() {
    val origins = listOf("https://example")
    assertTrue(PropagationTargetsUtils.contain(origins, "https://example.com/api"))
  }

  @Test
  fun `returns true when origin matches path segment of URL`() {
    val origins = listOf("/api/v1")
    assertTrue(PropagationTargetsUtils.contain(origins, "https://example.com/api/v1/users"))
  }
}
