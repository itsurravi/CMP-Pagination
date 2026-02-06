package com.ravikantsharma.cmp_pagination.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ravikantsharma.cmp_pagination.paging.Paginator
import com.ravikantsharma.cmp_pagination.data.ProductApi
import com.ravikantsharma.cmp_pagination.data.ProductDto
import com.ravikantsharma.cmp_pagination.data.ProductResponseDto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ProductsState(
    val products: List<ProductDto> = emptyList(),
    val isLoadingMore: Boolean = false,
    val error: String? = null
)

class ProductsViewModel(
    private val api: ProductApi
) : ViewModel() {

    private val _state = MutableStateFlow(ProductsState())
    val state = _state.asStateFlow()

    private val pageSize = 10

    private val paginator = Paginator<Int, ProductResponseDto>(
        initialKey = 0,
        onLoadUpdated = { isLoading ->
            _state.update {
                it.copy(isLoadingMore = isLoading)
            }
        },
        onRequest = { currentPage ->
            api.getProducts(
                page = currentPage,
                pageSize = pageSize
            )
        },
        getNextKey = { currentKey, _ ->
            currentKey + 1
        },
        onError = { throwable ->
            _state.update {
                it.copy(
                    error = throwable?.message
                )
            }
        },
        onSuccess = { productsResponse, nextPage ->
            _state.update {
                it.copy(
                    products = it.products + productsResponse.products,
                    error = null,
                )
            }
        },
        endReached = { currentPage, result ->
            (currentPage * pageSize) >= result.total
        }
    )

    init {
        loadNextItems()
    }

    fun loadNextItems() {
        viewModelScope.launch {
            paginator.loadNextItems()
        }
    }

}