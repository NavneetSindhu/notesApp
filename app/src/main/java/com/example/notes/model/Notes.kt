package com.example.notes.model

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query

@Entity(tableName = "notes_table")
data class Notes(

   @PrimaryKey(autoGenerate = true) val id:Int = 0,
    var note:String,
    val timeStamp:Long = System.currentTimeMillis()

)






