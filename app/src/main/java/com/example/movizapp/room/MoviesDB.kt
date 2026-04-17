package com.example.movizapp.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.movizapp.retrofit.Movie

@Database(entities = [Movie::class], version = 1, exportSchema = false)
abstract class MoviesDB: RoomDatabase(){

    // DAO
    abstract val moviesDao: MovieDAO

    // Singleton Design pattern
    // Only one instance of the DB exists, avoiding
    // unnecessary multiple instances associated with
    // repeated DB creation

    companion object{

        // Volatile: prevents any possible race
        // conditions in Multithreading
        @Volatile
        private var INSTANCE: MoviesDB? = null

        fun getInstance(context: Context): MoviesDB{
            // ensuring that only one thread can execute the
            // block of code inside the synchronized block at
            // any given time
            synchronized(this){

                var instance =  INSTANCE

                if(instance == null){

                    // Creating the DB Object
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        MoviesDB::class.java,
                        "movies_database"
                    ).build()
                }
                INSTANCE = instance

                return instance
            }

        }

    }


}

