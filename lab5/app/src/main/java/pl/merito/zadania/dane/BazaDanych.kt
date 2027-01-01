package pl.merito.zadania.dane

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(entities = [Zadanie::class], version = 1, exportSchema = false)
abstract class BazaDanych : RoomDatabase() {
    abstract fun zadanieDao(): ZadanieDao

    companion object {
        @Volatile private var instancja: BazaDanych? = null

        fun pobierz(context: Context): BazaDanych = instancja ?: synchronized(this) {
            instancja ?: Room.databaseBuilder(context, BazaDanych::class.java, "zadania.db")
                .addCallback(PrzykladoweDane)
                .build()
                .also { instancja = it }
        }
    }
}

/** Przy pierwszym utworzeniu bazy wstawia trzy przykładowe zadania. */
private object PrzykladoweDane : RoomDatabase.Callback() {
    override fun onCreate(db: SupportSQLiteDatabase) {
        db.execSQL(
            """INSERT INTO zadania (tytul, opis, priorytet, zrobione) VALUES
               ('Oddać projekt aplikacji', 'Repozytorium + APK + prezentacja', 'WYSOKI', 0),
               ('Przeczytać o Room', 'Encja, DAO, baza danych', 'SREDNI', 0),
               ('Zainstalować Android Studio', 'Wraz z emulatorem', 'NISKI', 1)"""
        )
    }
}
