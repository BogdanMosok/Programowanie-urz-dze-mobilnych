package pl.merito.zadania.dane

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ZadanieDao {
    @Query("SELECT * FROM zadania ORDER BY zrobione, CASE priorytet WHEN 'WYSOKI' THEN 0 WHEN 'SREDNI' THEN 1 ELSE 2 END, id")
    fun wszystkie(): Flow<List<Zadanie>>

    @Query("SELECT * FROM zadania WHERE id = :id")
    fun jedno(id: Int): Flow<Zadanie?>

    @Insert
    suspend fun dodaj(zadanie: Zadanie): Long

    @Update
    suspend fun zmien(zadanie: Zadanie)

    @Delete
    suspend fun usun(zadanie: Zadanie)
}
