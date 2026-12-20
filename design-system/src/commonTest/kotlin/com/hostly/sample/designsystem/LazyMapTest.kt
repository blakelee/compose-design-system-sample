package com.hostly.sample.designsystem

import com.hostly.sample.designsystem.core.LazyMap
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertSame

class LazyMapTest {
  @Test
  fun `each key is built once, and only when asked for`() {
    val built = mutableListOf<String>()
    val map = LazyMap<String, StringBuilder> { key ->
      built.add(key)
      StringBuilder(key)
    }

    assertEquals(
      expected = emptyList(),
      actual = built,
    )

    val first = map["primary"]
    val second = map["primary"]
    map["ghost"]

    assertSame(first, second)
    assertEquals(
      expected = listOf("primary", "ghost"),
      actual = built,
    )
  }
}
