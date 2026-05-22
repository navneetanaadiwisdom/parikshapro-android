# Filter Popup (Modal) Boilerplate

This document outlines the standard pattern for creating filter popups using `ModalBottomSheet` in the Pariksha Pro Library project.

## 1. Modal Wrapper Composable

The Modal Wrapper handles the `ModalBottomSheet` state and integrates with a `ViewModel`.

```kotlin
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeatureFilterModal(
    selectedItem: ItemRM? = null,
    dismissTouchOutside: () -> Unit,
    onDone: (ItemRM?) -> Unit = {},
    viewModel: FeatureFilterViewModel = hiltViewModel()
) {
    val scope = rememberCoroutineScope()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    // Initialize ViewModel with current selection
    LaunchedEffect(Unit) {
        viewModel.init(selectedItem)
    }

    // Handle completion event to close the sheet and return the result
    EventEffect(
        event = viewModel.uiState.eventCompleted,
        onConsumed = viewModel::onConsumedEventCompleted
    ) { result ->
        scope.launch {
            sheetState.hide()
            onDone(result)
        }
    }

    ModalBottomSheet(
        sheetState = sheetState,
        onDismissRequest = dismissTouchOutside,
        shape = RoundedCornerShape(topStart = TdResDimens.dp20, topEnd = TdResDimens.dp20),
        dragHandle = null, // Custom drag handle or none
    ) {
        FeatureFilterScreen(
            uiState = viewModel.uiState,
            pagingStateFlow = viewModel.pagingDataState,
            onSelected = { viewModel.onSelected(it) },
            onClickDone = { 
                // You can either trigger eventCompleted in VM or close directly if no logic is needed
                viewModel.submitSelection() 
            }
        )
    }
}
```

## 2. Filter Screen Content

The Screen Composable defines the UI layout inside the modal.

```kotlin
@Composable
fun FeatureFilterScreen(
    uiState: FeatureFilterUiState,
    pagingStateFlow: MutableStateFlow<PagingData<ItemRM>>,
    onSelected: (ItemRM?) -> Unit,
    onClickDone: () -> Unit
) {
    val pagingItems = pagingStateFlow.collectAsLazyPagingItems()

    Column(
        modifier = Modifier
            .fillMaxHeight(0.85f)
            .padding(TdResDimens.dp16)
    ) {
        // Header with Title and Done button
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Select Feature", style = TdResTextStyles.h5)
            TextButton(onClick = onClickDone) {
                Text("Done", style = TdResTextStyles.button)
            }
        }

        Spacer(Modifier.height(TdResDimens.dp16))

        // Optional: Clear selection button
        if (uiState.selectedItem != null) {
            TextButton(onClick = { onSelected(null) }) {
                Icon(painterResource(R.drawable.ic_clear), contentDescription = null)
                Text("Clear Selection")
            }
        }

        // List of items
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(pagingItems.itemCount) { index ->
                val item = pagingItems[index]
                if (item != null) {
                    FeatureFilterItemWidget(
                        item = item,
                        isSelected = item.id == uiState.selectedItem?.id,
                        onClick = { onSelected(item) }
                    )
                }
            }
            // Add Loading/Empty states using Paging boilerplate patterns
        }
    }
}
```

## 3. Usage in a Page

```kotlin
@Composable
fun MyFeaturePage(viewModel: MyViewModel = hiltViewModel()) {
    val uiState = viewModel.uiState
    var showFilterModal by remember { mutableStateOf(false) }

    if (showFilterModal) {
        FeatureFilterModal(
            selectedItem = uiState.selectedFilterItem,
            dismissTouchOutside = { showFilterModal = false },
            onDone = { item ->
                viewModel.onFilterChanged(item)
                showFilterModal = false
            }
        )
    }

    Scaffold(
        topBar = {
            // Filter trigger button
            FiltersButtonWidget(
                selectedLabel = uiState.selectedFilterItem?.name,
                defaultLabel = "Filter by Feature",
                onClick = { showFilterModal = true }
            )
        }
    ) {
        // Main content
    }
}
```

## Key Considerations
- **ViewModel Lifecycle**: Use `hiltViewModel()` inside the Modal Composable to keep the filter logic encapsulated.
- **Consistency**: Use `TdResColors`, `TdResDimens`, and `TdResTextStyles` for all UI elements.
- **State Events**: Use `StateEventWithContent` for returning the selected value and closing the modal.
- **Pagination**: If the filter list is long, implement the [Pagination Boilerplate](pagination.md).
