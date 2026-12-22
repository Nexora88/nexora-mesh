package org.nexora.mesh

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasScrollAction
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodes
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.swipeUp
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import androidx.test.ext.junit.runners.AndroidJUnit4

@RunWith(AndroidJUnit4::class)
class MainActivityUiTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun bottomNavigationSwitchesBetweenMainScreens() {
        composeRule.onNodeWithText("Cihazlar").performClick()
        composeRule.onNodeWithText("Cihaz keşfi").assertIsDisplayed()

        composeRule.onNodeWithText("Güvenlik").performClick()
        composeRule.onNodeWithText("Güvenlik ve kimlik").assertIsDisplayed()

        composeRule.onNodeWithText("Sohbet").performClick()
        composeRule.onNodeWithText("Mesajlar").assertIsDisplayed()
    }

    @Test
    fun deviceScreenScrollsToRelayControls() {
        composeRule.onNodeWithText("Cihazlar").performClick()
        composeRule.onAllNodes(hasScrollAction()).onFirst().performTouchInput {
            repeat(3) { swipeUp() }
        }
        composeRule.onNodeWithText("Store-and-forward izni").assertIsDisplayed()
    }
}
