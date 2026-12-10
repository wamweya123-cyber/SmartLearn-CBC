package ke.smartlearn.cbc

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Insert
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "learners")
data class LearnerEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val grade: Int
)

@Dao
interface LearnerDao {
    @Query("SELECT * FROM learners ORDER BY id ASC")
    fun observeAll(): Flow<List<LearnerEntity>>

    @Insert
    suspend fun insert(learner: LearnerEntity)
}

@Database(entities = [LearnerEntity::class], version = 1, exportSchema = false)
abstract class SmartLearnDatabase : RoomDatabase() {
    abstract fun learnerDao(): LearnerDao
}
