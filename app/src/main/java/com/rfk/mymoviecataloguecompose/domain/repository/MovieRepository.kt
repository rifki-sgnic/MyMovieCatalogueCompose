package com.rfk.mymoviecataloguecompose.domain.repository

import com.rfk.mymoviecataloguecompose.domain.model.Movie
import com.rfk.mymoviecataloguecompose.domain.model.MovieDetail
import com.rfk.mymoviecataloguecompose.utils.Resource
import kotlinx.coroutines.flow.Flow

interface MovieRepository {
    suspend fun getPopularMovies(): Flow<Resource<List<Movie>>>
    suspend fun getMovieDetail(movieId: Int): Flow<Resource<MovieDetail>>
    suspend fun searchMovie(query: String): Flow<Resource<List<Movie>>>
    suspend fun toggleFavorite(movie: Movie)
    fun getFavoriteMovies(): Flow<List<Movie>>
}