package com.hostly.sample.designsystem.core

/**
 * Builds a value the first time its key is asked for, then returns the same value every time.
 *
 * The stylesheet keeps one of these per component with variants, such as buttons (type x size), so
 * a style is only built if some screen uses it, and only once.
 */
class LazyMap<K, V>(
  private val initializer: (K) -> V,
) {
  private val map = mutableMapOf<K, V>()

  operator fun get(key: K): V = map.getOrPut(key) {
    initializer(key)
  }
}
