package pe.isil.easyvet

import pe.isil.easyvet.features.favorites.domain.FavoriteRepository

class FakeFavoriteRepository: FavoriteRepository {
    override fun getFavorites(): Set<Int> {
        TODO("Not yet implemented")
    }

    override suspend fun addFavorite(id: Int) {
        TODO("Not yet implemented")
    }

    override suspend fun removeFavorite(id: Int) {
        TODO("Not yet implemented")
    }
}