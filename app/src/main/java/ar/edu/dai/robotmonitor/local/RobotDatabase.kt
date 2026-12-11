package ar.edu.dai.robotmonitor.local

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
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "robots")
data class RobotEntity(
    @PrimaryKey val id: String,
    val name: String,
    val sector: String,
    val battery: Int,
    val status: String,
    val updatedAt: Long
)

/**
 * Fila única (id = 0) con el instante de la última consulta HTTP exitosa.
 * Sin ella, una tabla vacía no distingue "flota vacía confirmada" de "nunca se consultó".
 * Se escribe en la MISMA transacción que el reemplazo de la flota.
 */
@Entity(tableName = "sync_state")
data class SyncStateEntity(
    @PrimaryKey val id: Int = SINGLETON_ID,
    val lastSyncAt: Long
) {
    companion object {
        const val SINGLETON_ID = 0
    }
}

@Dao
interface RobotDao {
    @Query("SELECT * FROM robots ORDER BY id")
    fun observarTodos(): Flow<List<RobotEntity>>

    @Query("SELECT * FROM sync_state WHERE id = 0")
    fun observarSync(): Flow<SyncStateEntity?>

    @Query("DELETE FROM robots")
    suspend fun eliminarTodos()

    // ABORT: si la respuesta trajera IDs duplicados la transacción entera se revierte
    // y se conserva la última flota válida (no se mezclan datos a medias).
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertarTodos(robots: List<RobotEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardarSync(state: SyncStateEntity)
}

@Database(entities = [RobotEntity::class, SyncStateEntity::class], version = 2, exportSchema = false)
abstract class RobotDatabase : RoomDatabase() {
    abstract fun robotDao(): RobotDao

    companion object {
        /** v1 -> v2: agrega sync_state sin tocar (ni perder) lo ya almacenado en robots. */
        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `sync_state` " +
                        "(`id` INTEGER NOT NULL, `lastSyncAt` INTEGER NOT NULL, PRIMARY KEY(`id`))"
                )
            }
        }

        @Volatile private var instance: RobotDatabase? = null
        fun get(context: Context): RobotDatabase = instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(context.applicationContext,
                RobotDatabase::class.java, "robots.db")
                .addMigrations(MIGRATION_1_2)
                .build().also { instance = it }
        }
    }
}
