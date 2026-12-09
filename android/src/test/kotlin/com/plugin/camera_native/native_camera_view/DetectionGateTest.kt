package com.plugin.camera_native.native_camera_view

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

internal class DetectionGateTest {
  @Test
  fun firstFramePasses() {
    assertTrue(DetectionGate(500).tryPass(0))
  }

  @Test
  fun framesInsideTheIntervalAreDropped() {
    val gate = DetectionGate(500)
    assertTrue(gate.tryPass(1_000))
    assertFalse(gate.tryPass(1_100))
    assertFalse(gate.tryPass(1_499))
    assertTrue(gate.tryPass(1_500))
  }

  @Test
  fun thirtyFpsCameraGivesTwoDetectionsPerSecond() {
    val gate = DetectionGate(500)
    val passed = (0 until 30).count { gate.tryPass(it * 33L) }
    assertEquals(2, passed)
  }
}
