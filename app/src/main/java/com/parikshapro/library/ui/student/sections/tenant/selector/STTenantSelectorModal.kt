package com.parikshapro.library.ui.student.sections.tenant.selector

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.parikshapro.library.R
import com.parikshapro.library.types.branch.student.STTenantRM
import com.parikshapro.library.ui.resources.values.TdResColors
import com.parikshapro.library.ui.resources.values.TdResDimens
import com.parikshapro.library.ui.resources.values.TdResTextStyles
import com.parikshapro.library.ui.theme.ParikshaProLibraryTheme
import de.palm.composestateevents.EventEffect
import kotlinx.coroutines.launch

/**
 * Created by Niraj Agent on 14-09-2026
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun STTenantSelectorModal(
    selectedTenant: STTenantRM? = null,
    dismissTouchOutside: () -> Unit,
    onDone: (STTenantRM?) -> Unit = {},
    viewModel: STTenantSelectorViewModel = hiltViewModel()
) {
    val scope = rememberCoroutineScope()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    LaunchedEffect(Unit) {
        viewModel.init(selectedTenant)
    }

    EventEffect(
        event = viewModel.uiState.eventCompleted,
        onConsumed = viewModel::onConsumedEventCompleted
    ) {
        scope.launch {
            sheetState.hide()
            onDone(it)
        }
    }

    ModalBottomSheet(
        sheetState = sheetState,
        onDismissRequest = dismissTouchOutside,
        shape = RoundedCornerShape(topStart = TdResDimens.dp20, topEnd = TdResDimens.dp20),
        dragHandle = null,
    ) {
        STTenantSelectorScreen(
            uiState = viewModel.uiState,
            onSelected = viewModel::onSelected,
            onClickSubmit = dismissTouchOutside
        )
    }
}

@Composable
fun STTenantSelectorScreen(
    uiState: STTenantSelectorUiState,
    onSelected: (STTenantRM?) -> Unit = {},
    onClickSubmit: () -> Unit = {},
) {
    Column(
        modifier = Modifier
            .fillMaxHeight(0.85f)
            .padding(TdResDimens.dp16),
        verticalArrangement = Arrangement.spacedBy(TdResDimens.dp16)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Select Library",
                style = TdResTextStyles.h5,
                color = MaterialTheme.colorScheme.onSurface
            )
            TextButton(onClick = onClickSubmit) {
                Text(
                    "Done",
                    color = TdResColors.blendColors(
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
                        MaterialTheme.colorScheme.primary
                    ),
                    style = TdResTextStyles.button
                )
            }
        }

        if (uiState.selectedTenant != null) {
            TextButton(
                onClick = { onSelected(null) },
                modifier = Modifier
                    .height(TdResDimens.dp24)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.Black.copy(alpha = 0.02f))
                    .padding(horizontal = 0.dp, vertical = 0.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = MaterialTheme.colorScheme.primary
                ),
                contentPadding = PaddingValues(0.dp),
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_if_broom),
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text("Clear", style = TdResTextStyles.buttonSmall)
            }
        }

        if (uiState.isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                verticalArrangement = Arrangement.spacedBy(TdResDimens.dp8)
            ) {
                items(uiState.tenants) { tenant ->
                    STTenantSelectorItemWidget(
                        entity = tenant,
                        isSelected = tenant.tenantId == uiState.selectedTenant?.tenantId,
                        onSelected = onSelected
                    )
                }
                
                if (uiState.tenants.isEmpty()) {
                    item {
                        Box(
                            Modifier
                                .fillMaxWidth()
                                .background(
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.01f),
                                    shape = RoundedCornerShape(TdResDimens.dp20)
                                )
                                .padding(20.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "No libraries available",
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun STTenantSelectorItemWidget(
    entity: STTenantRM,
    isSelected: Boolean,
    onSelected: (STTenantRM?) -> Unit
) {
    val bgColor = if (isSelected) TdResColors.ParikshaProGreen.copy(alpha = 0.1f) 
                  else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.04f)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(TdResDimens.dp16))
            .background(bgColor)
            .clickable { onSelected(entity) }
            .padding(TdResDimens.dp16)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = entity.organizationName ?: "",
                style = TdResTextStyles.p1SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            if (isSelected) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = null,
                    tint = TdResColors.ParikshaProGreen,
                    modifier = Modifier.size(TdResDimens.dp20)
                )
            }
        }
    }
}
