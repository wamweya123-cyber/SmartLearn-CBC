package ke.smartlearn.cbc

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Index
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Update
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "learners")
data class LearnerEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val grade: Int
)

@Entity(
    tableName = "quiz_attempts",
    indices = [Index(value = ["learnerId", "lessonId"], unique = true)]
)
data class QuizAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val learnerId: Long,
    val lessonId: String,
    val grade: Int,
    val areaId: String,
    val score: Int,
    val total: Int,
    val completedAt: Long
)

@Dao
interface LearnerDao {
    @Query("SELECT * FROM learners ORDER BY id ASC")
    fun observeAll(): Flow<List<LearnerEntity>>

    @Insert
    suspend fun insert(learner: LearnerEntity)

    @Update
    suspend fun update(learner: LearnerEntity)

    @Delete
    suspend fun delete(learner: LearnerEntity)
}

@Dao
interface QuizAttemptDao {
    @Query("SELECT * FROM quiz_attempts WHERE learnerId = :learnerId AND lessonId = :lessonId LIMIT 1")
    fun observeForLesson(learnerId: Long, lessonId: String): Flow<QuizAttemptEntity?>

    @Query("SELECT * FROM quiz_attempts WHERE learnerId = :learnerId ORDER BY completedAt DESC")
    fun observeForLearner(learnerId: Long): Flow<List<QuizAttemptEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun save(attempt: QuizAttemptEntity)
}

@Database(
    entities = [LearnerEntity::class, QuizAttemptEntity::class],
    version = 2,
    exportSchema = false
)
abstract class SmartLearnDatabase : RoomDatabase() {
    abstract fun learnerDao(): LearnerDao
    abstract fun quizAttemptDao(): QuizAttemptDao

    companion object {
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL(
                    "CREATE TABLE IF NOT EXISTS quiz_attempts (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                        "learnerId INTEGER NOT NULL, " +
                        "lessonId TEXT NOT NULL, " +
                        "grade INTEGER NOT NULL, " +
                        "areaId TEXT NOT NULL, " +
                        "score INTEGER NOT NULL, " +
                        "total INTEGER NOT NULL, " +
                        "completedAt INTEGER NOT NULL)"
                )
                database.execSQL(
                    "CREATE UNIQUE INDEX IF NOT EXISTS index_quiz_attempts_learnerId_lessonId " +
                        "ON quiz_attempts (learnerId, lessonId)"
                )
            }
        }
    }
}
