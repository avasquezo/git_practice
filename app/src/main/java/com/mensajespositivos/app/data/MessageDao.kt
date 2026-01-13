package com.mensajespositivos.app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface MessageDao {
    @Query("SELECT * FROM messages")
    fun getAllMessages(): Flow<List<Message>>

    @Query("SELECT * FROM messages WHERE isFavorite = 1")
    fun getFavoriteMessages(): Flow<List<Message>>

    @Query("SELECT * FROM messages WHERE category = :category")
    fun getMessagesByCategory(category: String): Flow<List<Message>>

    @Query("SELECT * FROM messages WHERE id = :id")
    suspend fun getMessageById(id: Int): Message?

    @Query("SELECT * FROM messages ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomMessage(): Message?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessages(messages: List<Message>)

    @Update
    suspend fun updateMessage(message: Message)

    @Query("UPDATE messages SET isFavorite = :isFavorite WHERE id = :messageId")
    suspend fun updateFavoriteStatus(messageId: Int, isFavorite: Boolean)

    @Query("SELECT COUNT(*) FROM messages")
    suspend fun getMessageCount(): Int
}
