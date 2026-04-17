package com.example.movizapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.movizapp.repository.Repository

// Factory Classes used to create instances of 'MovieViewModel',
// especially when 'MovieViewModel'; requires dependencies as a repository
// need to be passed during its creation, such as a repository
class MovieViewModelFactory(private val repository: Repository) : ViewModelProvider.Factory {

    // used to create a new instance of the 'MovieViewModel'
    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        if(modelClass.isAssignableFrom(MovieViewModel::class.java)){

            @Suppress("UNCHECKED_CAST")
            return MovieViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }


}