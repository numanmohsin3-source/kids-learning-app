package com.smartkids.funlearn.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.smartkids.funlearn.Screen

data class NavTabItem(
    val screen: Screen,
    val title: String,
    val emoji: String,
    val activeColor: Color
)

@Composable
fun KidsBottomNavBar(
    currentScreen: Screen,
    onTabSelected: (Screen) -> Unit
) {
    val tabs = listOf(
        NavTabItem(Screen.ABC, "ABC", "🅰️", Color(0xFFFF6B6B)),
        NavTabItem(Screen.URDU, "اردو", "🌙", Color(0xFF00CEC9)),
        NavTabItem(Screen.NUMBERS, "123", "🔢", Color(0xFFFECA57)),
        NavTabItem(Screen.QUIZ, "IQ Quiz", "🎮", Color(0xFF6C5CE7))
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(16.dp, RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)),
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        color = Color.White
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            tabs.forEach { tab ->
                val isSelected = currentScreen == tab.screen
                val scale by animateFloatAsState(
                    targetValue = if (isSelected) 1.14f else 1.0f,
                    animationSpec = spring(dampingRatio = 0.5f),
                    label = "tab_scale"
                )

                Box(
                    modifier = Modifier
                        .scale(scale)
                        .background(
                            if (isSelected) tab.activeColor.copy(alpha = 0.16f) else Color.Transparent,
                            RoundedCornerShape(20.dp)
                        )
                        .clickable { onTabSelected(tab.screen) }
                        .padding(horizontal = 14.dp, vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = tab.emoji,
                            fontSize = if (isSelected) 24.sp else 20.sp
                        )
                        Text(
                            text = tab.title,
                            fontSize = 12.sp,
                            fontWeight = if (isSelected) FontWeight.Black else FontWeight.Bold,
                            color = if (isSelected) tab.activeColor else Color(0xFF636E72)
                        )
                    }
                }
            }
        }
    }
}
