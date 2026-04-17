package com.example.movizapp.repository

import android.content.Context
import com.example.movizapp.retrofit.Movie
import com.example.movizapp.retrofit.RetrofitInstance
import com.example.movizapp.room.MovieDAO
import com.example.movizapp.room.MoviesDB

// Repository: Manages data operations & abstract the data sources
// Acts as bridge between different data source(online DB, local DB..)
// and the rest of the app
class Repository(context: Context) {

    // Fetching data from Online API
    suspend fun getPopularMoviesFromOnlineApi(apiKey: String): List<Movie> {
        return RetrofitInstance.api.getPopularMovies(apiKey).results

    }


    // Fetching data from Offline ROOM Database
    private val db = MoviesDB.getInstance(context)
    private val movieDao : MovieDAO = db.moviesDao

    suspend fun getMoviesFromDB(): List<Movie>{
        return movieDao.getAllMoviesInDB()
    }

    suspend fun insertMoviesIntoDB(movies: List<Movie>){
        movieDao.insertMoviesList(movies)
    }

    suspend fun insertMovieIntoDB(movie: Movie){
        movieDao.insert(movie)
    }

}
