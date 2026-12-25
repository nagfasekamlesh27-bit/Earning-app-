package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.CommunityTestimonials
import com.example.model.TestimonialItem
import com.example.model.buildGeneralWhatsAppUrl
import com.example.ui.components.DisclaimerFooter
import com.example.ui.components.EmeraldGradientButton
import com.example.ui.components.GlassCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.WhatsAppOutlineButton
import com.example.ui.components.openExternalUrl
import com.example.ui.theme.EmeraldBright
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldMain
import com.example.ui.theme.GlassBorder
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun BenefitsScreen(
    onBookSeatClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 680.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            SectionHeader(
                eyebrow = stringResource(R.string.features_eyebrow),
                title = stringResource(R.string.features_title),
                eyebrowColor = GoldBright
            )

            // 2x2 Grid of Feature Cards
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    FeatureTile(
                        title = stringResource(R.string.feature_1_title),
                        description = stringResource(R.string.feature_1_desc),
                        icon = Icons.Filled.Map,
                        isEmerald = true,
                        modifier = Modifier.weight(1f)
                    )
                    FeatureTile(
                        title = stringResource(R.string.feature_2_title),
                        description = stringResource(R.string.feature_2_desc),
                        icon = Icons.Filled.Layers,
                        isEmerald = false,
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    FeatureTile(
                        title = stringResource(R.string.feature_3_title),
                        description = stringResource(R.string.feature_3_desc),
                        icon = Icons.Filled.Chat,
                        isEmerald = true,
                        modifier = Modifier.weight(1f)
                    )
                    FeatureTile(
                        title = stringResource(R.string.feature_4_title),
                        description = stringResource(R.string.feature_4_desc),
                        icon = Icons.Filled.Videocam,
                        isEmerald = false,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            SectionHeader(
                eyebrow = stringResource(R.string.testimonials_eyebrow),
                title = stringResource(R.string.testimonials_title),
                eyebrowColor = EmeraldBright
            )

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                CommunityTestimonials.forEach { item ->
                    TestimonialCard(item = item)
                }
            }

            GlassCard(
                borderColor = EmeraldMain.copy(alpha = 0.35f),
                contentPadding = PaddingValues(18.dp)
            ) {
                EmeraldGradientButton(
                    text = stringResource(R.string.hero_cta_primary),
                    onClick = onBookSeatClick,
                    testTag = "benefits_book_seat_button"
                )
                Spacer(modifier = Modifier.height(10.dp))
                WhatsAppOutlineButton(
                    text = stringResource(R.string.hero_cta_whatsapp),
                    onClick = { openExternalUrl(context, buildGeneralWhatsAppUrl()) },
                    testTag = "benefits_whatsapp_button"
                )
            }

            DisclaimerFooter()
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun FeatureTile(
    title: String,
    description: String,
    icon: ImageVector,
    isEmerald: Boolean,
    modifier: Modifier = Modifier
) {
    val accent = if (isEmerald) EmeraldBright else GoldBright
    val iconContainer = if (isEmerald) EmeraldContainer else GoldContainer

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = Color(0xFF141622).copy(alpha = 0.85f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.22f)),
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(15.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(iconContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(22.dp)
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = TextPrimary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = TextMuted
            )
        }
    }
}

@Composable
private fun TestimonialCard(item: TestimonialItem) {
    val avatarColor = if (item.isEmerald) EmeraldBright else GoldBright
    val avatarBg = if (item.isEmerald) EmeraldContainer else GoldContainer

    GlassCard(contentPadding = PaddingValues(18.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
            repeat(5) {
                Icon(
                    imageVector = Icons.Filled.Star,
                    contentDescription = null,
                    tint = GoldBright,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = item.quote,
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary
        )
        Spacer(modifier = Modifier.height(14.dp))
        HorizontalDivider(color = GlassBorder)
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(avatarBg),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = item.initial,
                    style = MaterialTheme.typography.titleMedium,
                    color = avatarColor,
                    fontWeight = FontWeight.ExtraBold
                )
            }
            Column {
                Text(
                    text = item.name,
                    style = MaterialTheme.typography.titleSmall,
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = item.location,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMuted
                )
            }
        }
    }
}
