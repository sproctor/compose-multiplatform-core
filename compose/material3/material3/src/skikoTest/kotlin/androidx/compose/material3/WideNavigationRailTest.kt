/*
 * Copyright 2026 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package androidx.compose.material3

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.tokens.NavigationRailBaselineItemTokens
import androidx.compose.material3.tokens.NavigationRailCollapsedTokens
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsEqualTo
import androidx.compose.ui.test.getUnclippedBoundsInRoot
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.v2.runComposeUiTest
import androidx.compose.ui.unit.dp
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class)
class WideNavigationRailTest {
    @Test
    fun content_withHeader_fitsBelowHeader() = runComposeUiTest {
        setMaterialContent(lightColorScheme()) {
            Box(Modifier.height(400.dp)) {
                WideNavigationRail(
                    modifier = Modifier.testTag("rail"),
                    header = { Box(Modifier.size(10.dp)) },
                    windowInsets = WindowInsets(0),
                    contentPadding = PaddingValues(0.dp),
                ) {
                    Box(Modifier.testTag("content").fillMaxHeight())
                }
            }
        }

        val railBounds = onNodeWithTag("rail").getUnclippedBoundsInRoot()
        val contentBounds = onNodeWithTag("content").getUnclippedBoundsInRoot()

        // The content starts `HeaderPadding` below the header and ends at the bottom of the rail.
        contentBounds.top.assertIsEqualTo(
            10.dp + NavigationRailBaselineItemTokens.HeaderSpaceMinimum,
            "content top",
        )
        contentBounds.bottom.assertIsEqualTo(railBounds.bottom, "content bottom")
    }

    @Test
    fun items_getTheHeightLeftByTheItemsAbove() = runComposeUiTest {
        setMaterialContent(lightColorScheme()) {
            Box(Modifier.height(400.dp)) {
                WideNavigationRail(
                    modifier = Modifier.testTag("rail"),
                    header = { Box(Modifier.size(10.dp)) },
                    windowInsets = WindowInsets(0),
                    contentPadding = PaddingValues(0.dp),
                ) {
                    Box(Modifier.testTag("first").height(100.dp))
                    Box(Modifier.testTag("second").fillMaxHeight())
                }
            }
        }

        val railBounds = onNodeWithTag("rail").getUnclippedBoundsInRoot()
        val firstBounds = onNodeWithTag("first").getUnclippedBoundsInRoot()
        val secondBounds = onNodeWithTag("second").getUnclippedBoundsInRoot()

        secondBounds.top.assertIsEqualTo(
            firstBounds.bottom + NavigationRailCollapsedTokens.ItemVerticalSpace,
            "second item top",
        )
        secondBounds.bottom.assertIsEqualTo(railBounds.bottom, "second item bottom")
    }
}
