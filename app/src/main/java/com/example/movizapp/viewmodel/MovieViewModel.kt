package com.example.movizapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movizapp.BuildConfig
import com.example.movizapp.repository.Repository
import com.example.movizapp.retrofit.Movie
import kotlinx.coroutines.launch

// ViewModel: Stores & Manages UI-related Data
//            Surviving configuration changes
class MovieViewModel(repository: Repository): ViewModel() {

    // ViewModel uses MutableStateOf<> instead of LiveData
    // Allowing direct Compose state handling

    // when the value og 'movies' changes, Compose will
    // automatically recompose the parts of the UI that depend
    // on this state
    var movies by mutableStateOf<List<Movie>>(emptyList())
        private set

    // The Online Movies
    var moviesFromApi by mutableStateOf<List<Movie>>(emptyList())
        private set

    // The Offline Movies
    var moviesFromRoomDB by mutableStateOf<List<Movie>>(emptyList())
        private set // only 'MovieViewModel' can change 'moviesFromRoomDB'


    // View Model Scope: launch a coroutine in the scope of ViewModel
    // which means that coroutine will be tied to the lifecycle of
    // the viewmodel
    init {
        viewModelScope.launch {
            try {
                // Use the API Key from BuildConfig
                val apiKey = BuildConfig.TMDB_API_KEY
                
                moviesFromApi = repository.getPopularMoviesFromOnlineApi(apiKey)

                // Insert Movies into ROOM DB
                repository.insertMoviesIntoDB(moviesFromApi)

                // Fetch the data from ROOM DB
                moviesFromRoomDB = repository.getMoviesFromDB()


                // Assigning 'movies' to MoviesFromApi
                movies = moviesFromApi

            }catch (e:Exception){
                // Fetch the data from ROOM DB
                moviesFromRoomDB = repository.getMoviesFromDB()

                // Assigning 'movies' to MoviesFromRoomDB
                movies = moviesFromRoomDB
            }
        }
    }

}
