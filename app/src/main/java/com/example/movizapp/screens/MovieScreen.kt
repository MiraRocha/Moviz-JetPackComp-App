package com.example.movizapp.screens

import androidx.compose.runtime.Composable
import com.example.movizapp.viewmodel.MovieViewModel

@Composable
fun MovieScreen(viewModel: MovieViewModel){

    // no need for observeAsState, we're not using
    // LiveData, we're using MutableStateOf

    val moviesList = viewModel.movies
    MoviesList(movies = moviesList)



}