package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.model.ActionType
import com.example.service.DeviceActionController
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Marina AI", appName)
  }

  @Test
  fun `device action controller execution test`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val backResult = DeviceActionController.executeAction(ActionType.GO_BACK, context)
    assertTrue(backResult.success)
    assertNotNull(DeviceActionController.lastResult.value)

    val homeResult = DeviceActionController.executeAction(ActionType.GO_HOME, context)
    assertTrue(homeResult.success)

    val minimizeResult = DeviceActionController.executeAction(ActionType.MINIMIZE_ALL, context)
    assertTrue(minimizeResult.success)

    val swipeResult = DeviceActionController.executeAction(ActionType.SWIPE_UP, context)
    assertTrue(swipeResult.success)
  }
}
