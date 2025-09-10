package com.rfk.mymoviecataloguecompose.domain.usecase

import com.rfk.mymoviecataloguecompose.domain.model.Movie
import com.rfk.mymoviecataloguecompose.domain.model.MovieDetail
import com.rfk.mymoviecataloguecompose.domain.repository.MovieRepository
import com.rfk.mymoviecataloguecompose.utils.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MovieInteractor @Inject constructor(private val movieRepository: MovieRepository) : MovieUseCase {
    override suspend fun getPopularMovies(): Flow<Resource<List<Movie>>> = movieRepository.getPopularMovies()
    override suspend fun getMovieDetail(movieId: Int): Flow<Resource<MovieDetail>> = movieRepository.getMovieDetail(movieId)
    override suspend fun searchMovie(query: String): Flow<Resource<List<Movie>>> = movieRepository.searchMovie(query)
    override suspend fun toggleFavorite(movie: Movie) = movieRepository.toggleFavorite(movie)
    override fun getFavoriteMovies(): Flow<List<Movie>> = movieRepository.getFavoriteMovies()
}