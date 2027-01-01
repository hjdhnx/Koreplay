package com.github.tvbox.osc.mobile.ui.splash

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.github.tvbox.osc.mobile.R
import com.github.tvbox.osc.mobile.ui.theme.SystemBarIconClaim
import kotlinx.coroutines.delay

/**
 * 鲸落影视开屏：主人提供的鲸鱼娘新年图，冷启动展示约 2.4 秒后淡出进主页，
 * 点按任意处或按返回可立即跳过，不阻塞启动。
 */
@Composable
internal fun NewYearSplashOverlay(
    @Suppress("UNUSED_PARAMETER") year: Int,
    onFinished: () -> Unit,
) {
    SystemBarIconClaim(lightIcons = true)

    val alpha = remember { Animatable(0f) }
    val scale = remember { Animatable(1.04f) }
    var dismissing by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        alpha.animateTo(1f, tween(350))
    }
    LaunchedEffect(Unit) {
        scale.animateTo(1f, tween(2400))
    }
    LaunchedEffect(dismissing) {
        if (!dismissing) {
            delay(2400)
            dismissing = true
        } else {
            alpha.animateTo(0f, tween(300))
            onFinished()
        }
    }

    BackHandler(enabled = !dismissing) { dismissing = true }

    Box(
        Modifier
            .fillMaxSize()
            .zIndex(10f)
            .background(Color(0xFF0A1230))
            .graphicsLayer { this.alpha = alpha.value }
            .clickable(enabled = !dismissing) { dismissing = true },
    ) {
        Image(
            painter = painterResource(R.drawable.splash_whalefall),
            contentDescription = "鲸落影视开屏",
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = scale.value
                    scaleY = scale.value
                },
            contentScale = ContentScale.Crop,
        )
        Text(
            "跳过",
            color = Color.White.copy(alpha = 0.9f),
            fontSize = 13.sp,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .navigationBarsPadding()
                .padding(end = 20.dp, bottom = 20.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(Color.Black.copy(alpha = 0.35f))
                .clickable(enabled = !dismissing) { dismissing = true }
                .padding(horizontal = 14.dp, vertical = 6.dp),
        )
    }
}
