package pe.isil.easyvet

import org.junit.Before
import org.junit.Rule
import org.junit.Test
import pe.isil.easyvet.features.favorites.domain.GetFavoritesUseCase
import pe.isil.easyvet.features.favorites.domain.ToggleFavoriteUseCase
import pe.isil.easyvet.features.home.domain.GetProductsUseCase
import pe.isil.easyvet.features.home.presentation.HomeViewModel

class HomeViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var productRepository: FakeProductRepository
    private lateinit var favoriteRepository: FakeFavoriteRepository

    private lateinit var getFavoritesUseCase: GetFavoritesUseCase
    private lateinit var toggleFavoriteUseCase: ToggleFavoriteUseCase
    private lateinit var getProductsUseCase: GetProductsUseCase

    private lateinit var viewModel: HomeViewModel


    @Before
    fun setUp() {
        productRepository = FakeProductRepository()
        favoriteRepository = FakeFavoriteRepository()

        getFavoritesUseCase = GetFavoritesUseCase(favoriteRepository)
        toggleFavoriteUseCase = ToggleFavoriteUseCase(favoriteRepository)

        getProductsUseCase = GetProductsUseCase(productRepository)

        viewModel = HomeViewModel(getProducts = getProductsUseCase, getFavorites = getFavoritesUseCase, toggleFavorite = toggleFavoriteUseCase)
    }




}