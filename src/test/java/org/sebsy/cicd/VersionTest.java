package org.sebsy.cicd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Arrange / Act / Assert, one behaviour per test — the shape the labs extend. */
class VersionTest {

  @Test
  @DisplayName("parse reads MAJOR.MINOR.PATCH")
  void parse_reads_the_three_numbers() {
    Version version = Version.parse("1.4.2");

    assertEquals(1, version.major());
    assertEquals(4, version.minor());
    assertEquals(2, version.patch());
  }

  @Test
  @DisplayName("a feature resets the patch")
  void next_minor_resets_the_patch() {
    Version next = Version.parse("1.4.2").nextMinor();

    assertEquals("1.5.0", next.toString());
  }

  @Test
  @DisplayName("versions compare number by number, not as text")
  void compare_is_numeric() {
    assertTrue(Version.parse("1.10.0").compareTo(Version.parse("1.9.0")) > 0);
  }

  @Test
  @DisplayName("a malformed version is rejected, never guessed")
  void parse_rejects_garbage() {
    assertThrows(IllegalArgumentException.class, () -> Version.parse("1.4"));
  }

  @Test
  @DisplayName("a breaking change resets minor and patch")
  void next_major_resets_minor_and_patch() {
    Version next = Version.parse("1.4.2").nextMajor();

    assertEquals("2.0.0", next.toString());
  }

  @Test
  @DisplayName("parse accepts 0.0.0")
  void parse_accepts_all_zeros() {
    Version version = Version.parse("0.0.0");

    assertEquals(0, version.major());
    assertEquals(0, version.minor());
    assertEquals(0, version.patch());
  }

  @Test
  @DisplayName("major takes precedence over minor and patch")
  void compare_prioritizes_major_over_minor_and_patch() {
    Version majorBump = Version.parse("2.0.0");
    Version highMinor = Version.parse("1.99.99");

    assertTrue(majorBump.compareTo(highMinor) > 0);
  }

  @Test
  @DisplayName("a fix increments only the patch")
  void next_patch_increments_only_patch() {
    Version next = Version.parse("1.4.2").nextPatch();

    assertEquals("1.4.3", next.toString());
  }

  @Test
  @DisplayName("negative version numbers are rejected")
  void negative_numbers_are_rejected() {
    assertThrows(IllegalArgumentException.class, () -> new Version(-1, 0, 0));
  }

  @Test
  @DisplayName("non-numeric version parts are rejected")
  void parse_rejects_non_numeric_parts() {
    assertThrows(IllegalArgumentException.class, () -> Version.parse("1.a.2"));
  }

  @Test
  @DisplayName("patch breaks ties when major and minor match")
  void compare_uses_patch_when_major_and_minor_match() {
    assertTrue(Version.parse("1.4.3").compareTo(Version.parse("1.4.2")) > 0);
  }
}
