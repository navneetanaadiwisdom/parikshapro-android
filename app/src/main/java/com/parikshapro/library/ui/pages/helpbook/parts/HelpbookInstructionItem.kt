package com.parikshapro.library.ui.pages.helpbook.parts

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.parikshapro.library.R
import com.parikshapro.library.data.remote.DataHelpBook
import com.parikshapro.library.types.instructions.InstructionLM
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import com.parikshapro.library.ui.widgets.thumbnails.VideoThumbnailWidget
import androidx.core.net.toUri
import com.parikshapro.library.ui.resources.values.TdResTextStyles


/**
 * Created by Niraj on 13-08-2025
 */
@Composable
fun HelpbookInstructionItem(
    modifier: Modifier = Modifier,
    item: InstructionLM, expanded: Boolean= false, onToggle: () -> Unit = {}) {
    val context = LocalContext.current
    val rotation = if (expanded) 180f else 0f

    Box(
//        shape = RoundedCornerShape(16.dp),

        modifier = modifier.animateContentSize(animationSpec = tween(300))
            .clip(RoundedCornerShape(16.dp))
            .background(color = if(expanded) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.onSurface.copy(0.03f))
            .border(1.dp, color = if(expanded) MaterialTheme.colorScheme.surface else Color.Transparent)
            .clickable { onToggle() }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp),
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        item.header,
                        style = TdResTextStyles.h5Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        item.content,
                        style = TdResTextStyles.h5,
                        color = MaterialTheme.colorScheme.onSurface.copy(0.64f)
                    )
                }

                IconButton(onClick = onToggle) {
                    Icon(
                        painterResource(R.drawable.ic_if_arrow_down),
                        contentDescription = "expand",
                        tint = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.rotate(rotation)
                    )
                }
            }

            if (expanded) {
                Spacer(modifier = Modifier.height(12.dp))

                // show video thumbnail if present
                item.videoUrl?.let { url ->
                    VideoThumbnailWidget(videoUrl = url) {
                        val i = Intent(Intent.ACTION_VIEW, url.toUri())
                        context.startActivity(i)
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }

                Text(
                    item.content,
                    style = TdResTextStyles.p1,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Preview(
//    widthDp = 1000
)
@Composable
fun HelpbookInstructionItemPreview() {
//    var profileEditFormState = remember {
//        mutableStateOf(ProfileEditFormState())
//    }
    val snackbarHostState = remember { SnackbarHostState() }
    ParikshaProLibraryTheme(darkTheme = true) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            HelpbookInstructionItem(
                item = DataHelpBook.INSTRUCTIONS.first(),
                expanded =
                    false

            )

            HelpbookInstructionItem(
                item = DataHelpBook.INSTRUCTIONS.first(),
                expanded =
                    true

            )
        }


    }
}