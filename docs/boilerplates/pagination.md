# Pagination Boilerplate

This document provides a standard boilerplate for implementing pagination using the Paging 3 library in the Pariksha Pro Library project.

## 1. Data Layer: PagingSource

Create a `PagingSource` in the `data/remote/api/parts/{feature}/paging/` directory.

```kotlin
class FeaturePagingSource(
    private val api: FeatureApi,
    private val query: String? = null,
    // Add other filter parameters here
) : PagingSource<Int, FeatureRM>() {

    companion object {
        const val PAGE_SIZE = DataConstants.Pagination.PAGE_SIZE
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, FeatureRM> {
        return try {
            val page = params.key ?: 0
            val apiResult = api.getItems(
                pageSize = PAGE_SIZE,
                page = page,
                query = query
            )

            when (apiResult) {
                is ApiResult.Success -> {
                    val dataList = apiResult.data.data
                    LoadResult.Page(
                        data = dataList,
                        nextKey = if (dataList.size == PAGE_SIZE) page + 1 else null,
                        prevKey = if (page == 0) null else page - 1
                    )
                }
                is ApiResult.Exception -> LoadResult.Error(apiResult.throwable)
                is ApiResult.Message -> LoadResult.Error(Throwable(apiResult.message))
            }
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, FeatureRM>): Int? {
        return state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchor)?.nextKey?.minus(1)
        }
    }
}
```

## 2. Domain Layer: Repository

Expose a `Flow<PagingData<RM>>` from the repository.

```kotlin
@Singleton
class FeatureRepository @Inject constructor(
    private val api: FeatureApi
) {
    fun getItemsPager(query: String? = null): Flow<PagingData<FeatureRM>> {
        return Pager(
            config = PagingConfig(pageSize = FeaturePagingSource.PAGE_SIZE),
            pagingSourceFactory = {
                FeaturePagingSource(api, query = query)
            }
        ).flow
    }
}
```

## 3. Presentation Layer: ViewModel

Manage the `PagingData` flow and provide a way to refresh or update filters.

```kotlin
data class FeatureUiState(
    val query: String = "",
    val isInProgress: Boolean = false,
    val eventSnackbar: StateEventWithContent<String> = consumed()
)

@HiltViewModel
class FeatureViewModel @Inject constructor(
    private val repository: FeatureRepository
) : ViewModel() {

    var uiState by mutableStateOf(FeatureUiState())
        private set

    private val _pagingDataState = MutableStateFlow<PagingData<FeatureRM>>(PagingData.empty())
    val pagingDataState: MutableStateFlow<PagingData<FeatureRM>> get() = _pagingDataState

    private var recentJob: Job? = null

    init {
        loadPager()
    }

    fun onQueryChange(newQuery: String) {
        uiState = uiState.copy(query = newQuery)
        loadPager()
    }

    private fun loadPager() {
        recentJob?.cancel()
        recentJob = viewModelScope.launch {
            repository.getItemsPager(uiState.query)
                .cachedIn(viewModelScope)
                .collect {
                    _pagingDataState.value = it
                }
        }
    }
}
```

## 4. Presentation Layer: UI (Composable)

Collect the paging items and display them using a `LazyColumn`.

```kotlin
@Composable
fun FeaturePage(viewModel: FeatureViewModel = hiltViewModel()) {
    val pagingItems = viewModel.pagingDataState.collectAsLazyPagingItems()

    Column {
        // Filter UI (e.g., SearchBar)
        
        LazyColumn {
            items(pagingItems.itemCount) { index ->
                pagingItems[index]?.let { item ->
                    FeatureItemCard(item = item)
                }
            }

            pagingItems.apply {
                when {
                    loadState.refresh is LoadState.Loading -> {
                        item { PageLoader(modifier = Modifier.fillParentMaxSize()) }
                    }
                    loadState.append is LoadState.Loading -> {
                        item { LoadingNextPageItem() }
                    }
                    loadState.refresh is LoadState.NotLoading && itemCount == 0 -> {
                        item { EmptyStateWidget(message = "No items found") }
                    }
                    // Handle LoadState.Error if needed
                }
            }
        }
    }
}
```
