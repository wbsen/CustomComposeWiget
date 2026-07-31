package com.zero.customcomposewidget.demo

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zero.customcomposewidget.components.ExpandingCardHost
import com.zero.customcomposewidget.components.AdaptiveStoryMedia
import com.zero.customcomposewidget.components.StoryMedia
import com.zero.customcomposewidget.theme.LocalWidgetMotion
import com.zero.customcomposewidget.theme.LocalWidgetSpacing
import customcomposewidget.composeapp.generated.resources.Res
import customcomposewidget.composeapp.generated.resources.blessingp_ai_generated_9162304_1920
import customcomposewidget.composeapp.generated.resources.charlvera_ai_generated_8035998_1920
import customcomposewidget.composeapp.generated.resources.onacreativespiral_anime_8937912_1920
import customcomposewidget.composeapp.generated.resources.video_367164_poster
import customcomposewidget.composeapp.generated.resources.video_90877_poster

@Immutable
data class StoryFeature(
    val id: String,
    val eyebrow: String,
    val title: String,
    val subtitle: String,
    val developer: String,
    val description: String,
    val media: StoryMedia,
)

private val DemoStories = listOf(
    StoryFeature(
        id = "forest_update",
        eyebrow = "游戏更新",
        title = "终末更新，风起武陵",
        subtitle = "全新秘境「风隐竹海」限时开放",
        developer = "明日方舟：终末地",
        description = "在幽黑翠竹的深涧中，真正的危险埋于天风，而是在密林阴影掩映的幽谷。循旧方舟，终末地开启全新区域和限时挑战。准备迎接双足武装与未知的秘境。",
        media = StoryMedia.Picture(
            resource = Res.drawable.blessingp_ai_generated_9162304_1920,
            aspectRatio = 1920f / 1076f,
        ),
    ),
    StoryFeature(
        id = "portrait_journey",
        eyebrow = "本周精选",
        title = "循光而行，抵达云端",
        subtitle = "探索一段只属于你的旅程",
        developer = "光遇",
        description = "越过层叠云海，与旅途中相遇的伙伴并肩前行。新的季节已经开启，收集散落的光芒，在辽阔世界中留下独一无二的回忆。",
        media = StoryMedia.Picture(
            resource = Res.drawable.charlvera_ai_generated_8035998_1920,
            aspectRatio = 1280f / 1920f,
        ),
    ),
    StoryFeature(
        id = "city_video",
        eyebrow = "精彩预览",
        title = "穿过城市的每一道光",
        subtitle = "沉浸式竖屏影像现已上线",
        developer = "影像故事",
        description = "跟随镜头穿梭在城市之间，从清晨到夜幕，每一束光都在讲述新的故事。视频默认静音循环播放，离开屏幕后会自动暂停。",
        media = StoryMedia.Video(
            resourcePath = "files/video/367164_medium.mp4",
            poster = Res.drawable.video_367164_poster,
            aspectRatio = 1440f / 2560f,
        ),
    ),
    StoryFeature(
        id = "anime_world",
        eyebrow = "编辑推荐",
        title = "新世界，从这一刻醒来",
        subtitle = "方形主视觉完整适配卡片",
        developer = "幻想纪元",
        description = "踏入色彩绚烂的幻想世界，结识新的伙伴并解锁隐藏篇章。方形原画会根据容器居中裁剪，不拉伸，也不会改变列表的滚动方式。",
        media = StoryMedia.Picture(
            resource = Res.drawable.onacreativespiral_anime_8937912_1920,
            aspectRatio = 1f,
        ),
    ),
    StoryFeature(
        id = "landscape_video",
        eyebrow = "今日首发",
        title = "把远方装进口袋",
        subtitle = "横屏大片，随时启程",
        developer = "旅途日记",
        description = "宽银幕影像会自适应卡片宽度并保持中心构图。展开详情时，媒体与卡片一起完成容器变换，关闭后准确回到列表中的原始位置。",
        media = StoryMedia.Video(
            resourcePath = "files/video/90877_629483574.mp4",
            poster = Res.drawable.video_90877_poster,
            aspectRatio = 2560f / 1440f,
        ),
    ),
)

@Composable
fun AppStoreTransitionDemo(modifier: Modifier = Modifier) {
    ExpandingCardHost(
        modifier = modifier.background(Color(0xFFF5F5F7)),
        collapsedContent = { open, boundsModifier, expandedKey ->
            StoreFeed(
                features = DemoStories,
                expandedKey = expandedKey,
                onFeatureClick = open,
                featureModifier = boundsModifier,
            )
        },
        expandedContent = { key, progress, close ->
            DemoStories.firstOrNull { it.id == key }?.let { feature ->
                StoryDetailCard(
                    feature = feature,
                    progress = progress,
                    isExpandedContent = true,
                    isMediaActive = true,
                    onClick = {},
                    onClose = close,
                    modifier = Modifier.fillMaxSize(),
                )
            }
        },
    )
}

@Composable
private fun StoreFeed(
    features: List<StoryFeature>,
    expandedKey: String?,
    onFeatureClick: (String) -> Unit,
    featureModifier: (String) -> Modifier,
) {
    val spacing = LocalWidgetSpacing.current
    val listState = rememberLazyListState()
    val visibleKeys by remember {
        derivedStateOf {
            listState.layoutInfo.visibleItemsInfo
                .mapNotNull { it.key as? String }
                .toSet()
        }
    }
    Column(Modifier.fillMaxSize()) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .windowInsetsPadding(WindowInsets.statusBars),
            contentPadding = PaddingValues(
                start = spacing.medium,
                top = spacing.medium,
                end = spacing.medium,
                bottom = spacing.large,
            ),
            verticalArrangement = Arrangement.spacedBy(spacing.medium),
        ) {
            items(
                items = features,
                key = { it.id },
                contentType = { "story_card" },
            ) { feature ->
                StoryDetailCard(
                    feature = feature,
                    progress = 0f,
                    isExpandedContent = false,
                    isMediaActive = expandedKey == null && feature.id in visibleKeys,
                    onClick = { onFeatureClick(feature.id) },
                    onClose = {},
                    modifier = featureModifier(feature.id).fillMaxWidth(),
                )
            }
        }
        StoreBottomBar()
    }
}

@Composable
private fun StoryDetailCard(
    feature: StoryFeature,
    progress: Float,
    isExpandedContent: Boolean,
    isMediaActive: Boolean,
    onClick: () -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val spacing = LocalWidgetSpacing.current
    val motion = LocalWidgetMotion.current
    val settledDetailsAlpha by animateFloatAsState(
        targetValue = if (isExpandedContent && progress == 1f) 1f else 0f,
        animationSpec = tween(motion.contentFadeMillis),
        label = "detail_content_alpha",
    )
    val detailsAlpha = if (progress == 1f) settledDetailsAlpha else 0f
    val statusBarTop = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
    val animatedStatusBarTop = statusBarTop * progress
    val corner = (18f * (1f - progress)).dp
    val closeAlpha = ((progress - 0.3f) / 0.5f).coerceIn(0f, 1f)

    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(corner)),
        shape = RoundedCornerShape(corner),
        color = Color.White,
        shadowElevation = if (!isExpandedContent) 3.dp else 0.dp,
    ) {
        BoxWithConstraints(Modifier.fillMaxSize()) {
            val collapsedRatio = feature.media.aspectRatio.coerceIn(0.75f, 1.6f)
            val collapsedHeroHeight = maxWidth / collapsedRatio
            val expandedHeroHeight = 418.dp
            val heroHeight = collapsedHeroHeight + (expandedHeroHeight - collapsedHeroHeight) * progress
            Column(
                modifier = if (!isExpandedContent) {
                    Modifier.fillMaxWidth()
                } else {
                    Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                },
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(heroHeight)
                        .clipToBounds(),
                ) {
                    AdaptiveStoryMedia(
                        media = feature.media,
                        isActive = isMediaActive,
                        contentDescription = feature.title,
                        modifier = Modifier.fillMaxSize(),
                    )
                StatusPill(
                    text = "进行中",
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(
                            start = spacing.small,
                            top = spacing.small + animatedStatusBarTop,
                            end = spacing.small,
                        ),
                )
                if (isExpandedContent) {
                    CloseButton(
                        onClick = onClose,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(
                                start = spacing.small,
                                top = spacing.small + animatedStatusBarTop,
                                end = spacing.small,
                            )
                            .alpha(closeAlpha),
                    )
                }
                StoryHeadline(
                    feature = feature,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .fillMaxWidth()
                        .padding(horizontal = spacing.medium, vertical = spacing.medium),
                )
                }
                DeveloperBar(feature)
                if (isExpandedContent) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .alpha(detailsAlpha)
                            .padding(horizontal = spacing.medium, vertical = spacing.large),
                        verticalArrangement = Arrangement.spacedBy(spacing.large),
                    ) {
                        Text(
                            text = feature.description,
                            style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 25.sp),
                            color = Color(0xFF66666B),
                        )
                        Text(
                            text = "新角色",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = Color(0xFF078FB5),
                        )
                        CharacterArtwork()
                        Text(
                            text = "6 星角色「岚」登场",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        )
                        Spacer(Modifier.height(48.dp))
                    }
                }
            }
            if (!isExpandedContent) {
                Box(
                    Modifier
                        .matchParentSize()
                        .clickable(onClick = onClick),
                )
            }
        }
    }
}

@Composable
private fun StoryHeadline(feature: StoryFeature, modifier: Modifier = Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            text = feature.eyebrow,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = Color(0xFFBCEEFF),
        )
        Text(
            text = feature.title,
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
            color = Color.White,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Text(
            text = feature.subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = Color.White.copy(alpha = 0.82f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun DeveloperBar(feature: StoryFeature) {
    val spacing = LocalWidgetSpacing.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF078FB5))
            .padding(horizontal = spacing.medium, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        AppIcon()
        Column(Modifier.weight(1f).padding(horizontal = spacing.small)) {
            Text(feature.developer, style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = Color.White)
            Text("开放世界 · 角色扮演", style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.72f))
        }
        GetButton()
    }
}

@Composable
private fun SponsoredBanner(modifier: Modifier = Modifier) {
    Surface(modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp), color = Color(0xFFEDE5D9)) {
        Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
            AppIcon()
            Column(Modifier.weight(1f).padding(horizontal = 10.dp)) {
                Text("Daak 轻听 · 戴耳可享天天好心情", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), maxLines = 1)
                Text("精选音乐随心听", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
            }
            GetButton(dark = true)
        }
    }
}

@Composable
private fun AppIcon() {
    Box(
        Modifier
            .size(38.dp)
            .clip(RoundedCornerShape(9.dp))
            .background(Brush.linearGradient(listOf(Color(0xFFD9EBD3), Color(0xFF7EB074)))),
        contentAlignment = Alignment.Center,
    ) {
        Text("岚", color = Color.White, fontWeight = FontWeight.Black)
    }
}

@Composable
private fun GetButton(dark: Boolean = false) {
    Surface(
        shape = CircleShape,
        color = if (dark) Color(0xFF817B72) else Color.White.copy(alpha = 0.24f),
    ) {
        Text("取得", Modifier.padding(horizontal = 15.dp, vertical = 6.dp), color = Color.White, style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
    }
}

@Composable
private fun StatusPill(text: String, modifier: Modifier = Modifier) {
    Surface(modifier, shape = RoundedCornerShape(6.dp), color = Color(0xFF0799BE)) {
        Text(text, Modifier.padding(horizontal = 8.dp, vertical = 5.dp), color = Color.White, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold))
    }
}

@Composable
private fun CloseButton(onClick: () -> Unit, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier
            .size(34.dp)
            .semantics { contentDescription = "关闭详情" }
            .clickable(onClick = onClick),
        shape = CircleShape,
        color = Color.White.copy(alpha = 0.82f),
    ) {
        Canvas(Modifier.fillMaxSize().padding(10.dp)) {
            drawLine(Color(0xFF53606A), Offset.Zero, Offset(size.width, size.height), 2.3.dp.toPx(), StrokeCap.Round)
            drawLine(Color(0xFF53606A), Offset(size.width, 0f), Offset(0f, size.height), 2.3.dp.toPx(), StrokeCap.Round)
        }
    }
}

@Composable
private fun CharacterArtwork() {
    Canvas(
        Modifier
            .fillMaxWidth()
            .aspectRatio(1.65f)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFFEAF5F8)),
    ) {
        drawRect(Brush.linearGradient(listOf(Color(0xFFEDF8FA), Color(0xFF98D5E2))))
        drawCircle(Color(0xFFF2F6F4), size.minDimension * 0.28f, Offset(size.width * 0.55f, size.height * 0.45f))
        drawCircle(Color(0xFFBFD9DA), size.minDimension * 0.22f, Offset(size.width * 0.52f, size.height * 0.37f))
        drawCircle(Color(0xFF57D4E5), size.minDimension * 0.022f, Offset(size.width * 0.48f, size.height * 0.42f))
        drawCircle(Color(0xFF57D4E5), size.minDimension * 0.022f, Offset(size.width * 0.59f, size.height * 0.42f))
        repeat(8) { index ->
            drawLine(
                Color.White.copy(alpha = 0.7f),
                Offset(0f, size.height * index / 8f),
                Offset(size.width, size.height * (index + 2) / 10f),
                2.dp.toPx(),
            )
        }
    }
}

@Composable
private fun SecondaryCard() {
    Surface(Modifier.fillMaxWidth().height(150.dp), shape = RoundedCornerShape(16.dp), color = Color.White) {
        Box(Modifier.fillMaxSize().drawBehind {
            drawRect(Brush.linearGradient(listOf(Color(0xFFEBF2FF), Color(0xFFDAC8F3))))
            drawCircle(Color.White.copy(alpha = 0.75f), size.minDimension * 0.4f, Offset(size.width * 0.78f, size.height * 0.55f))
        }) {
            Text("探索另一片未知大陆", Modifier.align(Alignment.BottomStart).padding(16.dp), style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
        }
    }
}

@Composable
private fun StoreBottomBar() {
    Row(
        Modifier
            .fillMaxWidth()
            .background(Color.White.copy(alpha = 0.96f))
            .windowInsetsPadding(WindowInsets.navigationBars)
            .padding(horizontal = 22.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        listOf("Today", "游戏", "App", "Arcade", "搜索").forEachIndexed { index, label ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Canvas(Modifier.size(20.dp)) {
                    val color = if (index == 0) Color(0xFF1687F7) else Color(0xFF55555A)
                    drawCircle(color, size.minDimension * 0.32f)
                    drawCircle(color, size.minDimension * 0.47f, style = Stroke(1.5.dp.toPx()))
                }
                Text(label, style = MaterialTheme.typography.labelSmall, color = if (index == 0) Color(0xFF1687F7) else Color(0xFF55555A))
            }
        }
    }
}
