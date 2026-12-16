package com.meetaule.aule

import android.content.Intent
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class AccountDeletionTest {
    @get:Rule
    val screen = createAndroidComposeRule<MainActivity>()

    @Test
    fun familyCanReadAndDismissInstructionsBeforeChoosingToOpenTheirAccount() {
        val activity = screen.activity
        val launched = shadowOf(activity)
        val erase = activity.getString(R.string.erase_account)
        val instructions = activity.getString(R.string.erase_account_instructions)

        screen.onNodeWithText(erase).performClick()
        screen.onNodeWithText(instructions).assertExists()
        screen.onNodeWithText(activity.getString(R.string.close)).performClick()
        screen.onNodeWithText(instructions).assertDoesNotExist()
        assertNull(launched.nextStartedActivity)

        screen.onNodeWithText(erase).performClick()
        screen.onNodeWithText(activity.getString(R.string.open_family_account)).performClick()
        val opened = launched.nextStartedActivity
        assertEquals(Intent.ACTION_VIEW, opened.action)
        assertEquals("https://playground.meetaule.com/session/?app=android", opened.dataString)
    }
}
