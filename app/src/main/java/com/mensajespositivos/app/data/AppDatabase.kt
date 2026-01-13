package com.mensajespositivos.app.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [Message::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun messageDao(): MessageDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "mensajes_positivos_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()

                // Populate database with initial data if empty
                CoroutineScope(Dispatchers.IO).launch {
                    val dao = instance.messageDao()
                    if (dao.getMessageCount() == 0) {
                        dao.insertMessages(getInitialMessages())
                    }
                }

                INSTANCE = instance
                instance
            }
        }

        private fun getInitialMessages(): List<Message> {
            return listOf(
                Message(
                    text = "Cada día es una nueva oportunidad para ser mejor.",
                    category = "Motivación",
                    author = null
                ),
                Message(
                    text = "La gratitud transforma lo que tenemos en suficiente.",
                    category = "Gratitud",
                    author = null
                ),
                Message(
                    text = "El éxito es la suma de pequeños esfuerzos repetidos día tras día.",
                    category = "Éxito",
                    author = null
                ),
                Message(
                    text = "La felicidad no es algo hecho. Viene de tus propias acciones.",
                    category = "Felicidad",
                    author = null
                ),
                Message(
                    text = "La paz viene de dentro. No la busques fuera.",
                    category = "Paz Interior",
                    author = null
                ),
                Message(
                    text = "El amor es la única fuerza capaz de transformar a un enemigo en amigo.",
                    category = "Amor",
                    author = null
                ),
                Message(
                    text = "No importa lo lento que vayas, siempre y cuando no te detengas.",
                    category = "Motivación",
                    author = null
                ),
                Message(
                    text = "Agradece lo que tienes mientras trabajas por lo que quieres.",
                    category = "Gratitud",
                    author = null
                ),
                Message(
                    text = "El único modo de hacer un gran trabajo es amar lo que haces.",
                    category = "Éxito",
                    author = null
                ),
                Message(
                    text = "La felicidad depende de nosotros mismos.",
                    category = "Felicidad",
                    author = null
                ),
                Message(
                    text = "La calma es el superpoder del ser humano moderno.",
                    category = "Paz Interior",
                    author = null
                ),
                Message(
                    text = "Donde hay amor, hay vida.",
                    category = "Amor",
                    author = null
                ),
                Message(
                    text = "Cree en ti mismo y todo será posible.",
                    category = "Motivación",
                    author = null
                ),
                Message(
                    text = "La gratitud es la mejor actitud.",
                    category = "Gratitud",
                    author = null
                ),
                Message(
                    text = "El éxito no es la clave de la felicidad. La felicidad es la clave del éxito.",
                    category = "Éxito",
                    author = null
                ),
                Message(
                    text = "La mayor riqueza es vivir con poco.",
                    category = "Felicidad",
                    author = null
                ),
                Message(
                    text = "La paz interior comienza en el momento en que eliges no permitir que otra persona o evento controle tus emociones.",
                    category = "Paz Interior",
                    author = null
                ),
                Message(
                    text = "Amar es encontrar en la felicidad de otro tu propia felicidad.",
                    category = "Amor",
                    author = null
                ),
                Message(
                    text = "Tu única limitación es la que tú mismo te impones.",
                    category = "Motivación",
                    author = null
                ),
                Message(
                    text = "Dar gracias por lo poco que tienes te traerá más de lo que deseas.",
                    category = "Gratitud",
                    author = null
                )
            )
        }
    }
}
