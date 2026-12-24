package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "verse_markers")
data class VerseMarkerEntity(
    @PrimaryKey val verseId: String,
    val isBookmarked: Boolean = false,
    val highlightColor: String = "none",
    val updatedAt: Long = System.currentTimeMillis()
)

@Dao
interface VerseMarkerDao {
    @Query("SELECT * FROM verse_markers WHERE isBookmarked = 1 OR highlightColor != 'none' ORDER BY updatedAt DESC")
    fun observeActiveMarkers(): Flow<List<VerseMarkerEntity>>

    @Query("SELECT * FROM verse_markers WHERE verseId = :verseId LIMIT 1")
    suspend fun getMarker(verseId: String): VerseMarkerEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertMarker(marker: VerseMarkerEntity)

    @Query("DELETE FROM verse_markers WHERE verseId = :verseId")
    suspend fun deleteMarker(verseId: String)
}

@Database(
    entities = [VerseMarkerEntity::class],
    version = 1,
    exportSchema = false
)
abstract class BibliaDatabase : RoomDatabase() {
    abstract fun verseMarkerDao(): VerseMarkerDao

    companion object {
        @Volatile
        private var INSTANCE: BibliaDatabase? = null

        fun getInstance(context: Context): BibliaDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    BibliaDatabase::class.java,
                    "biblia_original.db"
                )
                    .fallbackToDestructiveMigration(true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
